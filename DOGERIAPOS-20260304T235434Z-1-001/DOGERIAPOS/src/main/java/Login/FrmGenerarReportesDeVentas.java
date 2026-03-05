package Login;


import capa.datos.ConexionSQL;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;


public class FrmGenerarReportesDeVentas extends javax.swing.JFrame {


   public FrmGenerarReportesDeVentas() {
    this.setUndecorated(true); // 👈 QUITA X, minimizar y maximizar
    this.setContentPane(new ImagendeFondo());
    initComponents();
    this.setExtendedState(JFrame.MAXIMIZED_BOTH); // 👈 pantalla completa
}


    
    public class ImagendeFondo extends JPanel{ // Para ponerle fondo al JFrame

        /**
         *
         * @param g
         */
         
      @Override
        public void paintComponent(Graphics g) {
            super.paintComponent(g);

            
            ImageIcon imagen3 = new ImageIcon(getClass().getResource("/FondosFrame/FondoAzul3.jpg"));
            g.drawImage(imagen3.getImage(), 0, 0, getWidth(), getHeight(), this);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        btnDescargar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnSalir = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        btnBuscador = new javax.swing.JButton();
        txtFechas = new javax.swing.JTextField();
        jSeparator1 = new javax.swing.JSeparator();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Generar reporte");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
        jLabel1.setText("Reporte de ventas");

        btnDescargar.setBackground(new java.awt.Color(115, 164, 239));
        btnDescargar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnDescargar.setForeground(new java.awt.Color(255, 255, 255));
        btnDescargar.setText("Descargar Archivo");
        btnDescargar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDescargarActionPerformed(evt);
            }
        });

        btnLimpiar.setBackground(new java.awt.Color(115, 164, 239));
        btnLimpiar.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnLimpiar.setForeground(new java.awt.Color(255, 255, 255));
        btnLimpiar.setText("Limpiar Tabla");
        btnLimpiar.setBorder(null);
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });

        btnSalir.setBackground(new java.awt.Color(255, 51, 51));
        btnSalir.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnSalir.setForeground(new java.awt.Color(255, 255, 255));
        btnSalir.setText("Salir");
        btnSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalirActionPerformed(evt);
            }
        });

        jTable1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "ID Venta", "Fecha", "ID Producto", "Cantidad", "Precio Untario", "Subtotal", "Total Venta", "Efectivo Recibido", "Cambio"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, true, true, true, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(jTable1);

        btnBuscador.setBackground(new java.awt.Color(115, 164, 239));
        btnBuscador.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnBuscador.setForeground(new java.awt.Color(255, 255, 255));
        btnBuscador.setText("Buscador");
        btnBuscador.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscadorActionPerformed(evt);
            }
        });

        txtFechas.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N

        jSeparator1.setBackground(new java.awt.Color(0, 0, 0));
        jSeparator1.setForeground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnDescargar, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnLimpiar, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnSalir, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 285, Short.MAX_VALUE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnBuscador, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(txtFechas))))
                    .addComponent(jSeparator1))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 732, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnBuscador, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtFechas, javax.swing.GroupLayout.DEFAULT_SIZE, 57, Short.MAX_VALUE))
                        .addGap(32, 32, 32)
                        .addComponent(btnDescargar, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(27, 27, 27)
                        .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 192, Short.MAX_VALUE)
                        .addComponent(btnSalir, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(26, 26, 26))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnDescargarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDescargarActionPerformed
 DefaultTableModel modelo = new DefaultTableModel();
    modelo.addColumn("ID Venta");
    modelo.addColumn("ID Producto");
    modelo.addColumn("Fecha y Hora");
    modelo.addColumn("Cantidad");
    modelo.addColumn("Precio Unitario");
    modelo.addColumn("Total Producto");
    modelo.addColumn("Efectivo Recibido");
    modelo.addColumn("Cambio");

    double totalDelDia = 0.0;

    try (Connection con = ConexionSQL.getConexionSqlServer()) {
        // Establecer idioma español para fechas
        try (Statement stLang = con.createStatement()) {
            stLang.execute("SET LANGUAGE Spanish");
        }

        String sql = "SELECT v.VentaID, dv.ProductoID, FORMAT(v.FechaHora, 'dddd, dd MMMM yyyy HH:mm:ss', 'es-ES') AS FechaHoraFormateada, " +
                     "dv.Cantidad, dv.PrecioUnitario, (dv.Cantidad * dv.PrecioUnitario) AS TotalProducto, " +
                     "v.EfectivoRecibido, v.Cambio " +
                     "FROM Ventas v " +
                     "INNER JOIN DetalleVentas dv ON v.VentaID = dv.VentaID " +
                     "WHERE CONVERT(date, v.FechaHora) = CONVERT(date, GETDATE()) " +
                     "ORDER BY v.FechaHora DESC";

        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                int idVenta = rs.getInt("VentaID");
                int idProducto = rs.getInt("ProductoID");
                String fecha = rs.getString("FechaHoraFormateada");
                int cantidad = rs.getInt("Cantidad");
                double precioUnitario = rs.getDouble("PrecioUnitario");
                double totalProducto = rs.getDouble("TotalProducto");
                double efectivo = rs.getDouble("EfectivoRecibido");
                double cambio = rs.getDouble("Cambio");

                totalDelDia += totalProducto;

                modelo.addRow(new Object[]{
                    idVenta, idProducto, fecha, cantidad, precioUnitario, totalProducto, efectivo, cambio
                });
            }
        }

        // Fila total del día (solo en columna Total Producto)
        modelo.addRow(new Object[]{"", "", "", "", "TOTAL DEL DÍA:", totalDelDia, "", ""});

        // Actualizar tabla
        jTable1.setModel(modelo);

        // Formatear tabla
        JTableHeader header = jTable1.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 16));
        jTable1.setRowHeight(25);

        // Exportar CSV
        exportarModeloACSV(modelo);

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Error al cargar datos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}

