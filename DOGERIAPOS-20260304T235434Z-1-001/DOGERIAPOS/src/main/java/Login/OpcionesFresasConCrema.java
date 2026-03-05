
package Login;

import java.awt.Graphics;
import javax.swing.ImageIcon;
import javax.swing.JPanel;


public class OpcionesFresasConCrema extends javax.swing.JFrame {

private FrmRegistrarVentas parent;
 
    public OpcionesFresasConCrema(FrmRegistrarVentas parent) {
        this.parent = parent;
        this.setContentPane(new ImagendeFondo());//para el fond
        initComponents();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
    }
    
    
    
    
     public OpcionesFresasConCrema() {
    this(null); // llama al constructor que ya tienes, con null
}
         
    public class ImagendeFondo extends JPanel{ // Para ponerle fondo al JFrame

        /**
         *
         * @param g
         */
         
      @Override
        public void paintComponent(Graphics g) {
            super.paintComponent(g);

            
            ImageIcon imagen3 = new ImageIcon(getClass().getResource("/FondosFrame/FondoAzul2.jpg"));
            g.drawImage(imagen3.getImage(), 0, 0, getWidth(), getHeight(), this);
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jBtnFresasConCremaGrandes = new javax.swing.JButton();
        jBtnFresasConCremaYNieveGrandes = new javax.swing.JButton();
        jBtnFresasConCremaChicas = new javax.swing.JButton();
        jBtnFresasConCremaYNieveChicas = new javax.swing.JButton();
        jBtnCancelar = new javax.swing.JButton();
        jSeparator1 = new javax.swing.JSeparator();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setFocusable(false);
        setUndecorated(true);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Seleccione una presentación");

        jBtnFresasConCremaGrandes.setBackground(new java.awt.Color(0, 0, 102));
        jBtnFresasConCremaGrandes.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jBtnFresasConCremaGrandes.setForeground(new java.awt.Color(255, 255, 255));
        jBtnFresasConCremaGrandes.setText("Fresas con crema grandes");
        jBtnFresasConCremaGrandes.setBorder(javax.swing.BorderFactory.createCompoundBorder());
        jBtnFresasConCremaGrandes.setBorderPainted(false);
        jBtnFresasConCremaGrandes.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jBtnFresasConCremaGrandes.setFocusPainted(false);
        jBtnFresasConCremaGrandes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnFresasConCremaGrandesActionPerformed(evt);
            }
        });

        jBtnFresasConCremaYNieveGrandes.setBackground(new java.awt.Color(0, 0, 102));
        jBtnFresasConCremaYNieveGrandes.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jBtnFresasConCremaYNieveGrandes.setForeground(new java.awt.Color(255, 255, 255));
        jBtnFresasConCremaYNieveGrandes.setText("Fresas con crema y nieve grandes");
        jBtnFresasConCremaYNieveGrandes.setBorder(javax.swing.BorderFactory.createCompoundBorder());
        jBtnFresasConCremaYNieveGrandes.setBorderPainted(false);
        jBtnFresasConCremaYNieveGrandes.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jBtnFresasConCremaYNieveGrandes.setFocusPainted(false);
        jBtnFresasConCremaYNieveGrandes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnFresasConCremaYNieveGrandesActionPerformed(evt);
            }
        });

        jBtnFresasConCremaChicas.setBackground(new java.awt.Color(0, 0, 102));
        jBtnFresasConCremaChicas.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jBtnFresasConCremaChicas.setForeground(new java.awt.Color(255, 255, 255));
        jBtnFresasConCremaChicas.setText("Fresas con crema chicas");
        jBtnFresasConCremaChicas.setBorder(javax.swing.BorderFactory.createCompoundBorder());
        jBtnFresasConCremaChicas.setBorderPainted(false);
        jBtnFresasConCremaChicas.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jBtnFresasConCremaChicas.setFocusPainted(false);
        jBtnFresasConCremaChicas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnFresasConCremaChicasActionPerformed(evt);
            }
        });

        jBtnFresasConCremaYNieveChicas.setBackground(new java.awt.Color(0, 0, 102));
        jBtnFresasConCremaYNieveChicas.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jBtnFresasConCremaYNieveChicas.setForeground(new java.awt.Color(255, 255, 255));
        jBtnFresasConCremaYNieveChicas.setText("Fresas con crema y nieve chicas");
        jBtnFresasConCremaYNieveChicas.setBorder(javax.swing.BorderFactory.createCompoundBorder());
        jBtnFresasConCremaYNieveChicas.setBorderPainted(false);
        jBtnFresasConCremaYNieveChicas.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jBtnFresasConCremaYNieveChicas.setFocusPainted(false);
        jBtnFresasConCremaYNieveChicas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnFresasConCremaYNieveChicasActionPerformed(evt);
            }
        });

        jBtnCancelar.setBackground(new java.awt.Color(153, 0, 0));
        jBtnCancelar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jBtnCancelar.setForeground(new java.awt.Color(255, 255, 255));
        jBtnCancelar.setText("Cancelar");
        jBtnCancelar.setFocusPainted(false);
        jBtnCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnCancelarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(39, 39, 39)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 425, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(141, 141, 141)
                                .addComponent(jBtnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(87, 87, 87)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jBtnFresasConCremaYNieveGrandes, javax.swing.GroupLayout.PREFERRED_SIZE, 305, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jBtnFresasConCremaGrandes, javax.swing.GroupLayout.PREFERRED_SIZE, 305, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jBtnFresasConCremaChicas, javax.swing.GroupLayout.PREFERRED_SIZE, 305, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jBtnFresasConCremaYNieveChicas, javax.swing.GroupLayout.PREFERRED_SIZE, 305, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(39, 50, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(21, 21, 21)
                .addComponent(jBtnFresasConCremaGrandes, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jBtnFresasConCremaYNieveGrandes, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24)
                .addComponent(jBtnFresasConCremaChicas, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addComponent(jBtnFresasConCremaYNieveChicas, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 62, Short.MAX_VALUE)
                .addComponent(jBtnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jBtnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnCancelarActionPerformed
        this.dispose();
    }//GEN-LAST:event_jBtnCancelarActionPerformed

    private void jBtnFresasConCremaGrandesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnFresasConCremaGrandesActionPerformed
    String id = "22";
    String nombre = "Fresas con crema grandes";
    int cantidad = 1;
    double precio = parent.obtenerPrecioProducto(id); // ✅ desde BD

    parent.agregarProducto(id, nombre, cantidad, precio);
    parent.calcularTotal();
    this.dispose();
    }//GEN-LAST:event_jBtnFresasConCremaGrandesActionPerformed

    private void jBtnFresasConCremaYNieveGrandesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnFresasConCremaYNieveGrandesActionPerformed
    String id = "23";
    String nombre = "Fresas con crema y nieves grandes";
    int cantidad = 1;
    double precio = parent.obtenerPrecioProducto(id); // ✅ desde BD

    parent.agregarProducto(id, nombre, cantidad, precio);
    parent.calcularTotal();
    this.dispose();
    }//GEN-LAST:event_jBtnFresasConCremaYNieveGrandesActionPerformed

    private void jBtnFresasConCremaChicasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnFresasConCremaChicasActionPerformed
    String id = "24";
    String nombre = "Fresas con crema chicas";
    int cantidad = 1;
    double precio = parent.obtenerPrecioProducto(id); // ✅ desde BD

    parent.agregarProducto(id, nombre, cantidad, precio);
    parent.calcularTotal();
    this.dispose();
    }//GEN-LAST:event_jBtnFresasConCremaChicasActionPerformed

    private void jBtnFresasConCremaYNieveChicasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnFresasConCremaYNieveChicasActionPerformed
    String id = "25";
    String nombre = "Fresas con crema chicas y nieve chicas";
    int cantidad = 1;
    double precio = parent.obtenerPrecioProducto(id); // ✅ desde BD

    parent.agregarProducto(id, nombre, cantidad, precio);
    parent.calcularTotal();
    this.dispose();
    }//GEN-LAST:event_jBtnFresasConCremaYNieveChicasActionPerformed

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
            java.util.logging.Logger.getLogger(OpcionesFresasConCrema.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(OpcionesFresasConCrema.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(OpcionesFresasConCrema.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(OpcionesFresasConCrema.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new OpcionesFresasConCrema().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jBtnCancelar;
    private javax.swing.JButton jBtnFresasConCremaChicas;
    private javax.swing.JButton jBtnFresasConCremaGrandes;
    private javax.swing.JButton jBtnFresasConCremaYNieveChicas;
    private javax.swing.JButton jBtnFresasConCremaYNieveGrandes;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JSeparator jSeparator1;
    // End of variables declaration//GEN-END:variables
}
