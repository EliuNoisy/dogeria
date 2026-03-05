
package Login;

import com.formdev.flatlaf.extras.FlatSVGIcon;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
public class pagemesas extends javax.swing.JPanel {

    private final FrmRegistrarVentas parent;

    // =========================================================
    // CONSTRUCTOR
    // =========================================================
    public pagemesas(FrmRegistrarVentas parent) {
        initComponents();
        this.parent = parent;

        // Cargar estados de mesas desde BD al abrir la pantalla
        cargarEstadosMesas();

        // Listener: al hacer clic en una persona de la tabla → seleccionarla
        jTable1.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int fila = jTable1.getSelectedRow();
                if (fila >= 0) {
                    Object ventaIdObj = jTable1.getValueAt(fila, 0);
                    if (ventaIdObj != null && !ventaIdObj.toString().isEmpty()) {
                        try {
                            int ventaId = Integer.parseInt(ventaIdObj.toString());
                            // Llamar a seleccionarPersona en el padre
                            // para cargar sus productos en jTable1 de FrmRegistrarVentas
                            parent.seleccionarPersona(ventaId);
                        } catch (NumberFormatException ex) {
                            // Fila de TOTAL u otra sin VentaID, ignorar
                        }
                    }
                }
            }
        });
    }

    // =========================================================
    // CARGAR ESTADOS DE MESAS DESDE BD
    // Se llama al abrir la pantalla para mostrar estados sin clic
    // =========================================================
    private void cargarEstadosMesas() {
        try (Connection con = capa.datos.ConexionSQL.getConexionSqlServer()) {
            String sql = "SELECT Id, Estado FROM Mesas";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("Id");
                String estado = rs.getString("Estado");
                boolean ocupada = "OCUPADA".equalsIgnoreCase(estado);
                actualizarEstadoMesa(id, ocupada);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =========================================================
    // ACTUALIZAR LABEL DE ESTADO EN PANTALLA
    // =========================================================
    public void actualizarEstadoMesa(int numeroMesa, boolean ocupada) {
        String estado = ocupada ? "OCUPADA" : "LIBRE";
        switch (numeroMesa) {
            case 1  -> jLabel4.setText("Estado: " + estado);
            case 2  -> jLabel5.setText("Estado: " + estado);
            case 3  -> jLabel7.setText("Estado: " + estado);
            case 4  -> jLabel8.setText("Estado: " + estado);
            case 5  -> jLabel10.setText("Estado: " + estado);
            case 6  -> jLabel12.setText("Estado: " + estado);
            case 7  -> jLabel13.setText("Estado: " + estado);
            case 8  -> jLabel14.setText("Estado: " + estado);
            case 9  -> jLabel15.setText("Estado: " + estado);
            case 10 -> jLabel16.setText("Estado: " + estado);
            case 11 -> jLabel17.setText("Estado: " + estado);
            case 12 -> jLabel3.setText("Estado: " + estado);
        }
    }

    // =========================================================
    // ACTUALIZAR ESTADO DE MESA EN BD
    // =========================================================
    private void actualizarMesaEnBD(int mesaId, boolean ocupada) {
        try (Connection con = capa.datos.ConexionSQL.getConexionSqlServer()) {
            String estado = ocupada ? "OCUPADA" : "LIBRE";
            PreparedStatement ps = con.prepareStatement(
                "UPDATE Mesas SET Estado = ? WHERE Id = ?"
            );
            ps.setString(1, estado);
            ps.setInt(2, mesaId);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =========================================================
    // MOSTRAR RESUMEN DE MESA EN jTable1
    // =========================================================
    public void mostrarResumenMesa(int numeroMesa) {
        parent.cargarResumenMesa(numeroMesa, jTable1);
    }
    
    // =========================================================
    // ELIMINAR PERSONA DE LA MESA
    // Elimina la Venta (y sus DetalleVentas) de la persona seleccionada
    // Si la mesa queda sin personas, se marca como LIBRE
    // =========================================================
    private void eliminarPersonaSeleccionada() {
        int fila = jTable1.getSelectedRow();

        if (fila < 0) {
            JOptionPane.showMessageDialog(this,
                "Selecciona una persona de la tabla para eliminar.",
                "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Object ventaIdObj = jTable1.getValueAt(fila, 0);
        if (ventaIdObj == null || ventaIdObj.toString().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "No puedes eliminar la fila de TOTAL.\nSelecciona una persona.",
                "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int ventaId;
        try {
            ventaId = Integer.parseInt(ventaIdObj.toString());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "Selecciona una persona válida.",
                "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Obtener nombre de persona para el mensaje
        String nombrePersona = jTable1.getValueAt(fila, 1).toString();

        int confirmar = JOptionPane.showConfirmDialog(this,
            "¿Eliminar a " + nombrePersona + " y todos sus productos?",
            "Confirmar eliminación",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);

        if (confirmar != JOptionPane.YES_OPTION) return;

        try (Connection con = capa.datos.ConexionSQL.getConexionSqlServer()) {
            con.setAutoCommit(false);

            try {
                // 1. Eliminar DetalleVentas de esa persona
                PreparedStatement psDetalle = con.prepareStatement(
                    "DELETE FROM DetalleVentas WHERE VentaID = ?"
                );
                psDetalle.setInt(1, ventaId);
                psDetalle.executeUpdate();

                // 2. Obtener la mesa antes de eliminar la venta
                int mesaId = parent.obtenerMesaActual();

                // 3. Eliminar la Venta de esa persona
                PreparedStatement psVenta = con.prepareStatement(
                    "DELETE FROM Ventas WHERE VentaID = ?"
                );
                psVenta.setInt(1, ventaId);
                psVenta.executeUpdate();

                // 4. Verificar si quedan más personas en la mesa
                PreparedStatement psContar = con.prepareStatement(
                    "SELECT COUNT(*) FROM Ventas WHERE MesaId = ? AND Estado = 'ABIERTA'"
                );
                psContar.setInt(1, mesaId);
                ResultSet rs = psContar.executeQuery();
                int personasRestantes = 0;
                if (rs.next()) personasRestantes = rs.getInt(1);

                // 5. Si no quedan personas, liberar la mesa
                if (personasRestantes == 0 && mesaId != 0) {
                    PreparedStatement psLiberar = con.prepareStatement(
                        "UPDATE Mesas SET Estado = 'LIBRE' WHERE Id = ?"
                    );
                    psLiberar.setInt(1, mesaId);
                    psLiberar.executeUpdate();
                    actualizarEstadoMesa(mesaId, false);
                }

                con.commit();

                // 6. Limpiar jTable1 de productos si era la persona activa
                if (ventaId == parent.obtenerIdVentaActual()) {
                    parent.seleccionarMesa(mesaId); // limpia tabla y resetea idVentaActual
                }

                // 7. Refrescar tabla de personas
                mostrarResumenMesa(mesaId);

                JOptionPane.showMessageDialog(this,
                    nombrePersona + " eliminada correctamente.",
                    "Éxito", JOptionPane.INFORMATION_MESSAGE);

            } catch (Exception ex) {
                con.rollback();
                JOptionPane.showMessageDialog(this,
                    "Error al eliminar persona: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this,
                "Error de conexión: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    // =========================================================
    // LIMPIAR MESA COMPLETA
    // Borra todas las personas y productos de la mesa activa
    // Marca la mesa como LIBRE y limpia la UI
    // =========================================================
    private void limpiarMesaCompleta() {
        int mesaId = parent.obtenerMesaActual();

        if (mesaId == 0) {
            JOptionPane.showMessageDialog(this,
                "Selecciona una mesa primero.",
                "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Contar cuántas personas hay antes de confirmar
        int totalPersonas = 0;
        try (Connection con = capa.datos.ConexionSQL.getConexionSqlServer()) {
            PreparedStatement psContar = con.prepareStatement(
                "SELECT COUNT(*) FROM Ventas WHERE MesaId = ? AND Estado = 'ABIERTA'"
            );
            psContar.setInt(1, mesaId);
            ResultSet rs = psContar.executeQuery();
            if (rs.next()) totalPersonas = rs.getInt(1);
        } catch (Exception e) {
            e.printStackTrace();
        }

        if (totalPersonas == 0) {
            JOptionPane.showMessageDialog(this,
                "La mesa ya está vacía.",
                "Aviso", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        int confirmar = JOptionPane.showConfirmDialog(this,
            "¿Limpiar Mesa " + mesaId + " completamente?\n"
            + "Se eliminarán " + totalPersonas + " persona(s) y todos sus productos.\n"
            + "Esta acción no se puede deshacer.",
            "Confirmar limpieza de mesa",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);

        if (confirmar != JOptionPane.YES_OPTION) return;

        try (Connection con = capa.datos.ConexionSQL.getConexionSqlServer()) {
            con.setAutoCommit(false);
            try {
                // 1. Obtener todos los VentaID de la mesa
                PreparedStatement psVentas = con.prepareStatement(
                    "SELECT VentaID FROM Ventas WHERE MesaId = ? AND Estado = 'ABIERTA'"
                );
                psVentas.setInt(1, mesaId);
                ResultSet rsVentas = psVentas.executeQuery();

                // 2. Eliminar DetalleVentas de cada venta
                PreparedStatement psDetalle = con.prepareStatement(
                    "DELETE FROM DetalleVentas WHERE VentaID = ?"
                );
                while (rsVentas.next()) {
                    psDetalle.setInt(1, rsVentas.getInt("VentaID"));
                    psDetalle.executeUpdate();
                }

                // 3. Eliminar todas las Ventas de la mesa
                PreparedStatement psEliminarVentas = con.prepareStatement(
                    "DELETE FROM Ventas WHERE MesaId = ? AND Estado = 'ABIERTA'"
                );
                psEliminarVentas.setInt(1, mesaId);
                psEliminarVentas.executeUpdate();

                // 4. Marcar mesa como LIBRE en BD
                PreparedStatement psLiberar = con.prepareStatement(
                    "UPDATE Mesas SET Estado = 'LIBRE' WHERE Id = ?"
                );
                psLiberar.setInt(1, mesaId);
                psLiberar.executeUpdate();

                con.commit();

                // 5. Actualizar label de estado en pantalla
                actualizarEstadoMesa(mesaId, false);

                // 6. Limpiar jTable1 de productos en FrmRegistrarVentas
                parent.seleccionarMesa(mesaId);

                // 7. Limpiar tabla de personas
                javax.swing.table.DefaultTableModel modelo =
                    (javax.swing.table.DefaultTableModel) jTable1.getModel();
                modelo.setRowCount(0);

                JOptionPane.showMessageDialog(this,
                    "Mesa " + mesaId + " limpiada correctamente.",
                    "Éxito", JOptionPane.INFORMATION_MESSAGE);

            } catch (Exception ex) {
                con.rollback();
                JOptionPane.showMessageDialog(this,
                    "Error al limpiar mesa: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this,
                "Error de conexión: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel6 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        Mesa2 = new javax.swing.JButton();
        Mesa4 = new javax.swing.JButton();
        Mesa5 = new javax.swing.JButton();
        Mesa1 = new javax.swing.JButton();
        Mesa6 = new javax.swing.JButton();
        Mesa3 = new javax.swing.JButton();
        Mesa7 = new javax.swing.JButton();
        Mesa8 = new javax.swing.JButton();
        Mesa12 = new javax.swing.JButton();
        Mesa9 = new javax.swing.JButton();
        Mesa10 = new javax.swing.JButton();
        lblNieveEnVaso = new javax.swing.JLabel();
        lblTortaEspecial = new javax.swing.JLabel();
        lblPepihuates = new javax.swing.JLabel();
        lblFresasConCrema = new javax.swing.JLabel();
        lblNieveEnCono = new javax.swing.JLabel();
        lblNachos = new javax.swing.JLabel();
        lblChalupa = new javax.swing.JLabel();
        lblPastelHelado = new javax.swing.JLabel();
        lblTortaDeJamon = new javax.swing.JLabel();
        lblTortaDePierna = new javax.swing.JLabel();
        lblHelados = new javax.swing.JLabel();
        Mesa11 = new javax.swing.JButton();
        lblChalupa1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        btnAgregarpersonas = new javax.swing.JButton();
        btnElimarpersonas = new javax.swing.JButton();
        btnLimpiarmesa = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel6.setText("Nachos");

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel9.setText("Nachos");

        jLabel11.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel11.setText("Nachos");

        jLabel18.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel18.setText("Nachos");

        jPanel1.setBackground(new java.awt.Color(255, 51, 51));
        jPanel1.setForeground(new java.awt.Color(255, 255, 255));
        jPanel1.setPreferredSize(new java.awt.Dimension(1220, 750));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(980, 390, -1, -1));

        Mesa2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Iconos/mesa.png"))); // NOI18N
        Mesa2.setContentAreaFilled(false);
        Mesa2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Mesa2ActionPerformed(evt);
            }
        });
        jPanel1.add(Mesa2, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 20, 150, 130));

        Mesa4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Iconos/mesa.png"))); // NOI18N
        Mesa4.setContentAreaFilled(false);
        Mesa4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Mesa4ActionPerformed(evt);
            }
        });
        jPanel1.add(Mesa4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 210, 170, 150));

        Mesa5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Iconos/mesa.png"))); // NOI18N
        Mesa5.setContentAreaFilled(false);
        Mesa5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Mesa5ActionPerformed(evt);
            }
        });
        jPanel1.add(Mesa5, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 210, 170, 150));

        Mesa1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Iconos/mesa.png"))); // NOI18N
        Mesa1.setContentAreaFilled(false);
        Mesa1.setFocusPainted(false);
        Mesa1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Mesa1ActionPerformed(evt);
            }
        });
        jPanel1.add(Mesa1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, 160, 120));

        Mesa6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Iconos/mesa.png"))); // NOI18N
        Mesa6.setContentAreaFilled(false);
        Mesa6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Mesa6ActionPerformed(evt);
            }
        });
        jPanel1.add(Mesa6, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 220, 140, 130));

        Mesa3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Iconos/mesa.png"))); // NOI18N
        Mesa3.setContentAreaFilled(false);
        Mesa3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Mesa3ActionPerformed(evt);
            }
        });
        jPanel1.add(Mesa3, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 20, 170, 130));

        Mesa7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Iconos/mesa.png"))); // NOI18N
        Mesa7.setContentAreaFilled(false);
        Mesa7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Mesa7ActionPerformed(evt);
            }
        });
        jPanel1.add(Mesa7, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 400, 160, 140));

        Mesa8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Iconos/mesa.png"))); // NOI18N
        Mesa8.setContentAreaFilled(false);
        Mesa8.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        Mesa8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Mesa8ActionPerformed(evt);
            }
        });
        jPanel1.add(Mesa8, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 400, 170, 140));

        Mesa12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Iconos/mesa.png"))); // NOI18N
        Mesa12.setContentAreaFilled(false);
        Mesa12.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Mesa12ActionPerformed(evt);
            }
        });
        jPanel1.add(Mesa12, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 590, 140, 110));

        Mesa9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Iconos/mesa.png"))); // NOI18N
        Mesa9.setContentAreaFilled(false);
        Mesa9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Mesa9ActionPerformed(evt);
            }
        });
        jPanel1.add(Mesa9, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 400, 160, 140));

        Mesa10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Iconos/mesa.png"))); // NOI18N
        Mesa10.setContentAreaFilled(false);
        Mesa10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Mesa10ActionPerformed(evt);
            }
        });
        jPanel1.add(Mesa10, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 600, 120, 90));

        lblNieveEnVaso.setBackground(new java.awt.Color(255, 255, 255));
        lblNieveEnVaso.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        lblNieveEnVaso.setForeground(new java.awt.Color(255, 255, 255));
        lblNieveEnVaso.setText("Mesa 5");
        jPanel1.add(lblNieveEnVaso, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 340, 120, -1));

        lblTortaEspecial.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        lblTortaEspecial.setForeground(new java.awt.Color(255, 255, 255));
        lblTortaEspecial.setText("Mesa 10");
        jPanel1.add(lblTortaEspecial, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 690, 90, -1));

        lblPepihuates.setBackground(new java.awt.Color(255, 255, 255));
        lblPepihuates.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        lblPepihuates.setForeground(new java.awt.Color(255, 255, 255));
        lblPepihuates.setText("Mesa 2");
        jPanel1.add(lblPepihuates, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 140, 180, -1));

        lblFresasConCrema.setBackground(new java.awt.Color(255, 255, 255));
        lblFresasConCrema.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        lblFresasConCrema.setForeground(new java.awt.Color(255, 255, 255));
        lblFresasConCrema.setText("Mesa 3");
        jPanel1.add(lblFresasConCrema, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 140, 120, -1));

        lblNieveEnCono.setBackground(new java.awt.Color(255, 255, 255));
        lblNieveEnCono.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        lblNieveEnCono.setForeground(new java.awt.Color(255, 255, 255));
        lblNieveEnCono.setText("Mesa 4");
        jPanel1.add(lblNieveEnCono, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 340, 180, -1));

        lblNachos.setBackground(new java.awt.Color(255, 255, 255));
        lblNachos.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        lblNachos.setForeground(new java.awt.Color(255, 255, 255));
        lblNachos.setText("Mesa 1 ");
        jPanel1.add(lblNachos, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 140, 180, -1));

        lblChalupa.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        lblChalupa.setForeground(new java.awt.Color(255, 255, 255));
        lblChalupa.setText("Mesa 12");
        jPanel1.add(lblChalupa, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 690, 180, -1));

        lblPastelHelado.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        lblPastelHelado.setForeground(new java.awt.Color(255, 255, 255));
        lblPastelHelado.setText("Mesa 7");
        jPanel1.add(lblPastelHelado, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 520, 180, -1));

        lblTortaDeJamon.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        lblTortaDeJamon.setForeground(new java.awt.Color(255, 255, 255));
        lblTortaDeJamon.setText("Mesa 8");
        jPanel1.add(lblTortaDeJamon, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 520, 180, -1));

        lblTortaDePierna.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        lblTortaDePierna.setForeground(new java.awt.Color(255, 255, 255));
        lblTortaDePierna.setText("Mesa 9");
        jPanel1.add(lblTortaDePierna, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 520, 130, -1));

        lblHelados.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        lblHelados.setForeground(new java.awt.Color(255, 255, 255));
        lblHelados.setText("Mesa 6");
        jPanel1.add(lblHelados, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 340, 130, -1));

        Mesa11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Iconos/mesa.png"))); // NOI18N
        Mesa11.setContentAreaFilled(false);
        Mesa11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Mesa11ActionPerformed(evt);
            }
        });
        jPanel1.add(Mesa11, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 600, 120, 90));

        lblChalupa1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        lblChalupa1.setForeground(new java.awt.Color(255, 255, 255));
        lblChalupa1.setText("Mesa 11");
        jPanel1.add(lblChalupa1, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 690, 180, -1));

        jTable1.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Mesa", "Personas", "Productos", "Total por persona"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, true, true, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(jTable1);
        if (jTable1.getColumnModel().getColumnCount() > 0) {
            jTable1.getColumnModel().getColumn(0).setResizable(false);
        }

        btnAgregarpersonas.setBackground(new java.awt.Color(51, 255, 102));
        btnAgregarpersonas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Iconos/Agregarpersona.png"))); // NOI18N
        btnAgregarpersonas.setText("Agregar persona");
        btnAgregarpersonas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarpersonasActionPerformed(evt);
            }
        });

        btnElimarpersonas.setBackground(new java.awt.Color(255, 255, 102));
        btnElimarpersonas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Iconos/deletepe.png"))); // NOI18N
        btnElimarpersonas.setText("Eliminar persona");
        btnElimarpersonas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnElimarpersonasActionPerformed(evt);
            }
        });

        btnLimpiarmesa.setBackground(new java.awt.Color(255, 51, 51));
        btnLimpiarmesa.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btnLimpiarmesa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Iconos/limpiarmesas.png"))); // NOI18N
        btnLimpiarmesa.setText("Limpiar ");
        btnLimpiarmesa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarmesaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 517, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(btnAgregarpersonas, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnElimarpersonas, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnLimpiarmesa, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnLimpiarmesa, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(btnElimarpersonas, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(btnAgregarpersonas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 637, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(21, 21, 21))
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 30, 520, 750));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 22)); // NOI18N
        jLabel3.setText("Estado:");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 720, -1, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 22)); // NOI18N
        jLabel4.setText("Estado:");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 170, -1, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 22)); // NOI18N
        jLabel5.setText("Estado:");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 170, -1, -1));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 22)); // NOI18N
        jLabel7.setText("Estado:");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 170, -1, -1));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 22)); // NOI18N
        jLabel8.setText("Estado:");
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 370, -1, -1));

        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 22)); // NOI18N
        jLabel10.setText("Estado:");
        jPanel1.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 370, -1, -1));

        jLabel12.setFont(new java.awt.Font("Segoe UI", 0, 22)); // NOI18N
        jLabel12.setText("Estado:");
        jPanel1.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 370, -1, -1));

        jLabel13.setFont(new java.awt.Font("Segoe UI", 0, 22)); // NOI18N
        jLabel13.setText("Estado:");
        jPanel1.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 550, -1, -1));

        jLabel14.setFont(new java.awt.Font("Segoe UI", 0, 22)); // NOI18N
        jLabel14.setText("Estado:");
        jPanel1.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 550, -1, -1));

        jLabel15.setFont(new java.awt.Font("Segoe UI", 0, 22)); // NOI18N
        jLabel15.setText("Estado:");
        jPanel1.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 550, -1, -1));

        jLabel16.setFont(new java.awt.Font("Segoe UI", 0, 22)); // NOI18N
        jLabel16.setText("Estado:");
        jPanel1.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 720, -1, -1));

        jLabel17.setFont(new java.awt.Font("Segoe UI", 0, 22)); // NOI18N
        jLabel17.setText("Estado:");
        jPanel1.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 720, -1, -1));

        jLabel2.setText("Aqui se mostraria la seleccion de productos y personas en la mesa y el total de cada uno y el total de la mesa es la idea");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 770, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 1279, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 6, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 985, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void Mesa11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Mesa11ActionPerformed
       parent.seleccionarMesa(11);
        actualizarMesaEnBD(11, true);
        actualizarEstadoMesa(11, true);
        mostrarResumenMesa(11);
    }//GEN-LAST:event_Mesa11ActionPerformed

    private void Mesa9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Mesa9ActionPerformed
         parent.seleccionarMesa(9);
        actualizarMesaEnBD(9, true);
        actualizarEstadoMesa(9, true);
        mostrarResumenMesa(9);
    }//GEN-LAST:event_Mesa9ActionPerformed

    private void Mesa8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Mesa8ActionPerformed
         parent.seleccionarMesa(8);
        actualizarMesaEnBD(8, true);
        actualizarEstadoMesa(8, true);
        mostrarResumenMesa(8);
    }//GEN-LAST:event_Mesa8ActionPerformed

    private void Mesa7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Mesa7ActionPerformed
       parent.seleccionarMesa(7);
        actualizarMesaEnBD(7, true);
        actualizarEstadoMesa(7, true);
        mostrarResumenMesa(7);
    }//GEN-LAST:event_Mesa7ActionPerformed

    private void Mesa3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Mesa3ActionPerformed
       parent.seleccionarMesa(3);
        actualizarMesaEnBD(3, true);
        actualizarEstadoMesa(3, true);
        mostrarResumenMesa(3);
    }//GEN-LAST:event_Mesa3ActionPerformed

    private void Mesa6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Mesa6ActionPerformed
       parent.seleccionarMesa(6);
        actualizarMesaEnBD(6, true);
        actualizarEstadoMesa(6, true);
        mostrarResumenMesa(6);
    }//GEN-LAST:event_Mesa6ActionPerformed

    private void Mesa5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Mesa5ActionPerformed
       parent.seleccionarMesa(5);
        actualizarMesaEnBD(5, true);
        actualizarEstadoMesa(5, true);
        mostrarResumenMesa(5);
    }//GEN-LAST:event_Mesa5ActionPerformed

    private void Mesa4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Mesa4ActionPerformed
