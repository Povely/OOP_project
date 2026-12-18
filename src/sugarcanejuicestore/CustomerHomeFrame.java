package sugarcanejuicestore;

public class CustomerHomeFrame extends javax.swing.JFrame {

    public CustomerHomeFrame() {
        initComponents();
        btnCart.setText("My Cart (" + Main.currentCart.size() + ")");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        btnAllMenu = new javax.swing.JButton();
        btnCart = new javax.swing.JButton();
        btnMyOrders = new javax.swing.JButton();
        btnTrack = new javax.swing.JButton();
        btnProfile = new javax.swing.JButton();
        btnFeedback = new javax.swing.JButton();
        btnAbout = new javax.swing.JButton();
        btnHelp = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Qasab Express - Customer Home");

        mainPanel.setBackground(new java.awt.Color(255, 246, 229));
        mainPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setPreferredSize(new java.awt.Dimension(1050, 600));
        mainPanel.setLayout(new java.awt.GridLayout(3, 3, 10, 10));

        btnAllMenu.setBackground(new java.awt.Color(0, 204, 204));
        btnAllMenu.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        btnAllMenu.setText("Menu");
        btnAllMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAllMenuActionPerformed(evt);
            }
        });
        mainPanel.add(btnAllMenu);

        btnCart.setBackground(new java.awt.Color(0, 204, 204));
        btnCart.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        btnCart.setText("My Cart");
        btnCart.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCartActionPerformed(evt);
            }
        });
        mainPanel.add(btnCart);

        btnMyOrders.setBackground(new java.awt.Color(0, 204, 204));
        btnMyOrders.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        btnMyOrders.setText("My Orders ");
        btnMyOrders.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMyOrdersActionPerformed(evt);
            }
        });
        mainPanel.add(btnMyOrders);

        btnTrack.setBackground(new java.awt.Color(114, 201, 196));
        btnTrack.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        btnTrack.setText("Track Order");
        btnTrack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTrackActionPerformed(evt);
            }
        });
        mainPanel.add(btnTrack);

        btnProfile.setBackground(new java.awt.Color(114, 201, 196));
        btnProfile.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        btnProfile.setText("My Profile");
        btnProfile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProfileActionPerformed(evt);
            }
        });
        mainPanel.add(btnProfile);

        btnFeedback.setBackground(new java.awt.Color(114, 201, 196));
        btnFeedback.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        btnFeedback.setText("Send Feedback");
        btnFeedback.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFeedbackActionPerformed(evt);
            }
        });
        mainPanel.add(btnFeedback);

        btnAbout.setBackground(new java.awt.Color(72, 189, 176));
        btnAbout.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        btnAbout.setText("About Store");
        btnAbout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAboutActionPerformed(evt);
            }
        });
        mainPanel.add(btnAbout);

        btnHelp.setBackground(new java.awt.Color(72, 189, 176));
        btnHelp.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        btnHelp.setText("Help & FAQ");
        btnHelp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHelpActionPerformed(evt);
            }
        });
        mainPanel.add(btnHelp);

        btnLogout.setBackground(new java.awt.Color(72, 189, 176));
        btnLogout.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        btnLogout.setText("Logout");
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });
        mainPanel.add(btnLogout);

        getContentPane().add(mainPanel, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnAllMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAllMenuActionPerformed
        dispose();
        new AllMenuFrame().setVisible(true);
    }//GEN-LAST:event_btnAllMenuActionPerformed

    private void btnCartActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCartActionPerformed
        dispose();
        new CartFrame().setVisible(true);
    }//GEN-LAST:event_btnCartActionPerformed

    private void btnMyOrdersActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMyOrdersActionPerformed
        dispose();
        new MyOrdersFrame().setVisible(true);
    }//GEN-LAST:event_btnMyOrdersActionPerformed

    private void btnTrackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTrackActionPerformed
        dispose();
        new OrderTrackingFrame().setVisible(true);
    }//GEN-LAST:event_btnTrackActionPerformed

    private void btnProfileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProfileActionPerformed
        dispose();
        new CustomerProfileFrame().setVisible(true);
    }//GEN-LAST:event_btnProfileActionPerformed

    private void btnFeedbackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFeedbackActionPerformed
        dispose();
        new FeedbackFrame().setVisible(true);
    }//GEN-LAST:event_btnFeedbackActionPerformed

    private void btnAboutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAboutActionPerformed
        dispose();
        new AboutStoreFrame().setVisible(true);
    }//GEN-LAST:event_btnAboutActionPerformed

    private void btnHelpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHelpActionPerformed
        dispose();
        new HelpFAQFrame().setVisible(true);
    }//GEN-LAST:event_btnHelpActionPerformed

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        Main.currentUser = null;
        Main.clearSessionCart();
        dispose();
        new LoginFrame().setVisible(true);
    }//GEN-LAST:event_btnLogoutActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAbout;
    private javax.swing.JButton btnAllMenu;
    private javax.swing.JButton btnCart;
    private javax.swing.JButton btnFeedback;
    private javax.swing.JButton btnHelp;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnMyOrders;
    private javax.swing.JButton btnProfile;
    private javax.swing.JButton btnTrack;
    private javax.swing.JPanel mainPanel;
    // End of variables declaration//GEN-END:variables
}
