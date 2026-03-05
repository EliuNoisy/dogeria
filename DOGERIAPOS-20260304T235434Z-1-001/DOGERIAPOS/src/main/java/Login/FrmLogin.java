/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Login;


import capa.logica.Conectar;

import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;



public final class FrmLogin extends javax.swing.JFrame {

    static Object rolUsuarioActual;
    
    int mausX, mausY;
    public FrmLogin() {
     initComponents();
     //Es el enter cuando los campos ya tengan informacion con un enter inicia sesion
   // txtContraseña.addActionListener(e -> btnIngresar.doClick());
    
//        Controlador.cargarImagenEnLabel01(logo, "/iconos/Palmas.png");
        ImageIcon iconoOriginal = new ImageIcon(getClass().getResource("/Iconos/inicioo.png"));
        ImageIcon iconoEscalado = ImagenUtil.escalarImagenConCalidad(iconoOriginal, logo.getWidth(), logo.getHeight());
        logo.setIcon(iconoEscalado);
        


        this.setLocationRelativeTo(null);


            try {
            System.out.println(Conectar.ProbarConexion());
            
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(FrmLogin.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        barra = new javax.swing.JPanel();
        logo = new javax.swing.JLabel();
        fondoazul = new javax.swing.JLabel();
        titulo = new javax.swing.JLabel();
        Usuario = new javax.swing.JLabel();
        Contraseña = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jSeparator2 = new javax.swing.JSeparator();
        txtUsuario = new javax.swing.JTextField();
        txtContraseña = new javax.swing.JPasswordField();
        btnIngresar = new javax.swing.JButton();
        btnSalir = new javax.swing.JButton();
        barra1 = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("RefrescaPop");
        setLocationByPlatform(true);
        setUndecorated(true);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setVerifyInputWhenFocusTarget(false);
        jPanel2.setLayout(null);

        barra.setBackground(new java.awt.Color(0, 28, 40));
        barra.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseDragged(java.awt.event.MouseEvent evt) {
                barraMouseDragged(evt);
            }
        });
        barra.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                barraMousePressed(evt);
            }
        });

        javax.swing.GroupLayout barraLayout = new javax.swing.GroupLayout(barra);
        barra.setLayout(barraLayout);
        barraLayout.setHorizontalGroup(
            barraLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 910, Short.MAX_VALUE)
        );
        barraLayout.setVerticalGroup(
            barraLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 30, Short.MAX_VALUE)
        );

        jPanel2.add(barra);
        barra.setBounds(0, 0, 910, 30);
        jPanel2.add(logo);
        logo.setBounds(0, 30, 340, 550);

        fondoazul.setBackground(new java.awt.Color(0, 28, 40));
        fondoazul.setForeground(new java.awt.Color(0, 28, 40));
        fondoazul.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Iconos/FondoNuevo.jpg"))); // NOI18N
        jPanel2.add(fondoazul);
        fondoazul.setBounds(0, 10, 340, 570);

        titulo.setFont(new java.awt.Font("Arial", 0, 48)); // NOI18N
        titulo.setText("Iniciar Sesión");
        jPanel2.add(titulo);
        titulo.setBounds(510, 130, 300, 56);

        Usuario.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        Usuario.setText("Usuario");
        jPanel2.add(Usuario);
        Usuario.setBounds(436, 280, 80, 22);

        Contraseña.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        Contraseña.setText("Contraseña");
        jPanel2.add(Contraseña);
        Contraseña.setBounds(410, 350, 110, 22);

        jSeparator1.setForeground(new java.awt.Color(0, 0, 0));
        jPanel2.add(jSeparator1);
        jSeparator1.setBounds(530, 300, 300, 10);

        jSeparator2.setForeground(new java.awt.Color(0, 0, 0));
        jPanel2.add(jSeparator2);
        jSeparator2.setBounds(530, 370, 310, 20);

        txtUsuario.setBorder(null);
        txtUsuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtUsuarioActionPerformed(evt);
            }
        });
        jPanel2.add(txtUsuario);
        txtUsuario.setBounds(530, 280, 300, 16);

        txtContraseña.setBorder(null);
        jPanel2.add(txtContraseña);
        txtContraseña.setBounds(530, 350, 310, 16);

        btnIngresar.setBackground(new java.awt.Color(15, 33, 46));
        btnIngresar.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        btnIngresar.setForeground(new java.awt.Color(255, 255, 255));
        btnIngresar.setText("Ingresar");
        btnIngresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIngresarActionPerformed(evt);
            }
        });
        jPanel2.add(btnIngresar);
        btnIngresar.setBounds(540, 440, 110, 50);

        btnSalir.setBackground(new java.awt.Color(15, 33, 46));
        btnSalir.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        btnSalir.setForeground(new java.awt.Color(255, 255, 255));
        btnSalir.setText("Salir");
        btnSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalirActionPerformed(evt);
            }
        });
        jPanel2.add(btnSalir);
        btnSalir.setBounds(660, 440, 110, 50);

        barra1.setBackground(new java.awt.Color(0, 28, 40));
        barra1.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseDragged(java.awt.event.MouseEvent evt) {
                barra1MouseDragged(evt);
            }
        });
        barra1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                barra1MousePressed(evt);
            }
        });

        javax.swing.GroupLayout barra1Layout = new javax.swing.GroupLayout(barra1);
        barra1.setLayout(barra1Layout);
        barra1Layout.setHorizontalGroup(
            barra1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 910, Short.MAX_VALUE)
        );
        barra1Layout.setVerticalGroup(
            barra1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 30, Short.MAX_VALUE)
        );

        jPanel2.add(barra1);
        barra1.setBounds(0, 0, 910, 30);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 903, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 573, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalirActionPerformed
        System.exit(0);
    }//GEN-LAST:event_btnSalirActionPerformed

    public void btnIngresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIngresarActionPerformed

      String usuario = txtUsuario.getText().trim();
    String contraseña = new String(txtContraseña.getPassword()).trim();

    if (usuario.isEmpty() || contraseña.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }
    try {
        if (ConsultarPersonal.validarUsuarioAdmin(usuario, contraseña)) {
            System.out.println("Inicio de sesión exitoso como Administrador.");
            FrmLogin.rolUsuarioActual = "Administrador";  // Guardar rol
            FrmMenuAdmin m = new FrmMenuAdmin();
            m.setVisible(true);
            this.dispose();
        } else if (ConsultarPersonal.validarUsuarioCajero(usuario, contraseña)) {
            System.out.println("Iniciaste sesion como Empleado");
            FrmLogin.rolUsuarioActual = "Cajero";  // Guardar rol
            FrmRegistrarVentas frm = new FrmRegistrarVentas();
            frm.setVisible(true);
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    } catch (ClassNotFoundException | SQLException ex) {
        Logger.getLogger(FrmLogin.class.getName()).log(Level.SEVERE, null, ex);
        JOptionPane.showMessageDialog(this, "Error al conectar con la base de datos.", "Error", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_btnIngresarActionPerformed

    private void txtUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtUsuarioActionPerformed

    }//GEN-LAST:event_txtUsuarioActionPerformed

    private void barraMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_barraMousePressed
        mausX=evt.getX();
        mausY=evt.getY();
    }//GEN-LAST:event_barraMousePressed

    private void barraMouseDragged(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_barraMouseDragged
        int x = evt.getXOnScreen();
        int y = evt.getYOnScreen();
        this.setLocation(x-mausX, y- mausY);
    }//GEN-LAST:event_barraMouseDragged

    private void barra1MouseDragged(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_barra1MouseDragged
        // TODO add your handling code here:
    }//GEN-LAST:event_barra1MouseDragged

    private void barra1MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_barra1MousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_barra1MousePressed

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
            java.util.logging.Logger.getLogger(FrmLogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FrmLogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FrmLogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrmLogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            new FrmLogin().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Contraseña;
    private javax.swing.JLabel Usuario;
    private javax.swing.JPanel barra;
    private javax.swing.JPanel barra1;
    public javax.swing.JButton btnIngresar;
    public javax.swing.JButton btnSalir;
    private javax.swing.JLabel fondoazul;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    public javax.swing.JLabel logo;
    private javax.swing.JLabel titulo;
    public javax.swing.JPasswordField txtContraseña;
    public javax.swing.JTextField txtUsuario;
    // End of variables declaration//GEN-END:variables

    public void showMessageDialog(String eq, String eq0) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}