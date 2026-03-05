

package Login;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import javax.swing.JFrame;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.Timer;




public class FrmMenuAdmin extends javax.swing.JFrame {
    private final Color fondoBoton = new Color(0, 0, 0, 120);

    int mausX, mausY;
    private boolean isMaximized = false;
    
    public FrmMenuAdmin() {
        initComponents();
         this.setExtendedState(FrmMenuAdmin.MAXIMIZED_BOTH);
    this.setLocationRelativeTo(null);
    this.AjustarIconos();
 

lblGenerarReporte.setOpaque(true);
lblGenerarReporte.setBackground(fondoBoton);
lblGenerarReporte.setForeground(Color.GREEN);

LblGenerarVenta.setOpaque(true);
LblGenerarVenta.setBackground(fondoBoton);
LblGenerarVenta.setForeground(Color.ORANGE);

LblGestionarInve.setOpaque(true);
LblGestionarInve.setBackground(fondoBoton);
LblGestionarInve.setForeground(Color.CYAN);

LblGestionarEmppleados.setOpaque(true);
LblGestionarEmppleados.setBackground(fondoBoton);
LblGestionarEmppleados.setForeground(Color.PINK);


    // Cargar imagen inicial de fondo
    SwingUtilities.invokeLater(() -> {
        fondo.setSize(getContentPane().getSize());
        Controlador.cargarImagenEnLabel01(fondo, "/Iconos/DOGOS.jpeg");

        // Asegura que los botones se centren correctamente al inicio
        ajustarComponentes();
    });

    this.addComponentListener(new ComponentAdapter() {
        @Override
        public void componentResized(ComponentEvent e) {
            ajustarComponentes();
        }
    });
}

// Método que ajusta todo según el tamaño actual
private void ajustarComponentes() {
    Dimension size = getContentPane().getSize();
    int ancho = size.width;

    // Ajustar tamaño de componentes
    fondo.setSize(size);
    jPanel2.setSize(size);
    panelMenu.setSize(200, size.height);
    LBLSALIR.setLocation(30, size.height - 80);
    BarraMenuArriba.setSize(ancho, 30);

    lblMaximize.setLocation(ancho - 85, 0);
    Lblequis.setLocation(ancho - 40, 0);

    // Escalar imagen
    Controlador.cargarImagenEnLabel01(fondo, "/Iconos/DOGOS.jpeg");

    // Detectar si la ventana está maximizada
    boolean esMaximizada = (getExtendedState() & JFrame.MAXIMIZED_BOTH) == JFrame.MAXIMIZED_BOTH;

    if (esMaximizada) {
        centrarbotonesInicio();
    } else {
        centrarbotonesInicioNormal();
    }
}
      
   private void AjustarIconos() {
    Controlador.cargarImagenEnLabel02(lblMenu,      "/Iconos/BarraMenu.svg");
    Controlador.cargarImagenEnLabel02(lblmenuatras, "/Iconos/BarraMenuAtras.svg");
    Controlador.cargarImagenEnLabel02(lblMaximize,  "/Iconos/maximize_icon.svg");
    Controlador.cargarImagenEnLabel02(Lblequis,     "/Iconos/closen.svg");
    Controlador.cargarImagenEnLabel02(LBLSALIR,     "/Iconos/CerrarSesion.svg");

    Controlador.cargarIconoConTextoDebajo(lblGenerarReporte,     "/Iconos/GReporte.svg",      70, 70);
    Controlador.cargarIconoConTextoDebajo(LblGenerarVenta,       "/Iconos/carrito.svg",       70, 70);
    Controlador.cargarIconoConTextoDebajo(LblGestionarInve,      "/Iconos/Geinventario.svg",  70, 70);
    Controlador.cargarIconoConTextoDebajo(LblGestionarEmppleados,"/Iconos/empleados.svg",    70, 70);




    
    
    }
    public void Maximizar (){
    
    
     if (isMaximized) {
            setExtendedState(FrmMenuAdmin.NORMAL);
            isMaximized = false;
        } else {
            setExtendedState(FrmMenuAdmin.MAXIMIZED_BOTH);
            isMaximized = true;

        
        }

    }
    
    public void TamañoLetrac(){

        lblGenerarReporte.setFont(new Font("Arial", Font.PLAIN, 15));
        LblGenerarVenta.setFont(new Font("Arial", Font.PLAIN, 15));
        LblGestionarEmppleados.setFont(new Font("Arial", Font.PLAIN, 15));
        LblGestionarInve.setFont(new Font("Arial", Font.PLAIN, 15));

    }   
    public void TamañoLetraG(){

        lblGenerarReporte.setFont(new Font("Arial", Font.PLAIN, 20));
        LblGenerarVenta.setFont(new Font("Arial", Font.PLAIN, 20));
        LblGestionarEmppleados.setFont(new Font("Arial", Font.PLAIN, 20));
        LblGestionarInve.setFont(new Font("Arial", Font.PLAIN, 20));

    }   
    