// Método para exportar modelo a CSV
private void exportarModeloACSV(DefaultTableModel modelo) {

    JFileChooser chooser = new JFileChooser();
    chooser.setDialogTitle("Guardar Reporte de Ventas");
    chooser.setFileSelectionMode(JFileChooser.FILES_ONLY);

    // Filtro para CSV
    chooser.setAcceptAllFileFilterUsed(false);
    chooser.addChoosableFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Archivo CSV (*.csv)", "csv"));

    // Nombre sugerido
    chooser.setSelectedFile(new File("ReporteVentasDelDia.csv"));

    int seleccion = chooser.showSaveDialog(null);

    if (seleccion != JFileChooser.APPROVE_OPTION) {
        return; // Usuario canceló
    }

    File archivo = chooser.getSelectedFile();

    // Si no termina en .csv, agregarlo
    if (!archivo.getName().toLowerCase().endsWith(".csv")) {
        archivo = new File(archivo.getAbsolutePath() + ".csv");
    }

    try (java.io.OutputStreamWriter fw = new java.io.OutputStreamWriter(
            new java.io.FileOutputStream(archivo), "UTF-8")) {

        // BOM para Excel
        fw.write('\ufeff');

        // Encabezados
        for (int i = 0; i < modelo.getColumnCount(); i++) {
            fw.write(modelo.getColumnName(i));
            if (i != modelo.getColumnCount() - 1) {
                fw.write(",");
            }
        }
        fw.write("\n");

        // Filas
        for (int fila = 0; fila < modelo.getRowCount(); fila++) {
            for (int col = 0; col < modelo.getColumnCount(); col++) {
                Object valor = modelo.getValueAt(fila, col);
                String texto = valor != null ? valor.toString() : "";
                if (texto.contains(",")) {
                    texto = "\"" + texto + "\"";
                }
                fw.write(texto);

                if (col != modelo.getColumnCount() - 1) {
                    fw.write(",");
                }
            }
            fw.write("\n");
        }

        fw.flush();
        JOptionPane.showMessageDialog(null, "Archivo CSV guardado correctamente:\n" + archivo.getAbsolutePath());

    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Error al exportar archivo: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_btnDescargarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        DefaultTableModel modelo = (DefaultTableModel) jTable1.getModel();
        modelo.setRowCount(0);
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalirActionPerformed
        FrmMenuAdmin frm = new FrmMenuAdmin();
        frm.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnSalirActionPerformed

    private void btnBuscadorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscadorActionPerformed
       String fechaInput = txtFechas.getText().trim();

    if (fechaInput.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Por favor ingresa una fecha en formato dd/MM/yyyy");
        return;
    }

    try {
        java.text.SimpleDateFormat formatoEntrada = new java.text.SimpleDateFormat("dd/MM/yyyy");
        formatoEntrada.setLenient(false);
        java.util.Date fechaUtil = formatoEntrada.parse(fechaInput);
        java.sql.Date fechaSQL = new java.sql.Date(fechaUtil.getTime());

        String sql = "SELECT v.VentaID, " +
                     "FORMAT(v.FechaHora, 'dd/MM/yyyy HH:mm:ss') AS FechaHoraFormateada, " +
                     "dv.ProductoID, dv.Cantidad, dv.PrecioUnitario, " +
                     "(dv.Cantidad * dv.PrecioUnitario) AS Subtotal, " +
                     "v.Total, v.EfectivoRecibido, v.Cambio " +
                     "FROM Ventas v " +
                     "INNER JOIN DetalleVentas dv ON v.VentaID = dv.VentaID " +
                     "WHERE CONVERT(date, v.FechaHora) = ? " +
                     "ORDER BY v.FechaHora DESC";

        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("ID Venta");
        modelo.addColumn("Fecha");
        modelo.addColumn("ID Producto");
        modelo.addColumn("Cantidad");
        modelo.addColumn("Precio Unitario");
        modelo.addColumn("Subtotal");
        modelo.addColumn("Total Venta");
        modelo.addColumn("Efectivo Recibido");
        modelo.addColumn("Cambio");

        double totalDelDia = 0.0;

        try (Connection con = ConexionSQL.getConexionSqlServer();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setDate(1, fechaSQL);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                int idVenta = rs.getInt("VentaID");
                String fecha = rs.getString("FechaHoraFormateada");
                int idProducto = rs.getInt("ProductoID");
                int cantidad = rs.getInt("Cantidad");
                double precioUnitario = rs.getDouble("PrecioUnitario");
                double subtotal = rs.getDouble("Subtotal");
                double total = rs.getDouble("Total");
                double efectivo = rs.getDouble("EfectivoRecibido");
                double cambio = rs.getDouble("Cambio");

                totalDelDia += subtotal;

                modelo.addRow(new Object[]{
                    idVenta,
                    fecha,
                    idProducto,
                    cantidad,
                    String.format("%.2f", precioUnitario),
                    String.format("%.2f", subtotal),
                    String.format("%.2f", total),
                    String.format("%.2f", efectivo),
                    String.format("%.2f", cambio)
                });
            }

            // Fila total del día
            modelo.addRow(new Object[]{
                "", "", "", "", "", "TOTAL DEL DÍA:", String.format("$%.2f", totalDelDia), "", ""
            });

            jTable1.setModel(modelo);

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al cargar datos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }

    } catch (java.text.ParseException e) {
        JOptionPane.showMessageDialog(this, "Formato de fecha inválido. Debe ser dd/MM/yyyy");
    }
    }//GEN-LAST:event_btnBuscadorActionPerformed


    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(FrmGenerarReportesDeVentas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FrmGenerarReportesDeVentas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FrmGenerarReportesDeVentas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrmGenerarReportesDeVentas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmGenerarReportesDeVentas().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscador;
    private javax.swing.JButton btnDescargar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnSalir;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField txtFechas;
    // End of variables declaration//GEN-END:variables
}
