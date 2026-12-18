package sugarcanejuicestore;

import java.awt.Color;
import javax.swing.JOptionPane;

public class AdminUpdateOrderFrame extends javax.swing.JFrame {

    public AdminUpdateOrderFrame() {
        initComponents();
        update();
    }

    private void update() {
     
        for (int i = 0; i < Main.allOrders.size(); i++) {
            Order o = Main.allOrders.get(i);
            cbOrders.addItem("#" + o.getOrderId() + " (" + o.getCustomerUsername() + " - " + o.getStatus() + ")");
        }
        if (Main.selectedOrder != null) {
            for (int i = 0; i < Main.allOrders.size(); i++) {
                if (Main.allOrders.get(i).getOrderId() == Main.selectedOrder.getOrderId()) {
                    cbOrders.setSelectedIndex(i);
                    break;
                }
            }
        }
  
    }

    private void showSelectedOrderDetails() {
        int idx = cbOrders.getSelectedIndex();
        if (idx >= 0 && idx < Main.allOrders.size()) {
            Order o = Main.allOrders.get(idx);
            areaDetails.setText(o.getSummary() + "\nAddress: " + o.getDeliveryAddress()
                    + "\nPayment: " + o.getPaymentMethod() + "\n\nItems:\n" + o.getItemsDetails());
            areaDetails.setCaretPosition(0);
            if (o.getStatus().equalsIgnoreCase("Preparing")) {
                rbPreparing.setSelected(true);
            } else if (o.getStatus().equalsIgnoreCase("Delivered")) {
                rbDelivered.setSelected(true);
            } else {
                rbPending.setSelected(true);
            }
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroupStatus = new javax.swing.ButtonGroup();
        headerPanel = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        lblSubtitle = new javax.swing.JLabel();
        mainPanel = new javax.swing.JPanel();
        topCard = new javax.swing.JPanel();
        orderRow = new javax.swing.JPanel();
        lblSelect = new javax.swing.JLabel();
        cbOrders = new javax.swing.JComboBox<>();
        statusRow = new javax.swing.JPanel();
        rbPending = new javax.swing.JRadioButton();
        rbPreparing = new javax.swing.JRadioButton();
        rbDelivered = new javax.swing.JRadioButton();
        scrollPane = new javax.swing.JScrollPane();
        areaDetails = new javax.swing.JTextArea();
        southPanel = new javax.swing.JPanel();
        btnSave = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Qasab Express - Admin - Update Order");

        headerPanel.setBackground(new java.awt.Color(27, 94, 58));
        headerPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 24, 16, 24));
        headerPanel.setLayout(new java.awt.GridLayout(2, 1, 0, 2));

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(255, 255, 255));
        lblTitle.setText("Update Order Status");
        headerPanel.add(lblTitle);

        lblSubtitle.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblSubtitle.setForeground(new java.awt.Color(209, 237, 216));
        lblSubtitle.setText("Select an order and change its preparation/delivery status");
        headerPanel.add(lblSubtitle);

        getContentPane().add(headerPanel, java.awt.BorderLayout.NORTH);

        mainPanel.setBackground(new java.awt.Color(255, 246, 229));
        mainPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(18, 22, 18, 22));
        mainPanel.setPreferredSize(new java.awt.Dimension(1050, 600));

        topCard.setBackground(new java.awt.Color(255, 255, 255));
        topCard.setBorder(javax.swing.BorderFactory.createCompoundBorder(new javax.swing.border.LineBorder(new java.awt.Color(214, 228, 214), 1, true), javax.swing.BorderFactory.createEmptyBorder(10, 14, 10, 14)));

        orderRow.setOpaque(false);
        orderRow.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 2));

        lblSelect.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblSelect.setText("Select Order:");
        orderRow.add(lblSelect);

        cbOrders.setPreferredSize(new java.awt.Dimension(360, 30));
        cbOrders.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbOrdersActionPerformed(evt);
            }
        });
        orderRow.add(cbOrders);

        statusRow.setOpaque(false);

        buttonGroupStatus.add(rbPending);
        rbPending.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        rbPending.setSelected(true);
        rbPending.setText("Pending");
        rbPending.setOpaque(false);

        buttonGroupStatus.add(rbPreparing);
        rbPreparing.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        rbPreparing.setText("Preparing");
        rbPreparing.setOpaque(false);

        buttonGroupStatus.add(rbDelivered);
        rbDelivered.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        rbDelivered.setText("Delivered");
        rbDelivered.setOpaque(false);

        javax.swing.GroupLayout statusRowLayout = new javax.swing.GroupLayout(statusRow);
        statusRow.setLayout(statusRowLayout);
        statusRowLayout.setHorizontalGroup(
            statusRowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(statusRowLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(rbPending)
                .addGap(16, 16, 16)
                .addComponent(rbPreparing)
                .addGap(16, 16, 16)
                .addComponent(rbDelivered))
        );
        statusRowLayout.setVerticalGroup(
            statusRowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(statusRowLayout.createSequentialGroup()
                .addGap(2, 2, 2)
                .addGroup(statusRowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(rbPending)
                    .addComponent(rbPreparing)
                    .addComponent(rbDelivered)))
        );

        javax.swing.GroupLayout topCardLayout = new javax.swing.GroupLayout(topCard);
        topCard.setLayout(topCardLayout);
        topCardLayout.setHorizontalGroup(
            topCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(orderRow, javax.swing.GroupLayout.PREFERRED_SIZE, 976, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(statusRow, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        topCardLayout.setVerticalGroup(
            topCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(topCardLayout.createSequentialGroup()
                .addComponent(orderRow, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(statusRow, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        areaDetails.setEditable(false);
        areaDetails.setColumns(20);
        areaDetails.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        areaDetails.setRows(5);
        scrollPane.setViewportView(areaDetails);

        southPanel.setOpaque(false);

        btnSave.setBackground(new java.awt.Color(114, 201, 196));
        btnSave.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnSave.setForeground(new java.awt.Color(255, 255, 255));
        btnSave.setText("Save New Status");
        btnSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaveActionPerformed(evt);
            }
        });

        btnBack.setBackground(new java.awt.Color(72, 189, 176));
        btnBack.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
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
                .addGap(160, 160, 160)
                .addComponent(btnSave, javax.swing.GroupLayout.PREFERRED_SIZE, 179, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 169, Short.MAX_VALUE)
                .addComponent(btnBack, javax.swing.GroupLayout.PREFERRED_SIZE, 211, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        southPanelLayout.setVerticalGroup(
            southPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(southPanelLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addGroup(southPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnBack, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnSave, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        javax.swing.GroupLayout mainPanelLayout = new javax.swing.GroupLayout(mainPanel);
        mainPanel.setLayout(mainPanelLayout);
        mainPanelLayout.setHorizontalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(topCard, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(scrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 1006, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addGap(73, 73, 73)
                .addComponent(southPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        mainPanelLayout.setVerticalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addComponent(topCard, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(scrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 321, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(southPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        getContentPane().add(mainPanel, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void cbOrdersActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbOrdersActionPerformed
        showSelectedOrderDetails();
    }//GEN-LAST:event_cbOrdersActionPerformed

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveActionPerformed
        int idx = cbOrders.getSelectedIndex();
        if (idx < 0) {
            JOptionPane.showMessageDialog(this, "No orders available.",
                    "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Order o = Main.allOrders.get(idx);
        String newStatus = "Pending";
        if (rbPreparing.isSelected()) newStatus = "Preparing";
        if (rbDelivered.isSelected()) newStatus = "Delivered";

        o.setStatus(newStatus);
        JOptionPane.showMessageDialog(this,
                "Order #" + o.getOrderId() + " updated to: " + newStatus,
                "Updated", JOptionPane.INFORMATION_MESSAGE);
        dispose();
        new AdminAllOrdersFrame().setVisible(true);
    }//GEN-LAST:event_btnSaveActionPerformed

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        dispose();
        new AdminDashboardFrame().setVisible(true);
    }//GEN-LAST:event_btnBackActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextArea areaDetails;
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnSave;
    private javax.swing.ButtonGroup buttonGroupStatus;
    private javax.swing.JComboBox<String> cbOrders;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JLabel lblSelect;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JPanel orderRow;
    private javax.swing.JRadioButton rbDelivered;
    private javax.swing.JRadioButton rbPending;
    private javax.swing.JRadioButton rbPreparing;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JPanel southPanel;
    private javax.swing.JPanel statusRow;
    private javax.swing.JPanel topCard;
    // End of variables declaration//GEN-END:variables
}
