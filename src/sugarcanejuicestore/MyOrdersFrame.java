package sugarcanejuicestore;

import java.awt.Color;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class MyOrdersFrame extends javax.swing.JFrame {

    private final ArrayList<Order> myOrders = new ArrayList<>();

    public MyOrdersFrame() {
        initComponents();
        loadOrderHistory();
    }

    private void loadOrderHistory() {
        myOrders.clear();
        String username = (Main.currentUser != null) ? Main.currentUser.getUsername() : "";
        for (int i = Main.allOrders.size() - 1; i >= 0; i--) {
            Order o = Main.allOrders.get(i);
            if (!username.isEmpty() && o.getCustomerUsername().equalsIgnoreCase(username)) {
                myOrders.add(o);
            }
        }

        if (myOrders.isEmpty()) {
            listOrders.setListData(new String[]{"No order history found yet."});
            btnTrack.setEnabled(false);
            areaDetails.setText("You haven't placed any orders yet.\nVisit the Menu to place your first order!");
            return;
        }

        String[] arr = new String[myOrders.size()];
        for (int i = 0; i < myOrders.size(); i++) {
            Order o = myOrders.get(i);
            arr[i] = "Order #" + o.getOrderId()
                    + " | Total: " + o.getTotalPrice() + " EGP"
                    + " | Status: " + o.getStatus();
        }
        listOrders.setListData(arr);
        btnTrack.setEnabled(true);
        listOrders.setSelectedIndex(0);
    }

    private void showOrderDetails(Order o) {
        if (o == null) {
            areaDetails.setText("");
            return;
        }
        areaDetails.setText(
                "Order ID: #" + o.getOrderId() + "\n"
                + "Customer: " + o.getCustomerUsername() + "\n"
                + "Status: " + o.getStatus() + "\n"
                + "Payment Method: " + o.getPaymentMethod() + "\n"
                + "Delivery Address: " + o.getDeliveryAddress() + "\n"
                + "Subtotal: " + o.getSubtotal() + " EGP\n"
                + "Discount: " + o.getDiscountPercent() + "%\n"
                + "Final Total: " + o.getTotalPrice() + " EGP\n\n"
                + "Items:\n" + o.getItemsDetails()
        );
        areaDetails.setCaretPosition(0);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        headerPanel = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        lblSubtitle = new javax.swing.JLabel();
        mainPanel = new javax.swing.JPanel();
        scrollPane = new javax.swing.JScrollPane();
        listOrders = new javax.swing.JList<>();
        detailsScrollPane = new javax.swing.JScrollPane();
        areaDetails = new javax.swing.JTextArea();
        southPanel = new javax.swing.JPanel();
        btnTrack = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Qasab Express - My Order History");

        headerPanel.setBackground(new java.awt.Color(27, 94, 58));
        headerPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 24, 16, 24));
        headerPanel.setLayout(new java.awt.GridLayout(2, 1, 0, 2));

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(255, 255, 255));
        lblTitle.setText("My Order History");
        headerPanel.add(lblTitle);

        lblSubtitle.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblSubtitle.setForeground(new java.awt.Color(209, 237, 216));
        lblSubtitle.setText("View your order history and select an order to track its live status");
        headerPanel.add(lblSubtitle);

        getContentPane().add(headerPanel, java.awt.BorderLayout.NORTH);

        mainPanel.setBackground(new java.awt.Color(255, 246, 229));
        mainPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(18, 22, 18, 22));
        mainPanel.setPreferredSize(new java.awt.Dimension(1050, 600));

        listOrders.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        listOrders.addListSelectionListener(new javax.swing.event.ListSelectionListener() {
            public void valueChanged(javax.swing.event.ListSelectionEvent evt) {
                listOrdersValueChanged(evt);
            }
        });
        scrollPane.setViewportView(listOrders);

        areaDetails.setEditable(false);
        areaDetails.setColumns(20);
        areaDetails.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        areaDetails.setLineWrap(true);
        areaDetails.setRows(5);
        areaDetails.setWrapStyleWord(true);
        detailsScrollPane.setViewportView(areaDetails);

        southPanel.setOpaque(false);

        btnTrack.setBackground(new java.awt.Color(38, 159, 154));
        btnTrack.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnTrack.setForeground(new java.awt.Color(255, 255, 255));
        btnTrack.setText("Track Selected Order");
        btnTrack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTrackActionPerformed(evt);
            }
        });

        btnBack.setBackground(new java.awt.Color(72, 189, 176));
        btnBack.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnBack.setForeground(new java.awt.Color(255, 255, 255));
        btnBack.setText("Back to Home");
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
                .addGap(229, 229, 229)
                .addComponent(btnTrack, javax.swing.GroupLayout.PREFERRED_SIZE, 177, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(115, 115, 115)
                .addComponent(btnBack, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        southPanelLayout.setVerticalGroup(
            southPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(southPanelLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addGroup(southPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnBack, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnTrack, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(5, 5, 5))
        );

        javax.swing.GroupLayout mainPanelLayout = new javax.swing.GroupLayout(mainPanel);
        mainPanel.setLayout(mainPanelLayout);
        mainPanelLayout.setHorizontalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addComponent(scrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 540, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(detailsScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 448, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addGap(67, 67, 67)
                        .addComponent(southPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(0, 0, Short.MAX_VALUE))
        );
        mainPanelLayout.setVerticalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(scrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 425, Short.MAX_VALUE)
                    .addComponent(detailsScrollPane))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(southPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        getContentPane().add(mainPanel, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void listOrdersValueChanged(javax.swing.event.ListSelectionEvent evt) {//GEN-FIRST:event_listOrdersValueChanged
        if (!evt.getValueIsAdjusting()) {
            int idx = listOrders.getSelectedIndex();
            showOrderDetails((idx >= 0 && idx < myOrders.size()) ? myOrders.get(idx) : null);
        }
    }//GEN-LAST:event_listOrdersValueChanged

    private void btnTrackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTrackActionPerformed
        int idx = listOrders.getSelectedIndex();
        if (myOrders.isEmpty() || idx < 0 || idx >= myOrders.size()) {
            JOptionPane.showMessageDialog(this, "Please select an order first.",
                    "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Main.selectedOrder = myOrders.get(idx);
        dispose();
        new OrderTrackingFrame().setVisible(true);
    }//GEN-LAST:event_btnTrackActionPerformed

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        dispose();
        new CustomerHomeFrame().setVisible(true);
    }//GEN-LAST:event_btnBackActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextArea areaDetails;
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnTrack;
    private javax.swing.JScrollPane detailsScrollPane;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JList<String> listOrders;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JPanel southPanel;
    // End of variables declaration//GEN-END:variables
}
