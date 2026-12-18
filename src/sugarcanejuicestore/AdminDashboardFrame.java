package sugarcanejuicestore;



public class AdminDashboardFrame extends javax.swing.JFrame {

    public AdminDashboardFrame() {
        initComponents();
      
        String adminName = (Main.currentUser != null) ? Main.currentUser.getUsername() : "Admin";
        lblTitle.setText("Admin Dashboard (" + adminName + ")");
        lblSubtitle.setText("Total Orders: " + Main.allOrders.size()
                + " | Total Revenue: " + Main.getTotalRevenue() + " EGP"
                + " | Customers: " + Main.getCustomersCount()
                + " | Menu Items: " + Main.menuProducts.size());
    }

  

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        headerPanel = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        lblSubtitle = new javax.swing.JLabel();
        mainPanel = new javax.swing.JPanel();
        gridPanel = new javax.swing.JPanel();
        btnOrders = new javax.swing.JButton();
        btnUpdateOrder = new javax.swing.JButton();
        btnAddProd = new javax.swing.JButton();
        btnEditProd = new javax.swing.JButton();
        btnDelProd = new javax.swing.JButton();
        btnCustomers = new javax.swing.JButton();
        btnReports = new javax.swing.JButton();
        btnPromos = new javax.swing.JButton();
        btnFeedbacks = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();
        menuBar = new javax.swing.JMenuBar();
        mManage = new javax.swing.JMenu();
        miOrders = new javax.swing.JMenuItem();
        miReports = new javax.swing.JMenuItem();
        jSeparator1 = new javax.swing.JPopupMenu.Separator();
        miLogout = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Qasab Express - Admin Dashboard");

