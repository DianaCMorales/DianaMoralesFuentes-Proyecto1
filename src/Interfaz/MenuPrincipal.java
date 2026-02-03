/* UNED I Cuatrimestre 2024
* Estructura de datos (00825)
 Proyecto 1: Registro de Eventos Deportivos
Estudiante: Diana Morales Fuentes Ced: 402550101
 */
//-----------------------------------------------------------------------------------
package Interfaz;

import java.util.LinkedList;

public class MenuPrincipal extends javax.swing.JFrame {
    private final LinkedList<Evento> listaEventos;
    private int contador = 1;
    
    public MenuPrincipal(LinkedList<Evento> listaEventos) {
        initComponents();
        this.listaEventos = listaEventos;
        
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        RegistroButton = new javax.swing.JButton();
        ListadoButton = new javax.swing.JButton();
        BusquedaButton = new javax.swing.JButton();
        ComparacionButton = new javax.swing.JButton();
        OrdenamientoButton = new javax.swing.JButton();
        SalirButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(231, 212, 123));

        RegistroButton.setBackground(new java.awt.Color(255, 255, 51));
        RegistroButton.setText("1. Registro de Eventos");
        RegistroButton.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        RegistroButton.setName("RegistroButton"); // NOI18N
        RegistroButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RegistroButtonActionPerformed(evt);
            }
        });

        ListadoButton.setBackground(java.awt.Color.orange);
        ListadoButton.setText("2. Listado de Eventos");
        ListadoButton.setName("ListadoButton"); // NOI18N
        ListadoButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ListadoButtonActionPerformed(evt);
            }
        });

        BusquedaButton.setBackground(new java.awt.Color(255, 153, 51));
        BusquedaButton.setText("3. Busqueda y Edicion de un Evento");
        BusquedaButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BusquedaButtonActionPerformed(evt);
            }
        });

        ComparacionButton.setBackground(new java.awt.Color(102, 204, 0));
        ComparacionButton.setText("4. Comparacion de Valores");
        ComparacionButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ComparacionButtonActionPerformed(evt);
            }
        });

        OrdenamientoButton.setBackground(new java.awt.Color(153, 204, 0));
        OrdenamientoButton.setText("5. Ordenamiento lista de Eventos Deportivos ");
        OrdenamientoButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                OrdenamientoButtonActionPerformed(evt);
            }
        });

        SalirButton.setBackground(new java.awt.Color(255, 51, 0));
        SalirButton.setText("Salir");
        SalirButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SalirButtonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(162, 162, 162)
                        .addComponent(SalirButton))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(ListadoButton)
                            .addComponent(RegistroButton)
                            .addComponent(BusquedaButton)
                            .addComponent(OrdenamientoButton)
                            .addComponent(ComparacionButton))))
                .addContainerGap(108, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(RegistroButton)
                .addGap(18, 18, 18)
                .addComponent(ListadoButton, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28)
                .addComponent(BusquedaButton)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 20, Short.MAX_VALUE)
                .addComponent(ComparacionButton)
                .addGap(27, 27, 27)
                .addComponent(OrdenamientoButton)
                .addGap(18, 18, 18)
                .addComponent(SalirButton)
                .addGap(20, 20, 20))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void RegistroButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RegistroButtonActionPerformed
        RegistroEvento RE = new RegistroEvento(listaEventos, contador);
        RE.setVisible(true);
        RE.setLocationRelativeTo(this);
    }//GEN-LAST:event_RegistroButtonActionPerformed

    private void ListadoButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ListadoButtonActionPerformed

        ListadoEvento LE = new ListadoEvento(listaEventos);
        LE.setVisible(true);
        LE.setLocationRelativeTo(this);
    }//GEN-LAST:event_ListadoButtonActionPerformed

    private void BusquedaButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BusquedaButtonActionPerformed
        BusquedaEvento BEC = new BusquedaEvento (listaEventos);
        BEC.setVisible(true);
        BEC.setLocationRelativeTo(this);
    }//GEN-LAST:event_BusquedaButtonActionPerformed

    private void ComparacionButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ComparacionButtonActionPerformed
        ComparacionEvento CE = new ComparacionEvento(listaEventos);
        CE.setVisible(true);
        CE.setLocationRelativeTo(this);
    }//GEN-LAST:event_ComparacionButtonActionPerformed

    private void OrdenamientoButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_OrdenamientoButtonActionPerformed
        OrdenamientoEvento OE = new OrdenamientoEvento(listaEventos);
        OE.setVisible(true);
        OE.setLocationRelativeTo(this);
    }//GEN-LAST:event_OrdenamientoButtonActionPerformed

    private void SalirButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SalirButtonActionPerformed
        this.dispose();
    }//GEN-LAST:event_SalirButtonActionPerformed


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
            java.util.logging.Logger.getLogger(MenuPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MenuPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MenuPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MenuPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        
        LinkedList<Evento> listaEventos = new LinkedList<>();
        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MenuPrincipal(listaEventos).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BusquedaButton;
    private javax.swing.JButton ComparacionButton;
    private javax.swing.JButton ListadoButton;
    private javax.swing.JButton OrdenamientoButton;
    private javax.swing.JButton RegistroButton;
    private javax.swing.JButton SalirButton;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