    private void centrarbotonesInicio() {
    Posicionador.centrarBotonesInicio(
        getContentPane(),
        lblGenerarReporte,
        LblGenerarVenta,
        LblGestionarInve,
        LblGestionarEmppleados,
        LBLSALIR
    );
    TamañoLetraG();
}

    private void centrarbotonesInicioNormal(){
        TamañoLetrac();
        Dimension size = getContentPane().getSize();
        int btnW = 150;
        int btnH = 100;
        int espacio = 10;

        int baseX = size.width/2;
        int baseY = size.height/2;

        lblGenerarReporte.setBounds(baseX - btnW, baseY - btnH, btnW, btnH);  // Arriba izquierda
        LblGenerarVenta.setBounds(baseX + espacio, baseY - btnH, btnW, btnH);  // Arriba derecha

        LblGestionarInve.setBounds(baseX-btnW, baseY + espacio, btnW, btnH);  // Abajo izquierda
        LblGestionarEmppleados.setBounds(baseX + espacio, baseY +espacio, btnW, btnH);  // Abajo derecha
        
        LBLSALIR.setBounds(35, 420, 150, 30);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        BarraMenuArriba = new javax.swing.JPanel();
        lblMaximize = new javax.swing.JLabel();
        Lblequis = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        lblGenerarReporte = new javax.swing.JLabel();
        LblGenerarVenta = new javax.swing.JLabel();
        LblGestionarInve = new javax.swing.JLabel();
        LblGestionarEmppleados = new javax.swing.JLabel();
        panelMenu = new javax.swing.JPanel();
        lblMenu = new javax.swing.JLabel();
        LBLSALIR = new javax.swing.JLabel();
        lblmenuatras = new javax.swing.JLabel();
        fondo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("ReFrescaPop");
        setMinimumSize(new java.awt.Dimension(910, 570));
        setUndecorated(true);
        addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentResized(java.awt.event.ComponentEvent evt) {
                formComponentResized(evt);
            }
        });
        getContentPane().setLayout(null);

        BarraMenuArriba.setBackground(new java.awt.Color(0, 28, 40));
        BarraMenuArriba.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseDragged(java.awt.event.MouseEvent evt) {
                BarraMenuArribaMouseDragged(evt);
            }
        });
        BarraMenuArriba.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                BarraMenuArribaMousePressed(evt);
            }
        });
        BarraMenuArriba.setLayout(null);

        lblMaximize.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblMaximizeMouseClicked(evt);
            }
        });
        BarraMenuArriba.add(lblMaximize);
        lblMaximize.setBounds(800, 0, 40, 30);

        Lblequis.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                LblequisMouseClicked(evt);
            }
        });
        BarraMenuArriba.add(Lblequis);
        Lblequis.setBounds(850, 0, 40, 30);

        getContentPane().add(BarraMenuArriba);
        BarraMenuArriba.setBounds(0, 0, 910, 30);

        jPanel2.setLayout(null);

        lblGenerarReporte.setBackground(new java.awt.Color(0, 0, 0));
        lblGenerarReporte.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        lblGenerarReporte.setText("Generar Reporte");
        lblGenerarReporte.setBorder(javax.swing.BorderFactory.createEtchedBorder(javax.swing.border.EtchedBorder.RAISED, null, java.awt.Color.lightGray));
        lblGenerarReporte.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblGenerarReporteMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                lblGenerarReporteMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lblGenerarReporteMouseExited(evt);
            }
        });
        jPanel2.add(lblGenerarReporte);
        lblGenerarReporte.setBounds(260, 230, 90, 80);

        LblGenerarVenta.setBackground(new java.awt.Color(15, 33, 46));
        LblGenerarVenta.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        LblGenerarVenta.setText("Generar Ventas");
        LblGenerarVenta.setBorder(javax.swing.BorderFactory.createEtchedBorder(javax.swing.border.EtchedBorder.RAISED, null, java.awt.Color.lightGray));
        LblGenerarVenta.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                LblGenerarVentaMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                LblGenerarVentaMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                LblGenerarVentaMouseExited(evt);
            }
        });
        jPanel2.add(LblGenerarVenta);
        LblGenerarVenta.setBounds(460, 230, 90, 80);

        LblGestionarInve.setBackground(new java.awt.Color(15, 33, 46));
        LblGestionarInve.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        LblGestionarInve.setText("Gestionar Inventario");
        LblGestionarInve.setBorder(javax.swing.BorderFactory.createEtchedBorder(javax.swing.border.EtchedBorder.RAISED, null, java.awt.Color.lightGray));
        LblGestionarInve.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                LblGestionarInveMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                LblGestionarInveMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                LblGestionarInveMouseExited(evt);
            }
        });
        jPanel2.add(LblGestionarInve);
        LblGestionarInve.setBounds(260, 340, 90, 80);

        LblGestionarEmppleados.setBackground(new java.awt.Color(15, 33, 46));
        LblGestionarEmppleados.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        LblGestionarEmppleados.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Iconos/empleados.png"))); // NOI18N
        LblGestionarEmppleados.setText("Gestionar Empleados");
        LblGestionarEmppleados.setBorder(javax.swing.BorderFactory.createEtchedBorder(javax.swing.border.EtchedBorder.RAISED, null, java.awt.Color.lightGray));
        LblGestionarEmppleados.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                LblGestionarEmppleadosMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                LblGestionarEmppleadosMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                LblGestionarEmppleadosMouseExited(evt);
            }
        });
        jPanel2.add(LblGestionarEmppleados);
        LblGestionarEmppleados.setBounds(460, 340, 90, 80);

        panelMenu.setBackground(new java.awt.Color(0, 51, 102));
        panelMenu.addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentResized(java.awt.event.ComponentEvent evt) {
                panelMenuComponentResized(evt);
            }
        });
        panelMenu.setLayout(null);

        lblMenu.setForeground(new java.awt.Color(255, 255, 255));
        lblMenu.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblMenuMouseClicked(evt);
            }
        });
        panelMenu.add(lblMenu);
        lblMenu.setBounds(150, 0, 50, 40);

        LBLSALIR.setFont(new java.awt.Font("Calibri", 0, 18)); // NOI18N
        LBLSALIR.setForeground(new java.awt.Color(255, 255, 255));
        LBLSALIR.setText("Cerrar Sesion");
        LBLSALIR.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                LBLSALIRMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                LBLSALIRMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                LBLSALIRMouseExited(evt);
            }
        });
        panelMenu.add(LBLSALIR);
        LBLSALIR.setBounds(30, 420, 40, 30);

        jPanel2.add(panelMenu);
        panelMenu.setBounds(0, 30, 200, 470);

        lblmenuatras.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblmenuatrasMouseClicked(evt);
            }
        });
        jPanel2.add(lblmenuatras);
        lblmenuatras.setBounds(0, 28, 50, 40);

        fondo.setBackground(new java.awt.Color(0, 28, 40));
        fondo.setForeground(new java.awt.Color(255, 255, 255));
        fondo.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        fondo.setMinimumSize(new java.awt.Dimension(916, 580));
        fondo.setPreferredSize(new java.awt.Dimension(916, 580));
        jPanel2.add(fondo);
        fondo.setBounds(0, 30, 900, 470);

        getContentPane().add(jPanel2);
        jPanel2.setBounds(0, 0, 910, 500);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void lblGenerarReporteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblGenerarReporteMouseClicked
    FrmGenerarReportesDeVentas frm = new FrmGenerarReportesDeVentas();
    frm.setVisible(true);
    this.dispose(); 
    }//GEN-LAST:event_lblGenerarReporteMouseClicked

    private void LblGenerarVentaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LblGenerarVentaMouseClicked
    FrmRegistrarVentas frm = new FrmRegistrarVentas();
    frm.setVisible(true);
    this.dispose(); 
    }//GEN-LAST:event_LblGenerarVentaMouseClicked

    private void LblGestionarInveMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LblGestionarInveMouseClicked
    Gestionar_Inventario frm = new Gestionar_Inventario ();
    frm.setVisible(true);
    this.dispose(); 
    }//GEN-LAST:event_LblGestionarInveMouseClicked

    private void LblGestionarEmppleadosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LblGestionarEmppleadosMouseClicked
    FrmGestionarEmpleados frm = new FrmGestionarEmpleados();
    frm.setVisible(true);
    this.dispose(); 
    }//GEN-LAST:event_LblGestionarEmppleadosMouseClicked
    int x = 210;
    private void lblMenuMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblMenuMouseClicked
      int size = getContentPane().getHeight();
    if (x == 210) {
        Timer timer = new Timer(0, null);
        timer.addActionListener(e -> {
            int currentWidth = panelMenu.getWidth();
            if (currentWidth > 0) {
                panelMenu.setSize(currentWidth - 10, size); // velocidad de cierre
            } else {
                timer.stop();
                panelMenu.setVisible(false); // opcional: ocultar completamente
            }
        });
        timer.start();
        x = 0;
    }

    }//GEN-LAST:event_lblMenuMouseClicked

    private void LBLSALIRMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LBLSALIRMouseClicked
        FrmLogin Login = new FrmLogin();
        Login.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_LBLSALIRMouseClicked

    private void lblmenuatrasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblmenuatrasMouseClicked
       int size = getContentPane().getHeight();
    if (x == 0) {
        panelMenu.setVisible(true);
        panelMenu.setSize(0, size);
        x = 210;

        Timer timer = new Timer(0, null);
        timer.addActionListener(e -> {
            int currentWidth = panelMenu.getWidth();
            if (currentWidth < x) {
                panelMenu.setSize(currentWidth + 10, size); // velocidad de apertura
            } else {
                timer.stop();
            }
        });
        timer.start();
    }
    }//GEN-LAST:event_lblmenuatrasMouseClicked

    private void lblGenerarReporteMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblGenerarReporteMouseEntered
       // lblGenerarReporte.setBackground(new Color(69,179,157));
    }//GEN-LAST:event_lblGenerarReporteMouseEntered

    private void lblGenerarReporteMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblGenerarReporteMouseExited
        //lblGenerarReporte.setBackground(fondoBoton);
    }//GEN-LAST:event_lblGenerarReporteMouseExited

    private void LblGenerarVentaMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LblGenerarVentaMouseEntered
        
        //LblGenerarVenta.setBackground(new Color(69,179,157));
    }//GEN-LAST:event_LblGenerarVentaMouseEntered

    private void LblGenerarVentaMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LblGenerarVentaMouseExited
       //LblGenerarVenta.setBackground(fondoBoton);
    }//GEN-LAST:event_LblGenerarVentaMouseExited

    private void LblGestionarInveMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LblGestionarInveMouseEntered
        //LblGestionarInve.setBackground(new Color(69,179,157));
    }//GEN-LAST:event_LblGestionarInveMouseEntered

    private void LblGestionarInveMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LblGestionarInveMouseExited
       // LblGestionarInve.setBackground(fondoBoton);
    }//GEN-LAST:event_LblGestionarInveMouseExited

    private void LblGestionarEmppleadosMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LblGestionarEmppleadosMouseEntered
       // LblGestionarEmppleados.setBackground(new Color(69,179,157));
    }//GEN-LAST:event_LblGestionarEmppleadosMouseEntered

    private void LblGestionarEmppleadosMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LblGestionarEmppleadosMouseExited
       // LblGestionarEmppleados.setBackground(fondoBoton);
    }//GEN-LAST:event_LblGestionarEmppleadosMouseExited

    private void LBLSALIRMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LBLSALIRMouseEntered
        LBLSALIR.setBackground(new Color(69,179,157));
    }//GEN-LAST:event_LBLSALIRMouseEntered

    private void LBLSALIRMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LBLSALIRMouseExited
        LBLSALIR.setBackground(Color.LIGHT_GRAY);
    }//GEN-LAST:event_LBLSALIRMouseExited

    private void panelMenuComponentResized(java.awt.event.ComponentEvent evt) {//GEN-FIRST:event_panelMenuComponentResized

    }//GEN-LAST:event_panelMenuComponentResized

    private void formComponentResized(java.awt.event.ComponentEvent evt) {//GEN-FIRST:event_formComponentResized

        
//        if(isMaximized){
//                        
//            centrarbotonesInicio();
//            isMaximized=false;
//        }else{
//           
//            centrarbotonesInicioNormal();
//            isMaximized=true;
//        }
        
    }//GEN-LAST:event_formComponentResized

    private void BarraMenuArribaMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BarraMenuArribaMousePressed
        mausX=evt.getX();
        mausY=evt.getY();
    }//GEN-LAST:event_BarraMenuArribaMousePressed

    private void BarraMenuArribaMouseDragged(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BarraMenuArribaMouseDragged
        int x = evt.getXOnScreen();
        int y = evt.getYOnScreen();
        this.setLocation(x-mausX, y- mausY);
    }//GEN-LAST:event_BarraMenuArribaMouseDragged

    private void lblMaximizeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblMaximizeMouseClicked

        Maximizar();
    }//GEN-LAST:event_lblMaximizeMouseClicked

    private void LblequisMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LblequisMouseClicked
        System.exit(0);
    }//GEN-LAST:event_LblequisMouseClicked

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
            java.util.logging.Logger.getLogger(FrmMenuAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FrmMenuAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FrmMenuAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrmMenuAdmin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            new FrmMenuAdmin().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel BarraMenuArriba;
    private javax.swing.JLabel LBLSALIR;
    private javax.swing.JLabel LblGenerarVenta;
    private javax.swing.JLabel LblGestionarEmppleados;
    private javax.swing.JLabel LblGestionarInve;
    private javax.swing.JLabel Lblequis;
    public javax.swing.JLabel fondo;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JLabel lblGenerarReporte;
    private javax.swing.JLabel lblMaximize;
    private javax.swing.JLabel lblMenu;
    private javax.swing.JLabel lblmenuatras;
    private javax.swing.JPanel panelMenu;
    // End of variables declaration//GEN-END:variables
}
