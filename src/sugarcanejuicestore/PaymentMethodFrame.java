package sugarcanejuicestore;

import java.awt.Color;
import javax.swing.JOptionPane;

public class PaymentMethodFrame extends javax.swing.JFrame {

    public PaymentMethodFrame() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroupPayment = new javax.swing.ButtonGroup();
        headerPanel = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        lblSubtitle = new javax.swing.JLabel();
        mainPanel = new javax.swing.JPanel();
        cardPanel = new javax.swing.JPanel();
        optionsGrid = new javax.swing.JPanel();
        rbCash = new javax.swing.JRadioButton();
        rbCard = new javax.swing.JRadioButton();
        rbWallet = new javax.swing.JRadioButton();
        lblRef = new javax.swing.JLabel();
        txtReference = new javax.swing.JTextField();
        southBtns = new javax.swing.JPanel();
        btnNext = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Qasab Express - Payment Method");

        headerPanel.setBackground(new java.awt.Color(27, 94, 58));
        headerPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 24, 16, 24));
        headerPanel.setLayout(new java.awt.GridLayout(2, 1, 0, 2));

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(255, 255, 255));
        lblTitle.setText("Choose Payment Method");
        headerPanel.add(lblTitle);

        lblSubtitle.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblSubtitle.setForeground(new java.awt.Color(209, 237, 216));
        lblSubtitle.setText("Select how you would like to pay for your order");
        headerPanel.add(lblSubtitle);

        getContentPane().add(headerPanel, java.awt.BorderLayout.NORTH);

        mainPanel.setBackground(new java.awt.Color(255, 246, 229));
        mainPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(22, 36, 22, 36));
        mainPanel.setPreferredSize(new java.awt.Dimension(1050, 600));
        mainPanel.setLayout(new java.awt.BorderLayout());

        cardPanel.setBackground(new java.awt.Color(255, 255, 255));
        cardPanel.setBorder(javax.swing.BorderFactory.createCompoundBorder(new javax.swing.border.LineBorder(new java.awt.Color(214, 228, 214), 1, true), javax.swing.BorderFactory.createEmptyBorder(20, 24, 20, 24)));

        optionsGrid.setOpaque(false);
        optionsGrid.setLayout(new java.awt.GridLayout(5, 1, 0, 8));

        buttonGroupPayment.add(rbCash);
        rbCash.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        rbCash.setSelected(true);
        rbCash.setText("Cash on Delivery");
        rbCash.setOpaque(false);
        optionsGrid.add(rbCash);

        buttonGroupPayment.add(rbCard);
        rbCard.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        rbCard.setText("Credit / Debit Card");
        rbCard.setOpaque(false);
        optionsGrid.add(rbCard);

        buttonGroupPayment.add(rbWallet);
        rbWallet.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        rbWallet.setText("Mobile Wallet (Vodafone Cash / InstaPay)");
        rbWallet.setOpaque(false);
        optionsGrid.add(rbWallet);

        lblRef.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblRef.setText("Card Last 4 Digits / Wallet Number (if not Cash):");
        optionsGrid.add(lblRef);
        optionsGrid.add(txtReference);

        southBtns.setOpaque(false);

        btnNext.setBackground(new java.awt.Color(38, 159, 154));
        btnNext.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnNext.setForeground(new java.awt.Color(255, 255, 255));
        btnNext.setText("Review Order");
        btnNext.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNextActionPerformed(evt);
            }
        });

        btnBack.setBackground(new java.awt.Color(72, 189, 176));
        btnBack.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnBack.setForeground(new java.awt.Color(255, 255, 255));
        btnBack.setText("Back");
        btnBack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBackActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout southBtnsLayout = new javax.swing.GroupLayout(southBtns);
        southBtns.setLayout(southBtnsLayout);
        southBtnsLayout.setHorizontalGroup(
            southBtnsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(southBtnsLayout.createSequentialGroup()
                .addGap(101, 101, 101)
                .addComponent(btnNext, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(110, 110, 110)
                .addComponent(btnBack, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(117, Short.MAX_VALUE))
        );
        southBtnsLayout.setVerticalGroup(
            southBtnsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(southBtnsLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addGroup(southBtnsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(southBtnsLayout.createSequentialGroup()
                        .addGap(2, 2, 2)
                        .addComponent(btnBack, javax.swing.GroupLayout.DEFAULT_SIZE, 39, Short.MAX_VALUE))
                    .addComponent(btnNext, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        javax.swing.GroupLayout cardPanelLayout = new javax.swing.GroupLayout(cardPanel);
        cardPanel.setLayout(cardPanelLayout);
        cardPanelLayout.setHorizontalGroup(
            cardPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(cardPanelLayout.createSequentialGroup()
                .addComponent(optionsGrid, javax.swing.GroupLayout.PREFERRED_SIZE, 928, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(cardPanelLayout.createSequentialGroup()
                .addGap(171, 171, 171)
                .addComponent(southBtns, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        cardPanelLayout.setVerticalGroup(
            cardPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(cardPanelLayout.createSequentialGroup()
                .addComponent(optionsGrid, javax.swing.GroupLayout.PREFERRED_SIZE, 378, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(southBtns, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        mainPanel.add(cardPanel, java.awt.BorderLayout.CENTER);

        getContentPane().add(mainPanel, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnNextActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNextActionPerformed
        if (rbCash.isSelected()) {
            Main.pendingPaymentMethod = "Cash on Delivery";
        } else {
            String ref = txtReference.getText().trim();
            boolean allDigits = ref.length() >= 4;
            for (int i = 0; i < ref.length(); i++) {
                if (!Character.isDigit(ref.charAt(i))) {
                    allDigits = false;
                }
            }
            if (!allDigits) {
                JOptionPane.showMessageDialog(this,
                        "Please enter valid digits (at least 4) for Card or Wallet number.",
                        "Payment Info", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (rbCard.isSelected()) {
                Main.pendingPaymentMethod = "Card (****" + ref + ")";
            } else {
                Main.pendingPaymentMethod = "Mobile Wallet (" + ref + ")";
            }
        }
        dispose();
        new OrderReviewFrame().setVisible(true);
    }//GEN-LAST:event_btnNextActionPerformed

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        dispose();
        new DeliveryAddressFrame().setVisible(true);
    }//GEN-LAST:event_btnBackActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnNext;
    private javax.swing.ButtonGroup buttonGroupPayment;
    private javax.swing.JPanel cardPanel;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JLabel lblRef;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JPanel optionsGrid;
    private javax.swing.JRadioButton rbCard;
    private javax.swing.JRadioButton rbCash;
    private javax.swing.JRadioButton rbWallet;
    private javax.swing.JPanel southBtns;
    private javax.swing.JTextField txtReference;
    // End of variables declaration//GEN-END:variables
}
