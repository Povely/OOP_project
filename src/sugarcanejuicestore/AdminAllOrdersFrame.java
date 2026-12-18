package sugarcanejuicestore;

import java.awt.Color;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class AdminAllOrdersFrame extends javax.swing.JFrame {

    private final ArrayList<Order> filtered = new ArrayList<>();

    public AdminAllOrdersFrame() {
        initComponents();
    }

    private void loadOrders(String statusFilter) {
        filtered.clear();
        for (int i = 0; i < Main.allOrders.size(); i++) {
            Order o = Main.allOrders.get(i);
            if (statusFilter.equals("All") || o.getStatus().equalsIgnoreCase(statusFilter)) {
                filtered.add(o);
            }
        }
        String[] arr = new String[filtered.size()];
        for (int i = 0; i < filtered.size(); i++) {
            arr[i] = filtered.get(i).toString();
        }
        listOrders.setListData(arr);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        headerPanel = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        lblSubtitle = new javax.swing.JLabel();
        mainPanel = new javax.swing.JPanel();
        topCard = new javax.swing.JPanel();
        lblFilter = new javax.swing.JLabel();
        cbFilter = new javax.swing.JComboBox<>();
        btnFilter = new javax.swing.JButton();
        scrollPane = new javax.swing.JScrollPane();
        listOrders = new javax.swing.JList<>();
        southPanel = new javax.swing.JPanel();
        btnUpdate = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Qasab Express - Admin - All Orders");

        headerPanel.setBackground(new java.awt.Color(27, 94, 58));
        headerPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 24, 16, 24));
        headerPanel.setLayout(new java.awt.GridLayout(2, 1, 0, 2));

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(255, 255, 255));
        lblTitle.setText("All Customer Orders");
        headerPanel.add(lblTitle);

        lblSubtitle.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblSubtitle.setForeground(new java.awt.Color(209, 237, 216));
        lblSubtitle.setText("Filter by status or select an order to update");
        headerPanel.add(lblSubtitle);

        mainPanel.setBackground(new java.awt.Color(255, 246, 229));
        mainPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(18, 22, 18, 22));
        mainPanel.setPreferredSize(new java.awt.Dimension(1050, 600));
        mainPanel.setLayout(new java.awt.BorderLayout(0, 14));

        topCard.setBackground(new java.awt.Color(255, 255, 255));
        topCard.setBorder(javax.swing.BorderFactory.createCompoundBorder(new javax.swing.border.LineBorder(new java.awt.Color(214, 228, 214), 1, true), javax.swing.BorderFactory.createEmptyBorder(8, 14, 8, 14)));

        lblFilter.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblFilter.setText("Filter Status:");

        cbFilter.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All", "Pending", "Preparing", "Delivered" }));

        btnFilter.setBackground(new java.awt.Color(38, 159, 154));
        btnFilter.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnFilter.setForeground(new java.awt.Color(255, 255, 255));
        btnFilter.setText("Apply Filter");
        btnFilter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFilterActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout topCardLayout = new javax.swing.GroupLayout(topCard);
        topCard.setLayout(topCardLayout);
        topCardLayout.setHorizontalGroup(
            topCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(topCardLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(lblFilter)
                .addGap(10, 10, 10)
                .addComponent(cbFilter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(51, 51, 51)
                .addComponent(btnFilter)
                .addContainerGap())
        );
        topCardLayout.setVerticalGroup(
            topCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(topCardLayout.createSequentialGroup()
                .addGroup(topCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(topCardLayout.createSequentialGroup()
                        .addGap(8, 8, 8)
                        .addComponent(lblFilter))
                    .addGroup(topCardLayout.createSequentialGroup()
                        .addGap(7, 7, 7)
                        .addGroup(topCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cbFilter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnFilter, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        mainPanel.add(topCard, java.awt.BorderLayout.NORTH);

        listOrders.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        scrollPane.setViewportView(listOrders);

        mainPanel.add(scrollPane, java.awt.BorderLayout.CENTER);

        southPanel.setOpaque(false);

        btnUpdate.setBackground(new java.awt.Color(114, 201, 196));
        btnUpdate.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnUpdate.setForeground(new java.awt.Color(255, 255, 255));
        btnUpdate.setText("Update Selected Status");
        btnUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateActionPerformed(evt);
            }
        });

        btnBack.setBackground(new java.awt.Color(38, 159, 154));
        btnBack.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnBack.setForeground(new java.awt.Color(255, 255, 255));
        btnBack.setText("Back to Dashboard");
        btnBack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBackActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout southPanelLayout = new javax.swing.GroupLayout(southPanel);
        southPanel.setLayout(southPanelLayout);
        southPanelLayout.setHorizontalGroup(
            southPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(southPanelLayout.createSequentialGroup()
                .addGap(335, 335, 335)
                .addComponent(btnUpdate)
                .addGap(18, 18, 18)
                .addComponent(btnBack, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(335, 335, 335))
        );
        southPanelLayout.setVerticalGroup(
            southPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(southPanelLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addGroup(southPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnBack, javax.swing.GroupLayout.DEFAULT_SIZE, 39, Short.MAX_VALUE)
                    .addComponent(btnUpdate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        mainPanel.add(southPanel, java.awt.BorderLayout.SOUTH);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(headerPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 1050, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(mainPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(headerPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(mainPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 512, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnFilterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFilterActionPerformed
        String sel = (String) cbFilter.getSelectedItem();
        loadOrders(sel);
    }//GEN-LAST:event_btnFilterActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        int idx = listOrders.getSelectedIndex();
        if (idx < 0) {
            JOptionPane.showMessageDialog(this, "Select an order first!",
                    "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Main.selectedOrder = filtered.get(idx);
        dispose();
        new AdminUpdateOrderFrame().setVisible(true);
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        dispose();
        new AdminDashboardFrame().setVisible(true);
    }//GEN-LAST:event_btnBackActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnFilter;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JComboBox<String> cbFilter;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JLabel lblFilter;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JList<String> listOrders;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JPanel southPanel;
    private javax.swing.JPanel topCard;
    // End of variables declaration//GEN-END:variables
}
