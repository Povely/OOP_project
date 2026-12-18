package sugarcanejuicestore;

import javax.swing.JOptionPane;


public class CartFrame extends javax.swing.JFrame {

    public CartFrame() {
        initComponents();
         refreshCart();
    }

 

    private void refreshCart() {
        String[] arr = new String[Main.currentCart.size()];
        for (int i = 0; i < Main.currentCart.size(); i++) {
            arr[i] = (i + 1) + ") " + Main.currentCart.get(i).getSummary();
        }
        listCart.setListData(arr);

        String promoTxt = (Main.activeDiscountPercent > 0)
                ? " | Promo (" + Main.activePromoCode + "): -" + Main.activeDiscountPercent + "%"
                : "";
        lblSummary.setText("Subtotal: " + CartItem.getCartSubtotal() + " EGP" + promoTxt
                + " | Final Total: " + CartItem.getCartFinalTotal() + " EGP");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        headerPanel = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        lblSubtitle = new javax.swing.JLabel();
        mainPanel = new javax.swing.JPanel();
        scrollPane = new javax.swing.JScrollPane();
        listCart = new javax.swing.JList<>();
        southCard = new javax.swing.JPanel();
        lblSummary = new javax.swing.JLabel();
        btnsRow = new javax.swing.JPanel();
        Remove = new javax.swing.JButton();
        Clear = new javax.swing.JButton();
        Promo = new javax.swing.JButton();
        Checkout = new javax.swing.JButton();
        Shop = new javax.swing.JButton();
        Back = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Qasab Express - Shopping Cart");

        headerPanel.setBackground(new java.awt.Color(27, 94, 58));
        headerPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 24, 16, 24));
        headerPanel.setLayout(new java.awt.GridLayout(2, 1, 0, 2));

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(255, 255, 255));
        lblTitle.setText("Your Shopping Cart");
        headerPanel.add(lblTitle);

        lblSubtitle.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblSubtitle.setForeground(new java.awt.Color(209, 237, 216));
        lblSubtitle.setText("Review items, apply a promo code, or proceed to delivery");
        headerPanel.add(lblSubtitle);

        mainPanel.setBackground(new java.awt.Color(255, 246, 229));
        mainPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(18, 22, 18, 22));

        scrollPane.setName(""); // NOI18N

        listCart.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        listCart.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        listCart.setAutoscrolls(false);
        listCart.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        scrollPane.setViewportView(listCart);

        southCard.setBackground(new java.awt.Color(255, 255, 255));
        southCard.setBorder(javax.swing.BorderFactory.createCompoundBorder(new javax.swing.border.LineBorder(new java.awt.Color(214, 228, 214), 1, true), javax.swing.BorderFactory.createEmptyBorder(12, 16, 12, 16)));

        lblSummary.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblSummary.setForeground(new java.awt.Color(27, 94, 58));
        lblSummary.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSummary.setText("Subtotal: 0 EGP | Final Total: 0 EGP");

        btnsRow.setOpaque(false);
        btnsRow.setLayout(new java.awt.GridLayout(1, 0, 5, 0));

        Remove.setBackground(new java.awt.Color(0, 153, 153));
        Remove.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        Remove.setForeground(new java.awt.Color(255, 255, 255));
        Remove.setText("Remove Selected");
        Remove.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RemoveActionPerformed(evt);
            }
        });
        btnsRow.add(Remove);

        Clear.setBackground(new java.awt.Color(0, 153, 153));
        Clear.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        Clear.setForeground(new java.awt.Color(255, 255, 255));
        Clear.setText("Clear Cart");
        Clear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ClearActionPerformed(evt);
            }
        });
        btnsRow.add(Clear);

        Promo.setBackground(new java.awt.Color(0, 153, 153));
        Promo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        Promo.setForeground(new java.awt.Color(255, 255, 255));
        Promo.setText("Promo Code");
        Promo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PromoActionPerformed(evt);
            }
        });
        btnsRow.add(Promo);

        Checkout.setBackground(new java.awt.Color(38, 159, 154));
        Checkout.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        Checkout.setForeground(new java.awt.Color(255, 255, 255));
        Checkout.setText("Checkout");
        Checkout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CheckoutActionPerformed(evt);
            }
        });
        btnsRow.add(Checkout);

        Shop.setBackground(new java.awt.Color(0, 153, 153));
        Shop.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        Shop.setForeground(new java.awt.Color(255, 255, 255));
        Shop.setText("Add More Drinks");
        Shop.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ShopActionPerformed(evt);
            }
        });
        btnsRow.add(Shop);

        Back.setBackground(new java.awt.Color(0, 153, 153));
        Back.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        Back.setForeground(new java.awt.Color(255, 255, 255));
        Back.setText("Home");
        Back.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BackActionPerformed(evt);
            }
        });
        btnsRow.add(Back);

        javax.swing.GroupLayout southCardLayout = new javax.swing.GroupLayout(southCard);
        southCard.setLayout(southCardLayout);
        southCardLayout.setHorizontalGroup(
            southCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(southCardLayout.createSequentialGroup()
                .addComponent(lblSummary, javax.swing.GroupLayout.PREFERRED_SIZE, 1048, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(southCardLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnsRow, javax.swing.GroupLayout.DEFAULT_SIZE, 1075, Short.MAX_VALUE)
                .addContainerGap())
        );
        southCardLayout.setVerticalGroup(
            southCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(southCardLayout.createSequentialGroup()
                .addComponent(lblSummary, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 11, Short.MAX_VALUE)
                .addComponent(btnsRow, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout mainPanelLayout = new javax.swing.GroupLayout(mainPanel);
        mainPanel.setLayout(mainPanelLayout);
        mainPanelLayout.setHorizontalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(southCard, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(scrollPane)
        );
        mainPanelLayout.setVerticalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addComponent(scrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 381, Short.MAX_VALUE)
                .addGap(14, 14, 14)
                .addComponent(southCard, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(headerPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(mainPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(headerPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void RemoveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RemoveActionPerformed
        int idx = listCart.getSelectedIndex();
        if (idx < 0) {
            JOptionPane.showMessageDialog(this, "Select an item to remove.",
                    "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Main.currentCart.remove(idx);
        refreshCart();
    }//GEN-LAST:event_RemoveActionPerformed

    private void ClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ClearActionPerformed
        Main.clearSessionCart();
        refreshCart();
    }//GEN-LAST:event_ClearActionPerformed

    private void PromoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PromoActionPerformed
        dispose();
        new PromoCodeFrame().setVisible(true);
    }//GEN-LAST:event_PromoActionPerformed

    private void CheckoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CheckoutActionPerformed
        if (Main.currentCart.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Your cart is empty! Add some sugarcane juice first.",
                    "Empty Cart", JOptionPane.WARNING_MESSAGE);
            return;
        }
        dispose();
        new DeliveryAddressFrame().setVisible(true);
    }//GEN-LAST:event_CheckoutActionPerformed

    private void ShopActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ShopActionPerformed
        dispose();
        new AllMenuFrame().setVisible(true);
    }//GEN-LAST:event_ShopActionPerformed

    private void BackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BackActionPerformed
        dispose();
        new CustomerHomeFrame().setVisible(true);
    }//GEN-LAST:event_BackActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Back;
    private javax.swing.JButton Checkout;
    private javax.swing.JButton Clear;
    private javax.swing.JButton Promo;
    private javax.swing.JButton Remove;
    private javax.swing.JButton Shop;
    private javax.swing.JPanel btnsRow;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JLabel lblSummary;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JList<String> listCart;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JPanel southCard;
    // End of variables declaration//GEN-END:variables
}