        headerPanel.setBackground(new java.awt.Color(27, 94, 58));
        headerPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 24, 16, 24));
        headerPanel.setLayout(new java.awt.GridLayout(2, 1, 0, 2));

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(255, 255, 255));
        lblTitle.setText("Admin Dashboard");
        headerPanel.add(lblTitle);

        lblSubtitle.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblSubtitle.setForeground(new java.awt.Color(209, 237, 216));
        lblSubtitle.setText("Store management overview");
        headerPanel.add(lblSubtitle);

        getContentPane().add(headerPanel, java.awt.BorderLayout.NORTH);

        mainPanel.setBackground(new java.awt.Color(255, 246, 229));
        mainPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 24, 20, 24));
        mainPanel.setPreferredSize(new java.awt.Dimension(1050, 600));
        mainPanel.setLayout(new java.awt.BorderLayout());

        gridPanel.setOpaque(false);
        gridPanel.setLayout(new java.awt.GridLayout(2, 5, 14, 14));

        btnOrders.setBackground(new java.awt.Color(72, 189, 176));
        btnOrders.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnOrders.setForeground(new java.awt.Color(255, 255, 255));
        btnOrders.setText("View All Orders");
        btnOrders.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnOrdersActionPerformed(evt);
            }
        });
        gridPanel.add(btnOrders);

        btnUpdateOrder.setBackground(new java.awt.Color(72, 189, 176));
        btnUpdateOrder.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnUpdateOrder.setForeground(new java.awt.Color(255, 255, 255));
        btnUpdateOrder.setText("Update Order Status");
        btnUpdateOrder.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateOrderActionPerformed(evt);
            }
        });
        gridPanel.add(btnUpdateOrder);

        btnAddProd.setBackground(new java.awt.Color(72, 189, 176));
        btnAddProd.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnAddProd.setForeground(new java.awt.Color(255, 255, 255));
        btnAddProd.setText("Add New Drink");
        btnAddProd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddProdActionPerformed(evt);
            }
        });
        gridPanel.add(btnAddProd);

        btnEditProd.setBackground(new java.awt.Color(114, 201, 196));
        btnEditProd.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnEditProd.setForeground(new java.awt.Color(255, 255, 255));
        btnEditProd.setText("Edit Drink");
        btnEditProd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditProdActionPerformed(evt);
            }
        });
        gridPanel.add(btnEditProd);

        btnDelProd.setBackground(new java.awt.Color(114, 201, 196));
        btnDelProd.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnDelProd.setForeground(new java.awt.Color(255, 255, 255));
        btnDelProd.setText("Delete Drink");
        btnDelProd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDelProdActionPerformed(evt);
            }
        });
        gridPanel.add(btnDelProd);

        btnCustomers.setBackground(new java.awt.Color(114, 201, 196));
        btnCustomers.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnCustomers.setForeground(new java.awt.Color(255, 255, 255));
        btnCustomers.setText("View Customers");
        btnCustomers.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCustomersActionPerformed(evt);
            }
        });
        gridPanel.add(btnCustomers);

        btnReports.setBackground(new java.awt.Color(114, 201, 196));
        btnReports.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnReports.setForeground(new java.awt.Color(255, 255, 255));
        btnReports.setText("Sales Reports");
        btnReports.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReportsActionPerformed(evt);
            }
        });
        gridPanel.add(btnReports);

        btnPromos.setBackground(new java.awt.Color(38, 159, 154));
        btnPromos.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnPromos.setForeground(new java.awt.Color(255, 255, 255));
        btnPromos.setText("Promo Codes");
        btnPromos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPromosActionPerformed(evt);
            }
        });
        gridPanel.add(btnPromos);

        btnFeedbacks.setBackground(new java.awt.Color(38, 159, 154));
        btnFeedbacks.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnFeedbacks.setForeground(new java.awt.Color(255, 255, 255));
        btnFeedbacks.setText("Customer Reviews");
        btnFeedbacks.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFeedbacksActionPerformed(evt);
            }
        });
        gridPanel.add(btnFeedbacks);

        btnLogout.setBackground(new java.awt.Color(38, 159, 154));
        btnLogout.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnLogout.setForeground(new java.awt.Color(255, 255, 255));
        btnLogout.setText("Logout");
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });
        gridPanel.add(btnLogout);

        mainPanel.add(gridPanel, java.awt.BorderLayout.CENTER);

        getContentPane().add(mainPanel, java.awt.BorderLayout.CENTER);

        mManage.setText("Manage");

        miOrders.setText("All Orders");
        miOrders.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                miOrdersActionPerformed(evt);
            }
        });
        mManage.add(miOrders);

        miReports.setText("Sales Reports");
        miReports.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                miReportsActionPerformed(evt);
            }
        });
        mManage.add(miReports);
        mManage.add(jSeparator1);

        miLogout.setText("Logout");
        miLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                miLogoutActionPerformed(evt);
            }
        });
        mManage.add(miLogout);

        menuBar.add(mManage);

        setJMenuBar(menuBar);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void miOrdersActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_miOrdersActionPerformed
        dispose();
        new AdminAllOrdersFrame().setVisible(true);
    }//GEN-LAST:event_miOrdersActionPerformed

    private void miReportsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_miReportsActionPerformed
        dispose();
        new AdminReportsFrame().setVisible(true);
    }//GEN-LAST:event_miReportsActionPerformed

    private void miLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_miLogoutActionPerformed
        Main.currentUser = null;
        dispose();
        new LoginFrame().setVisible(true);
    }//GEN-LAST:event_miLogoutActionPerformed

    private void btnOrdersActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnOrdersActionPerformed
        dispose();
        new AdminAllOrdersFrame().setVisible(true);
    }//GEN-LAST:event_btnOrdersActionPerformed

    private void btnUpdateOrderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateOrderActionPerformed
        dispose();
        new AdminUpdateOrderFrame().setVisible(true);
    }//GEN-LAST:event_btnUpdateOrderActionPerformed

    private void btnAddProdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddProdActionPerformed
        dispose();
        new AdminAddProductFrame().setVisible(true);
    }//GEN-LAST:event_btnAddProdActionPerformed

    private void btnEditProdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditProdActionPerformed
        dispose();
        new AdminEditProductFrame().setVisible(true);
    }//GEN-LAST:event_btnEditProdActionPerformed

    private void btnDelProdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDelProdActionPerformed
        dispose();
        new AdminDeleteProductFrame().setVisible(true);
    }//GEN-LAST:event_btnDelProdActionPerformed

    private void btnCustomersActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCustomersActionPerformed
        dispose();
        new AdminCustomersFrame().setVisible(true);
    }//GEN-LAST:event_btnCustomersActionPerformed

    private void btnReportsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReportsActionPerformed
        dispose();
        new AdminReportsFrame().setVisible(true);
    }//GEN-LAST:event_btnReportsActionPerformed

    private void btnPromosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPromosActionPerformed
        dispose();
        new AdminPromoFrame().setVisible(true);
    }//GEN-LAST:event_btnPromosActionPerformed

    private void btnFeedbacksActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFeedbacksActionPerformed
        dispose();
        new AdminFeedbackFrame().setVisible(true);
    }//GEN-LAST:event_btnFeedbacksActionPerformed

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        Main.currentUser = null;
        dispose();
        new LoginFrame().setVisible(true);
    }//GEN-LAST:event_btnLogoutActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddProd;
    private javax.swing.JButton btnCustomers;
    private javax.swing.JButton btnDelProd;
    private javax.swing.JButton btnEditProd;
    private javax.swing.JButton btnFeedbacks;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnOrders;
    private javax.swing.JButton btnPromos;
    private javax.swing.JButton btnReports;
    private javax.swing.JButton btnUpdateOrder;
    private javax.swing.JPanel gridPanel;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JPopupMenu.Separator jSeparator1;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JMenu mManage;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JMenuBar menuBar;
    private javax.swing.JMenuItem miLogout;
    private javax.swing.JMenuItem miOrders;
    private javax.swing.JMenuItem miReports;
    // End of variables declaration//GEN-END:variables
}
