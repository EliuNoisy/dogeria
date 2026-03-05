
package Login;

import java.awt.BorderLayout;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.table.DefaultTableModel;


public class FrmRegistrarVentas extends javax.swing.JFrame {
private int idVentaActual = 0;
private int mesaActual = 0;


public double obtenerPrecioProducto(String productoId) {
    try (Connection con = capa.datos.ConexionSQL.getConexionSqlServer();
         PreparedStatement ps = con.prepareStatement(
             "SELECT Precio FROM Productos WHERE Id = ?")) {
        ps.setInt(1, Integer.parseInt(productoId));
        ResultSet rs = ps.executeQuery();
        if (rs.next()) return rs.getDouble("Precio");
    } catch (Exception e) {
        e.printStackTrace();
    }
    return 0.0;
}

 public void seleccionarMesa(int mesaId) {
    mesaActual = mesaId;
    idVentaActual = 0;

    DefaultTableModel modelo = (DefaultTableModel) jTable1.getModel();
    modelo.setRowCount(0);
    JlblMuestraTotal.setText("0.00");
    JlblMuestraCambio.setText("0.00");
    jtxtEfectivo.setText("");

    // =====================================================
    // CARGAR TODOS LOS PRODUCTOS DE TODA LA MESA
    // =====================================================
    try (Connection con = capa.datos.ConexionSQL.getConexionSqlServer()) {

        String sql = """
            SELECT d.ProductoID, p.Nombre_Producto, SUM(d.Cantidad) AS Cantidad, SUM(d.Subtotal) AS Subtotal
            FROM DetalleVentas d
            INNER JOIN Productos p ON d.ProductoID = p.Id
            INNER JOIN Ventas v ON d.VentaID = v.VentaID
            WHERE v.MesaId = ? AND v.Estado = 'ABIERTA'
            GROUP BY d.ProductoID, p.Nombre_Producto
        """;

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, mesaId);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            modelo.addRow(new Object[]{
                rs.getString("ProductoID"),
                rs.getString("Nombre_Producto"),
                rs.getInt("Cantidad"),
                rs.getDouble("Subtotal")
            });
        }

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error al cargar productos de la mesa: " + e.getMessage());
    }

    calcularTotal();
}

 
 
    // =========================================================
    // AGREGAR PERSONA A MESA
    // Crea una nueva Venta en BD — NO toca jTable1 de productos
    // =========================================================
    public void agregarPersonaAMesa() {
        if (mesaActual == 0) {
            JOptionPane.showMessageDialog(this, "Selecciona una mesa primero");
            return;
        }

        try (Connection con = capa.datos.ConexionSQL.getConexionSqlServer()) {

            String sql = """
                INSERT INTO Ventas (FechaHora, MesaId, Estado, Total, EfectivoRecibido, Cambio)
                VALUES (GETDATE(), ?, 'ABIERTA', 0, 0, 0)
            """;

            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, mesaActual);
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                idVentaActual = rs.getInt(1);
            }

            JlblMuestraTotal.setText("0.00");

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error al agregar persona: " + e.getMessage());
        }
    }

    // =========================================================
    // SELECCIONAR PERSONA
    // Carga los productos de esa persona en jTable1
    // Llamado desde pagemesas al hacer clic en una fila
    // =========================================================
    public void seleccionarPersona(int ventaId) {
        idVentaActual = ventaId;

        DefaultTableModel modelo = (DefaultTableModel) jTable1.getModel();
        modelo.setRowCount(0);

        try (Connection con = capa.datos.ConexionSQL.getConexionSqlServer()) {

            String sql = """
                SELECT d.ProductoID, p.Nombre_Producto, d.Cantidad, d.Subtotal
                FROM DetalleVentas d
                INNER JOIN Productos p ON d.ProductoID = p.Id
                WHERE d.VentaID = ?
            """;

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, ventaId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                modelo.addRow(new Object[]{
                    rs.getString("ProductoID"),
                    rs.getString("Nombre_Producto"),
                    rs.getInt("Cantidad"),
                    rs.getDouble("Subtotal")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        calcularTotal();
         // ✅ ESTA ES LA LÍNEA NUEVA — selecciona la primera fila automáticamente
    if (modelo.getRowCount() > 0) {
        jTable1.setRowSelectionInterval(0, 0);
    }
    }

    // =========================================================
    // CREAR VENTA DIRECTA — sin mesa (venta rápida)
    // =========================================================
    private void crearVentaDirecta() {
        try (Connection con = capa.datos.ConexionSQL.getConexionSqlServer()) {

            String sql = """
                INSERT INTO Ventas (FechaHora, MesaId, Estado, Total, EfectivoRecibido, Cambio)
                VALUES (GETDATE(), NULL, 'ABIERTA', 0, 0, 0)
            """;

            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                idVentaActual = rs.getInt(1);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Error al crear venta directa: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // =========================================================
    // CARGAR RESUMEN MESA — para la tabla de pagemesas
    // =========================================================
    public void cargarResumenMesa(int numeroMesa, javax.swing.JTable tabla) {
        try (Connection con = capa.datos.ConexionSQL.getConexionSqlServer()) {

            String sql = """
                SELECT 
                    v.VentaID,
                    ISNULL(STRING_AGG(p.Nombre_Producto, ', '), 'Sin productos') AS Productos,
                    ISNULL(SUM(d.Subtotal), 0) AS TotalPersona
                FROM Ventas v
                LEFT JOIN DetalleVentas d ON v.VentaID = d.VentaID
                LEFT JOIN Productos p ON d.ProductoID = p.Id
                WHERE v.MesaId = ? AND v.Estado = 'ABIERTA'
                GROUP BY v.VentaID
            """;

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, numeroMesa);
            ResultSet rs = ps.executeQuery();

            DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
            modelo.setRowCount(0);

            double totalMesa = 0;
            int contadorPersona = 1;

            while (rs.next()) {
                String productos = rs.getString("Productos");
                double totalPersona = rs.getDouble("TotalPersona");
                int ventaId = rs.getInt("VentaID");

                totalMesa += totalPersona;

                modelo.addRow(new Object[]{
                    ventaId,
                    "Persona " + contadorPersona,
                    productos,
                    totalPersona,
                    ""
                });

                contadorPersona++;
            }

            if (contadorPersona > 1) {
                modelo.addRow(new Object[]{
                    "", "", "TOTAL MESA:", totalMesa, ""
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar mesa: " + e.getMessage());
        }
    }

    // =========================================================
    // GETTERS — los usa pagemesas
    // =========================================================
    int obtenerMesaActual() {
        return mesaActual;
    }

    public int obtenerIdVentaActual() {
        return idVentaActual;
    }

    // =========================================================
    // CONSTRUCTOR
    // =========================================================
    public FrmRegistrarVentas() {

        // OBLIGATORIO: antes de initComponents()
        setUndecorated(true);

        initComponents();

        // Renderer multilínea en columna Nombre
        jTable1.getColumnModel().getColumn(1)
               .setCellRenderer(new MultiLineCellRenderer());

        // Listener: al seleccionar fila guarda idVentaActual
        jTable1.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int fila = jTable1.getSelectedRow();
                if (fila != -1) {
                    try {
                        idVentaActual = Integer.parseInt(
                            jTable1.getValueAt(fila, 0).toString()
                        );
                    } catch (NumberFormatException ex) {
                        // ignorar filas sin ID numérico
                    }
                }
            }
        });

        // Anchos de columnas
        jTable1.getColumnModel().getColumn(0).setPreferredWidth(50);   // ID
        jTable1.getColumnModel().getColumn(1).setPreferredWidth(140);  // Nombre
        jTable1.getColumnModel().getColumn(2).setPreferredWidth(60);   // Cantidad
        jTable1.getColumnModel().getColumn(3).setPreferredWidth(125);  // Precio

        content.setLayout(new BorderLayout());

        // Tamaño de hora y fecha
        jLblHora.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15));
        jLblFecha.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15));

        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setResizable(false);
        setLocationRelativeTo(null);

        iniciarRelojyFecha();

        // Autoajustar columnas
        jTable1.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);

        // Página inicial: Comida
        page1Comida p1 = new page1Comida(this);
        p1.setLocation(0, 0);
        content.removeAll();
        content.add(p1, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();

        // Totales iniciales
        JlblMuestraTotal.setText("0.00");
        JlblMuestraCambio.setText("0.00");
    }

    // =========================================================
    // RELOJ Y FECHA
    // =========================================================
    private void iniciarRelojyFecha() {
        TimeZone zonaSonora = TimeZone.getTimeZone("America/Hermosillo");

        Timer timer = new Timer(1000, e -> {
            SimpleDateFormat formatoHora = new SimpleDateFormat("HH:mm:ss");
            SimpleDateFormat formatoFecha = new SimpleDateFormat("dd/MM/yyyy");
            formatoHora.setTimeZone(zonaSonora);
            formatoFecha.setTimeZone(zonaSonora);
            jLblHora.setText(formatoHora.format(new Date()));
            jLblFecha.setText(formatoFecha.format(new Date()));
        });
        timer.start();
    }

    // =========================================================
    // CALCULAR TOTAL
    // =========================================================
    public void calcularTotal() {
        DefaultTableModel modelo = (DefaultTableModel) jTable1.getModel();
        double total = 0.0;

        for (int i = 0; i < modelo.getRowCount(); i++) {
            try {
                double precio = Double.parseDouble(
                    modelo.getValueAt(i, 3).toString().replace(",", "").trim()
                );
                total += precio;
            } catch (NumberFormatException | NullPointerException e) {
                System.out.println("Error al procesar el precio en la fila " + i);
            }
        }

        JlblMuestraTotal.setText(String.format("%.2f", total));
    }

    // =========================================================
    // CALCULAR CAMBIO
    // =========================================================
    public void calcularCambio() {
        String totalText = JlblMuestraTotal.getText().trim();
        if (totalText.isEmpty() || Double.parseDouble(totalText.replace(",", ".")) == 0.0) {
            JlblMuestraCambio.setText("0.00");
            return;
        }
    }

    // =========================================================
    // REINICIAR FORMULARIO
    // =========================================================
    private void reiniciarFormulario() {
        DefaultTableModel modelo = (DefaultTableModel) jTable1.getModel();
        modelo.setRowCount(0);
        JlblMuestraTotal.setText("0.00");
        JlblMuestraCambio.setText("0.00");
        jtxtEfectivo.setText("");
    }

    // =========================================================
    // AGREGAR PRODUCTO A jTable1
    // =========================================================
    void agregarProducto(String id, String nombre, int cantidad, double precioUnitario) {
    try {
        if (idVentaActual == 0) {
            if (mesaActual != 0) {
                // Si la mesa tiene ventas abiertas, usar la primera disponible
                // Si no, crear una nueva venta para esa mesa automáticamente
                try (Connection con = capa.datos.ConexionSQL.getConexionSqlServer();
                     PreparedStatement ps = con.prepareStatement(
                         "SELECT TOP 1 VentaID FROM Ventas WHERE MesaId = ? AND Estado = 'ABIERTA'")) {
                    ps.setInt(1, mesaActual);
                    ResultSet rs = ps.executeQuery();
                    if (rs.next()) {
                        idVentaActual = rs.getInt("VentaID");
                    } else {
                        // No hay venta abierta para esta mesa, crear una
                        agregarPersonaAMesa();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            } else {
                // Venta directa sin mesa
                crearVentaDirecta();
            }
        }

        DefaultTableModel modelo = (DefaultTableModel) jTable1.getModel();
        boolean encontrado = false;

        for (int i = 0; i < modelo.getRowCount(); i++) {
            String idTabla = modelo.getValueAt(i, 0).toString();
            if (idTabla.equals(id)) {
                int cantidadActual = Integer.parseInt(modelo.getValueAt(i, 2).toString());
                int nuevaCantidad = cantidadActual + cantidad;
                double nuevoSubtotal = nuevaCantidad * precioUnitario;
                modelo.setValueAt(nuevaCantidad, i, 2);
                modelo.setValueAt(nuevoSubtotal, i, 3);
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            double subtotal = cantidad * precioUnitario;
            modelo.addRow(new Object[]{id, nombre, cantidad, subtotal});
        }

        calcularTotal();

        if (idVentaActual != 0) {
            guardarProductoEnBD(id, cantidad, precioUnitario);
        }

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this,
            "Error al agregar producto: " + e.getMessage(),
            "Error", JOptionPane.ERROR_MESSAGE);
    }
}
    // =========================================================
    // GUARDAR PRODUCTO EN BD (DetalleVentas) EN TIEMPO REAL
    // =========================================================
    private void guardarProductoEnBD(String productoId, int cantidad, double precioUnitario) {
        try (Connection con = capa.datos.ConexionSQL.getConexionSqlServer()) {

            String sqlCheck = "SELECT DetalleVentaID, Cantidad FROM DetalleVentas WHERE VentaID = ? AND ProductoID = ?";
            PreparedStatement psCheck = con.prepareStatement(sqlCheck);
            psCheck.setInt(1, idVentaActual);
            psCheck.setInt(2, Integer.parseInt(productoId));
            ResultSet rs = psCheck.executeQuery();

            if (rs.next()) {
                int nuevaCantidad = rs.getInt("Cantidad") + cantidad;
                double nuevoSubtotal = nuevaCantidad * precioUnitario;
                PreparedStatement psUpdate = con.prepareStatement(
                    "UPDATE DetalleVentas SET Cantidad=?, Subtotal=? WHERE VentaID=? AND ProductoID=?"
                );
                psUpdate.setInt(1, nuevaCantidad);
                psUpdate.setDouble(2, nuevoSubtotal);
                psUpdate.setInt(3, idVentaActual);
                psUpdate.setInt(4, Integer.parseInt(productoId));
                psUpdate.executeUpdate();
            } else {
                PreparedStatement psInsert = con.prepareStatement(
                    "INSERT INTO DetalleVentas (VentaID, ProductoID, Cantidad, PrecioUnitario, Subtotal) VALUES (?,?,?,?,?)"
                );
                psInsert.setInt(1, idVentaActual);
                psInsert.setInt(2, Integer.parseInt(productoId));
                psInsert.setInt(3, cantidad);
                psInsert.setDouble(4, precioUnitario);
                psInsert.setDouble(5, cantidad * precioUnitario);
                psInsert.executeUpdate();
            }

            PreparedStatement psTotal = con.prepareStatement(
                "UPDATE Ventas SET Total = (SELECT ISNULL(SUM(Subtotal),0) FROM DetalleVentas WHERE VentaID=?) WHERE VentaID=?"
            );
            psTotal.setInt(1, idVentaActual);
            psTotal.setInt(2, idVentaActual);
            psTotal.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =========================================================
    // ACTUALIZAR CANTIDAD EN BD — para botones + y -
    // =========================================================
    private void actualizarCantidadEnBD(String productoId, int nuevaCantidad, double nuevoSubtotal) {
        try (Connection con = capa.datos.ConexionSQL.getConexionSqlServer()) {
            PreparedStatement ps = con.prepareStatement(
                "UPDATE DetalleVentas SET Cantidad=?, Subtotal=? WHERE VentaID=? AND ProductoID=?"
            );
            ps.setInt(1, nuevaCantidad);
            ps.setDouble(2, nuevoSubtotal);
            ps.setInt(3, idVentaActual);
            ps.setInt(4, Integer.parseInt(productoId));
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =========================================================
    // VERIFICAR MESA OCUPADA
    // =========================================================
    private boolean verificarMesaOcupada(int mesaId) {
        try (Connection con = capa.datos.ConexionSQL.getConexionSqlServer()) {
            String sql = "SELECT COUNT(*) FROM Ventas WHERE MesaId = ? AND Estado = 'ABIERTA'";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, mesaId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1) > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
     

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton2 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();
        jButton15 = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        pageBtn3 = new javax.swing.JButton();
        pageBtn1 = new javax.swing.JButton();
        pageBtn2 = new javax.swing.JButton();
        content = new javax.swing.JPanel();
        btnSalir = new javax.swing.JButton();
        Pagemesas = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jBtnCobrar = new javax.swing.JButton();
        jlblTotal = new javax.swing.JLabel();
        jlblEfectivoRecivido = new javax.swing.JLabel();
        jlblCambio = new javax.swing.JLabel();
        jtxtEfectivo = new javax.swing.JTextField();
        JlblMuestraTotal = new javax.swing.JLabel();
        JlblMuestraCambio = new javax.swing.JLabel();
        btnEliminarProducto = new javax.swing.JButton();
        btnQuitarCantidad = new javax.swing.JButton();
        btnSumarCantidad = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jLblHora = new javax.swing.JLabel();
        jLblFecha = new javax.swing.JLabel();

        jButton2.setText("jButton1");

        jButton5.setText("jButton1");

        jButton7.setText("jButton1");

        jButton15.setText("jButton1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Registrar Ventas");
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(255, 51, 51));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pageBtn3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        pageBtn3.setText("Snacks");
        pageBtn3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pageBtn3ActionPerformed(evt);
            }
        });
        jPanel1.add(pageBtn3, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 0, 110, 40));

        pageBtn1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        pageBtn1.setText("Comida");
        pageBtn1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pageBtn1ActionPerformed(evt);
            }
        });
        jPanel1.add(pageBtn1, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 0, 110, 40));

        pageBtn2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        pageBtn2.setText("Bebidas");
        pageBtn2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pageBtn2ActionPerformed(evt);
            }
        });
        jPanel1.add(pageBtn2, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 0, 110, 40));

        content.setPreferredSize(new java.awt.Dimension(1220, 750));
        jPanel1.add(content, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 50, 1180, 770));

        btnSalir.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnSalir.setText("Salir");
        btnSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalirActionPerformed(evt);
            }
        });
        jPanel1.add(btnSalir, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 0, 100, 40));

        Pagemesas.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Pagemesas.setText("Mesas");
        Pagemesas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PagemesasActionPerformed(evt);
            }
        });
        jPanel1.add(Pagemesas, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 0, 110, 40));

        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton1.setText("Tickets");
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 0, 100, 40));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 30, 1210, 900));

        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jTable1.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Nombre", "Cantidad", "Precio"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.String.class, java.lang.Object.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable1.getTableHeader().setResizingAllowed(false);
        jTable1.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(jTable1);
        if (jTable1.getColumnModel().getColumnCount() > 0) {
            jTable1.getColumnModel().getColumn(0).setHeaderValue("ID");
            jTable1.getColumnModel().getColumn(1).setHeaderValue("Nombre");
            jTable1.getColumnModel().getColumn(2).setHeaderValue("Cantidad");
            jTable1.getColumnModel().getColumn(3).setHeaderValue("Precio");
        }

        jPanel2.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 390, 300));

        jBtnCobrar.setBackground(new java.awt.Color(0, 255, 153));
        jBtnCobrar.setFont(new java.awt.Font("STXihei", 1, 24)); // NOI18N
        jBtnCobrar.setText("Cobrar");
        jBtnCobrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnCobrarActionPerformed(evt);
            }
        });
        jPanel2.add(jBtnCobrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 780, 380, 120));

        jlblTotal.setFont(new java.awt.Font("Microsoft Tai Le", 1, 24)); // NOI18N
        jlblTotal.setText("Total a pagar:");
        jPanel2.add(jlblTotal, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 430, -1, 27));

        jlblEfectivoRecivido.setFont(new java.awt.Font("Microsoft Tai Le", 1, 24)); // NOI18N
        jlblEfectivoRecivido.setText("Efectivo Recibido:");
        jPanel2.add(jlblEfectivoRecivido, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 480, -1, -1));

        jlblCambio.setFont(new java.awt.Font("Microsoft Tai Le", 1, 24)); // NOI18N
        jlblCambio.setText("Cambio:");
        jPanel2.add(jlblCambio, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 530, -1, 22));

        jtxtEfectivo.setFont(new java.awt.Font("Microsoft Tai Le", 1, 24)); // NOI18N
        jPanel2.add(jtxtEfectivo, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 480, 116, 32));

        JlblMuestraTotal.setFont(new java.awt.Font("Microsoft Tai Le", 1, 24)); // NOI18N
        jPanel2.add(JlblMuestraTotal, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 430, 116, 30));

        JlblMuestraCambio.setFont(new java.awt.Font("Microsoft Tai Le", 1, 24)); // NOI18N
        jPanel2.add(JlblMuestraCambio, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 530, 116, 22));

        btnEliminarProducto.setBackground(new java.awt.Color(255, 0, 0));
        btnEliminarProducto.setFont(new java.awt.Font("Microsoft Tai Le", 1, 14)); // NOI18N
        btnEliminarProducto.setText("Eliminar Producto");
        btnEliminarProducto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarProductoActionPerformed(evt);
            }
        });
        jPanel2.add(btnEliminarProducto, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 330, 170, 50));

        btnQuitarCantidad.setBackground(new java.awt.Color(0, 102, 255));
        btnQuitarCantidad.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        btnQuitarCantidad.setText("-");
        btnQuitarCantidad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnQuitarCantidadActionPerformed(evt);
            }
        });
        jPanel2.add(btnQuitarCantidad, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 330, 60, 50));

        btnSumarCantidad.setBackground(new java.awt.Color(0, 102, 255));
        btnSumarCantidad.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        btnSumarCantidad.setText("+");
        btnSumarCantidad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSumarCantidadActionPerformed(evt);
            }
        });
        jPanel2.add(btnSumarCantidad, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 330, 60, 50));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 30, 380, 900));

        jPanel3.setBackground(new java.awt.Color(255, 51, 51));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLblHora.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        jLblHora.setForeground(new java.awt.Color(255, 255, 255));
        jPanel3.add(jLblHora, new org.netbeans.lib.awtextra.AbsoluteConstraints(890, 0, 160, 30));

        jLblFecha.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        jLblFecha.setForeground(new java.awt.Color(255, 255, 255));
        jPanel3.add(jLblFecha, new org.netbeans.lib.awtextra.AbsoluteConstraints(1270, 0, 190, 30));

        getContentPane().add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1590, 30));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jBtnCobrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnCobrarActionPerformed
   try {

            double total = Double.parseDouble(
                JlblMuestraTotal.getText().trim().replace(",", ".")
            );

            if (total == 0.0) {
                JOptionPane.showMessageDialog(this,
                    "No hay productos en la venta.",
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String efectivoTxt = jtxtEfectivo.getText().trim().replace(",", ".");
            if (efectivoTxt.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Ingrese el efectivo recibido.",
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            double efectivo = Double.parseDouble(efectivoTxt);

            if (efectivo < total) {
                JOptionPane.showMessageDialog(this,
                    "El efectivo es insuficiente.",
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            double cambio = efectivo - total;

            Connection con = null;
            PreparedStatement psCrearVenta = null;
            PreparedStatement psActualizarVenta = null;
            PreparedStatement psDetalle = null;
            PreparedStatement psActualizarStock = null;
            PreparedStatement psLiberarMesa = null;

            try {
                con = capa.datos.ConexionSQL.getConexionSqlServer();
                con.setAutoCommit(false);

                // Crear venta si no existe
                if (idVentaActual == 0) {
                    String sqlCrearVenta = """
                        INSERT INTO Ventas (FechaHora, MesaId, Estado, Total, EfectivoRecibido, Cambio)
                        VALUES (GETDATE(), ?, 'PAGADA', 0, 0, 0)
                    """;
                    psCrearVenta = con.prepareStatement(sqlCrearVenta, Statement.RETURN_GENERATED_KEYS);
                    if (mesaActual == 0) psCrearVenta.setNull(1, java.sql.Types.INTEGER);
                    else psCrearVenta.setInt(1, mesaActual);
                    psCrearVenta.executeUpdate();
                    ResultSet rs = psCrearVenta.getGeneratedKeys();
                    if (rs.next()) idVentaActual = rs.getInt(1);
                }

                // Actualizar venta
                psActualizarVenta = con.prepareStatement(
                    "UPDATE Ventas SET Total=?, EfectivoRecibido=?, Cambio=?, Estado='PAGADA' WHERE VentaID=?"
                );
                psActualizarVenta.setDouble(1, total);
                psActualizarVenta.setDouble(2, efectivo);
                psActualizarVenta.setDouble(3, cambio);
                psActualizarVenta.setInt(4, idVentaActual);
                psActualizarVenta.executeUpdate();

                // Actualizar stock
                String sqlStock = "UPDATE Productos SET Cantidad = Cantidad - ? WHERE Id = ?";
                psActualizarStock = con.prepareStatement(sqlStock);

                DefaultTableModel modelo = (DefaultTableModel) jTable1.getModel();

                for (int i = 0; i < modelo.getRowCount(); i++) {
                    int productoId = Integer.parseInt(modelo.getValueAt(i, 0).toString());
                    int cantidad = Integer.parseInt(modelo.getValueAt(i, 2).toString());
                    psActualizarStock.setInt(1, cantidad);
                    psActualizarStock.setInt(2, productoId);
                    psActualizarStock.executeUpdate();
                }

                // Guardar mesa antes de resetear
                int mesaParaLiberar = mesaActual;

                // Liberar mesa
                if (mesaActual != 0) {
                    psLiberarMesa = con.prepareStatement(
                        "UPDATE Mesas SET Estado='LIBRE' WHERE Id=?"
                    );
                    psLiberarMesa.setInt(1, mesaActual);
                    psLiberarMesa.executeUpdate();
                }

                con.commit();

                // Mostrar cambio
                JlblMuestraCambio.setText(String.format("%.2f", cambio));

                JOptionPane.showMessageDialog(this,
                    "Venta realizada con éxito.\nCambio: $" + String.format("%.2f", cambio),
                    "Éxito", JOptionPane.INFORMATION_MESSAGE);

                // Reset de la UI
                modelo.setRowCount(0);
                jtxtEfectivo.setText("");
                JlblMuestraTotal.setText("0.00");
                JlblMuestraCambio.setText("0.00");
                idVentaActual = 0;
                mesaActual = 0;

                // Si pagemesas está visible, actualizar su label y tabla
                java.awt.Component comp = ((BorderLayout) content.getLayout())
                    .getLayoutComponent(BorderLayout.CENTER);
                if (comp instanceof pagemesas pm) {
                    pm.actualizarEstadoMesa(mesaParaLiberar, false);
                    pm.mostrarResumenMesa(mesaParaLiberar);
                }

            } catch (Exception ex) {
                if (con != null) con.rollback();
                JOptionPane.showMessageDialog(this,
                    "Error al registrar venta: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            } finally {
                if (psCrearVenta != null) psCrearVenta.close();
                if (psActualizarVenta != null) psActualizarVenta.close();
                if (psDetalle != null) psDetalle.close();
                if (psActualizarStock != null) psActualizarStock.close();
                if (psLiberarMesa != null) psLiberarMesa.close();
                if (con != null) con.close();
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
                                             

  
   
    }//GEN-LAST:event_jBtnCobrarActionPerformed

    private void btnEliminarProductoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarProductoActionPerformed
      int filaSeleccionada = jTable1.getSelectedRow();

        if (filaSeleccionada >= 0) {
            DefaultTableModel modelo = (DefaultTableModel) jTable1.getModel();

            // Eliminar de BD si hay venta activa
            if (idVentaActual != 0) {
                try (Connection con = capa.datos.ConexionSQL.getConexionSqlServer()) {
                    String productoId = modelo.getValueAt(filaSeleccionada, 0).toString();
                    PreparedStatement ps = con.prepareStatement(
                        "DELETE FROM DetalleVentas WHERE VentaID=? AND ProductoID=?"
                    );
                    ps.setInt(1, idVentaActual);
                    ps.setInt(2, Integer.parseInt(productoId));
                    ps.executeUpdate();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            modelo.removeRow(filaSeleccionada);
            calcularTotal();
        } else {
            JOptionPane.showMessageDialog(this, "Selecciona un producto para eliminar.");
        }
   
    }//GEN-LAST:event_btnEliminarProductoActionPerformed

    private void btnSumarCantidadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSumarCantidadActionPerformed
        int filaSeleccionada = jTable1.getSelectedRow();

        if (filaSeleccionada >= 0) {
            DefaultTableModel modelo = (DefaultTableModel) jTable1.getModel();

            int cantidadActual = Integer.parseInt(modelo.getValueAt(filaSeleccionada, 2).toString());
            double subtotalActual = Double.parseDouble(modelo.getValueAt(filaSeleccionada, 3).toString());
            double precioUnitario = subtotalActual / cantidadActual;

            cantidadActual++;
            double nuevoSubtotal = cantidadActual * precioUnitario;

            modelo.setValueAt(cantidadActual, filaSeleccionada, 2);
            modelo.setValueAt(nuevoSubtotal, filaSeleccionada, 3);

            calcularTotal();

            if (idVentaActual != 0) {
                String productoId = modelo.getValueAt(filaSeleccionada, 0).toString();
                actualizarCantidadEnBD(productoId, cantidadActual, nuevoSubtotal);
            }
            
        } else {
            JOptionPane.showMessageDialog(this, "Selecciona un producto para sumar cantidad.");
        }
    }//GEN-LAST:event_btnSumarCantidadActionPerformed

    private void btnQuitarCantidadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuitarCantidadActionPerformed
         int filaSeleccionada = jTable1.getSelectedRow();

        if (filaSeleccionada >= 0) {
            DefaultTableModel modelo = (DefaultTableModel) jTable1.getModel();

            int cantidadActual = Integer.parseInt(modelo.getValueAt(filaSeleccionada, 2).toString());
            double subtotalActual = Double.parseDouble(modelo.getValueAt(filaSeleccionada, 3).toString());
            double precioUnitario = subtotalActual / cantidadActual;

            if (cantidadActual > 1) {
                cantidadActual--;
                double nuevoSubtotal = cantidadActual * precioUnitario;

                modelo.setValueAt(cantidadActual, filaSeleccionada, 2);
                modelo.setValueAt(nuevoSubtotal, filaSeleccionada, 3);

                calcularTotal();

                if (idVentaActual != 0) {
                    String productoId = modelo.getValueAt(filaSeleccionada, 0).toString();
                    actualizarCantidadEnBD(productoId, cantidadActual, nuevoSubtotal);
                }
            } else {
                JOptionPane.showMessageDialog(this, "La cantidad no puede ser menor a 1.");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Selecciona un producto para quitar cantidad.");
        }
    }//GEN-LAST:event_btnQuitarCantidadActionPerformed

    private void pageBtn1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pageBtn1ActionPerformed
       page1Comida p1 = new page1Comida(this);
        p1.setSize(1220, 750);
        p1.setLocation(0,0);
        content.removeAll();
        content.add(p1, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_pageBtn1ActionPerformed

    private void pageBtn2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pageBtn2ActionPerformed
        page2Bebidas p2 = new page2Bebidas(this);
        p2.setSize(1220, 950);
        p2.setLocation(0,0);
        
        content.removeAll();
        content.add(p2, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_pageBtn2ActionPerformed

    private void pageBtn3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pageBtn3ActionPerformed
        page3Snacks p3 = new page3Snacks(this);
        p3.setSize(1220, 750);
        p3.setLocation(0,0);
        
        content.removeAll();
        content.add(p3, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_pageBtn3ActionPerformed

    private void btnSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalirActionPerformed
    if ("Administrador".equals(FrmLogin.rolUsuarioActual)) {
        FrmMenuAdmin frmMenu = new FrmMenuAdmin();
        frmMenu.setVisible(true);
        this.dispose();  // Cierra la ventana actual
    } else {
        this.dispose();  // Solo cierra la ventana actual si no es admin
    }   
    }//GEN-LAST:event_btnSalirActionPerformed

    private void PagemesasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PagemesasActionPerformed
        pagemesas p4 = new pagemesas(this);
       
        
        content.removeAll();
        content.add(p4, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }//GEN-LAST:event_PagemesasActionPerformed

    /**
     * @param args the command line arguments
     */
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
            java.util.logging.Logger.getLogger(FrmRegistrarVentas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FrmRegistrarVentas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FrmRegistrarVentas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrmRegistrarVentas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmRegistrarVentas().setVisible(true);
            }
        });
    }

   

// ===== Renderer para texto multilínea en columna Nombre =====
class MultiLineCellRenderer extends javax.swing.JTextArea 
        implements javax.swing.table.TableCellRenderer {

    public MultiLineCellRenderer() {
        setLineWrap(true);
        setWrapStyleWord(true);
        setOpaque(true);
    }

    @Override
    public java.awt.Component getTableCellRendererComponent(
            javax.swing.JTable table, Object value,
            boolean isSelected, boolean hasFocus,
            int row, int column) {

        setText(value == null ? "" : value.toString());

        if (isSelected) {
            setBackground(table.getSelectionBackground());
            setForeground(table.getSelectionForeground());
        } else {
            setBackground(table.getBackground());
            setForeground(table.getForeground());
        }

        setSize(table.getColumnModel().getColumn(column).getWidth(), Short.MAX_VALUE);
        int height = getPreferredSize().height;

        if (table.getRowHeight(row) != height) {
            table.setRowHeight(row, height);
        }

        return this;
    }
}

public void eliminarProductoDesdeMesa() {
    int filaSeleccionada = jTable1.getSelectedRow();
    if (filaSeleccionada >= 0) {
        DefaultTableModel modelo = (DefaultTableModel) jTable1.getModel();
        if (idVentaActual != 0) {
            try (Connection con = capa.datos.ConexionSQL.getConexionSqlServer()) {
                String productoId = modelo.getValueAt(filaSeleccionada, 0).toString();
                PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM DetalleVentas WHERE VentaID=? AND ProductoID=?"
                );
                ps.setInt(1, idVentaActual);
                ps.setInt(2, Integer.parseInt(productoId));
                ps.executeUpdate();
            } catch (Exception e) { e.printStackTrace(); }
        }
        modelo.removeRow(filaSeleccionada);
        calcularTotal();
    } else {
        JOptionPane.showMessageDialog(this, "Selecciona un producto para eliminar.");
    }
}

public void sumarCantidadDesdeMesa() {
    int filaSeleccionada = jTable1.getSelectedRow();
    if (filaSeleccionada >= 0) {
        DefaultTableModel modelo = (DefaultTableModel) jTable1.getModel();
        int cantidadActual = Integer.parseInt(modelo.getValueAt(filaSeleccionada, 2).toString());
        double subtotalActual = Double.parseDouble(modelo.getValueAt(filaSeleccionada, 3).toString());
        double precioUnitario = subtotalActual / cantidadActual;
        cantidadActual++;
        double nuevoSubtotal = cantidadActual * precioUnitario;
        modelo.setValueAt(cantidadActual, filaSeleccionada, 2);
        modelo.setValueAt(nuevoSubtotal, filaSeleccionada, 3);
        calcularTotal();
        if (idVentaActual != 0) {
            String productoId = modelo.getValueAt(filaSeleccionada, 0).toString();
            actualizarCantidadEnBD(productoId, cantidadActual, nuevoSubtotal);
        }
    } else {
        JOptionPane.showMessageDialog(this, "Selecciona un producto para sumar cantidad.");
    }
}

public void quitarCantidadDesdeMesa() {
    int filaSeleccionada = jTable1.getSelectedRow();
    if (filaSeleccionada >= 0) {
        DefaultTableModel modelo = (DefaultTableModel) jTable1.getModel();
        int cantidadActual = Integer.parseInt(modelo.getValueAt(filaSeleccionada, 2).toString());
        double subtotalActual = Double.parseDouble(modelo.getValueAt(filaSeleccionada, 3).toString());
        double precioUnitario = subtotalActual / cantidadActual;
        if (cantidadActual > 1) {
            cantidadActual--;
            double nuevoSubtotal = cantidadActual * precioUnitario;
            modelo.setValueAt(cantidadActual, filaSeleccionada, 2);
            modelo.setValueAt(nuevoSubtotal, filaSeleccionada, 3);
            calcularTotal();
            if (idVentaActual != 0) {
                String productoId = modelo.getValueAt(filaSeleccionada, 0).toString();
                actualizarCantidadEnBD(productoId, cantidadActual, nuevoSubtotal);
            }
        } else {
            JOptionPane.showMessageDialog(this, "La cantidad no puede ser menor a 1.");
        }
    } else {
        JOptionPane.showMessageDialog(this, "Selecciona un producto para quitar cantidad.");
    }
}
    // Variables declaration - do not modify//GEN-BEGIN:variables
    protected javax.swing.JLabel JlblMuestraCambio;
    protected javax.swing.JLabel JlblMuestraTotal;
    private javax.swing.JButton Pagemesas;
    protected javax.swing.JButton btnEliminarProducto;
    protected javax.swing.JButton btnQuitarCantidad;
    private javax.swing.JButton btnSalir;
    protected javax.swing.JButton btnSumarCantidad;
    private javax.swing.JPanel content;
    protected javax.swing.JButton jBtnCobrar;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton15;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton7;
    private javax.swing.JLabel jLblFecha;
    private javax.swing.JLabel jLblHora;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    protected javax.swing.JTable jTable1;
    private javax.swing.JLabel jlblCambio;
    private javax.swing.JLabel jlblEfectivoRecivido;
    private javax.swing.JLabel jlblTotal;
    protected javax.swing.JTextField jtxtEfectivo;
    private javax.swing.JButton pageBtn1;
    private javax.swing.JButton pageBtn2;
    private javax.swing.JButton pageBtn3;
    // End of variables declaration//GEN-END:variables

    void agregarProductoAVenta(String nombre, double precio) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}