parent.seleccionarMesa(4);
        actualizarMesaEnBD(4, true);
        actualizarEstadoMesa(4, true);
        mostrarResumenMesa(4);
    }//GEN-LAST:event_Mesa4ActionPerformed

    private void Mesa2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Mesa2ActionPerformed
       parent.seleccionarMesa(2);
        actualizarMesaEnBD(2, true);
        actualizarEstadoMesa(2, true);
        mostrarResumenMesa(2);
    }//GEN-LAST:event_Mesa2ActionPerformed

    private void Mesa10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Mesa10ActionPerformed
       parent.seleccionarMesa(10);
        actualizarMesaEnBD(10, true);
        actualizarEstadoMesa(10, true);
        mostrarResumenMesa(10);
    }//GEN-LAST:event_Mesa10ActionPerformed

    private void Mesa12ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Mesa12ActionPerformed
      parent.seleccionarMesa(12);
        actualizarMesaEnBD(12, true);
        actualizarEstadoMesa(12, true);
        mostrarResumenMesa(12);
    }//GEN-LAST:event_Mesa12ActionPerformed

    private void Mesa1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Mesa1ActionPerformed
 parent.seleccionarMesa(1);
        actualizarMesaEnBD(1, true);
        actualizarEstadoMesa(1, true);
        mostrarResumenMesa(1);
    }//GEN-LAST:event_Mesa1ActionPerformed

    private void btnAgregarpersonasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarpersonasActionPerformed
           parent.agregarPersonaAMesa();
        // Refrescar tabla de personas de la mesa actual
        mostrarResumenMesa(parent.obtenerMesaActual());
    }//GEN-LAST:event_btnAgregarpersonasActionPerformed

    private void btnElimarpersonasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnElimarpersonasActionPerformed
        eliminarPersonaSeleccionada();
    }//GEN-LAST:event_btnElimarpersonasActionPerformed

    private void btnLimpiarmesaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarmesaActionPerformed
    limpiarMesaCompleta();
    }//GEN-LAST:event_btnLimpiarmesaActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    protected javax.swing.JButton Mesa1;
    protected javax.swing.JButton Mesa10;
    protected javax.swing.JButton Mesa11;
    protected javax.swing.JButton Mesa12;
    protected javax.swing.JButton Mesa2;
    protected javax.swing.JButton Mesa3;
    protected javax.swing.JButton Mesa4;
    protected javax.swing.JButton Mesa5;
    protected javax.swing.JButton Mesa6;
    protected javax.swing.JButton Mesa7;
    protected javax.swing.JButton Mesa8;
    protected javax.swing.JButton Mesa9;
    private javax.swing.JButton btnAgregarpersonas;
    private javax.swing.JButton btnElimarpersonas;
    private javax.swing.JButton btnLimpiarmesa;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel lblChalupa;
    private javax.swing.JLabel lblChalupa1;
    private javax.swing.JLabel lblFresasConCrema;
    private javax.swing.JLabel lblHelados;
    private javax.swing.JLabel lblNachos;
    private javax.swing.JLabel lblNieveEnCono;
    private javax.swing.JLabel lblNieveEnVaso;
    private javax.swing.JLabel lblPastelHelado;
    private javax.swing.JLabel lblPepihuates;
    private javax.swing.JLabel lblTortaDeJamon;
    private javax.swing.JLabel lblTortaDePierna;
    private javax.swing.JLabel lblTortaEspecial;
    // End of variables declaration//GEN-END:variables
}
