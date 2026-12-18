package sugarcanejuicestore;

import java.awt.Color;
import javax.swing.JOptionPane;

public class PromoCodeFrame extends javax.swing.JFrame {

    public PromoCodeFrame() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        headerPanel = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        mainPanel = new javax.swing.JPanel();
        cardPanel = new javax.swing.JPanel();
        inputRow = new javax.swing.JPanel();
        lblCode = new javax.swing.JLabel();
        txtCode = new javax.swing.JTextField();
        lblActive = new javax.swing.JLabel();
        btnsRow = new javax.swing.JPanel();
        btnApply = new javax.swing.JButton();
        btnRemove = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Qasab Express - Apply Promo Code");

        headerPanel.setBackground(new java.awt.Color(27, 94, 58));
        headerPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 24, 16, 24));
        headerPanel.setLayout(new java.awt.GridLayout(1, 1, 0, 2));

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(255, 255, 255));
        lblTitle.setText("Promo Code & Discounts");
        headerPanel.add(lblTitle);

        mainPanel.setBackground(new java.awt.Color(255, 246, 229));
        mainPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(24, 36, 24, 36));
        mainPanel.setPreferredSize(new java.awt.Dimension(1050, 600));
        mainPanel.setLayout(new java.awt.BorderLayout());

        cardPanel.setBackground(new java.awt.Color(255, 255, 255));
        cardPanel.setBorder(javax.swing.BorderFactory.createCompoundBorder(new javax.swing.border.LineBorder(new java.awt.Color(214, 228, 214), 1, true), javax.swing.BorderFactory.createEmptyBorder(20, 24, 20, 24)));
        cardPanel.setLayout(new java.awt.GridLayout(3, 1, 0, 14));

        inputRow.setOpaque(false);

        lblCode.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblCode.setText("Enter Promo Code:");

        txtCode.setColumns(18);

        javax.swing.GroupLayout inputRowLayout = new javax.swing.GroupLayout(inputRow);
        inputRow.setLayout(inputRowLayout);
        inputRowLayout.setHorizontalGroup(
            inputRowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(inputRowLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblCode, javax.swing.GroupLayout.PREFERRED_SIZE, 167, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(60, 60, 60)
                .addComponent(txtCode, javax.swing.GroupLayout.PREFERRED_SIZE, 648, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        inputRowLayout.setVerticalGroup(
            inputRowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(inputRowLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addGroup(inputRowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCode, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCode, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(104, 104, 104))
        );

        cardPanel.add(inputRow);

        lblActive.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblActive.setForeground(new java.awt.Color(27, 94, 58));
        lblActive.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblActive.setText("Current Discount: 0.0%");
        cardPanel.add(lblActive);

        btnsRow.setOpaque(false);

        btnApply.setBackground(new java.awt.Color(38, 159, 154));
        btnApply.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnApply.setForeground(new java.awt.Color(255, 255, 255));
        btnApply.setText("Apply Code");
        btnApply.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnApplyActionPerformed(evt);
            }
        });

        btnRemove.setBackground(new java.awt.Color(114, 201, 196));
        btnRemove.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnRemove.setForeground(new java.awt.Color(255, 255, 255));
        btnRemove.setText("Remove Code");
        btnRemove.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRemoveActionPerformed(evt);
            }
        });

        btnBack.setBackground(new java.awt.Color(72, 189, 176));
        btnBack.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnBack.setForeground(new java.awt.Color(255, 255, 255));
        btnBack.setText("Back to Cart");
        btnBack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBackActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout btnsRowLayout = new javax.swing.GroupLayout(btnsRow);
        btnsRow.setLayout(btnsRowLayout);
        btnsRowLayout.setHorizontalGroup(
            btnsRowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnsRowLayout.createSequentialGroup()
                .addGap(107, 107, 107)
                .addComponent(btnApply, javax.swing.GroupLayout.DEFAULT_SIZE, 191, Short.MAX_VALUE)
                .addGap(55, 55, 55)
                .addComponent(btnRemove, javax.swing.GroupLayout.DEFAULT_SIZE, 214, Short.MAX_VALUE)
                .addGap(53, 53, 53)
                .addComponent(btnBack, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                .addGap(118, 118, 118))
        );
        btnsRowLayout.setVerticalGroup(
            btnsRowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnsRowLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(btnsRowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRemove, javax.swing.GroupLayout.DEFAULT_SIZE, 50, Short.MAX_VALUE)
                    .addComponent(btnApply, javax.swing.GroupLayout.DEFAULT_SIZE, 50, Short.MAX_VALUE)
                    .addComponent(btnBack, javax.swing.GroupLayout.DEFAULT_SIZE, 50, Short.MAX_VALUE))
                .addGap(75, 75, 75))
        );

        cardPanel.add(btnsRow);

        mainPanel.add(cardPanel, java.awt.BorderLayout.CENTER);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(headerPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 1050, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(mainPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 1050, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(headerPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(mainPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 520, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnApplyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnApplyActionPerformed
        String code = txtCode.getText().trim();
        PromoCode found = PromoCode.findPromo(code);
        if (found == null) {
            JOptionPane.showMessageDialog(this, "Invalid promo code!",
                    "Error", JOptionPane.ERROR_MESSAGE);
        } else if (!found.isActive()) {
            JOptionPane.showMessageDialog(this, "This promo code is currently inactive.",
                    "Expired", JOptionPane.WARNING_MESSAGE);
        } else {
            Main.activeDiscountPercent = found.getDiscountPercent();
            Main.activePromoCode = found.getCode();
            lblActive.setText("Current Discount: " + Main.activeDiscountPercent + "% (" + found.getCode() + ")");
            JOptionPane.showMessageDialog(this, "Promo applied: " + found.getDiscountPercent() + "% OFF!",
                    "Success", JOptionPane.INFORMATION_MESSAGE);
        }
    }//GEN-LAST:event_btnApplyActionPerformed

    private void btnRemoveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRemoveActionPerformed
        Main.activeDiscountPercent = 0.0;
        Main.activePromoCode = "";
        txtCode.setText("");
        lblActive.setText("Current Discount: 0.0%");
    }//GEN-LAST:event_btnRemoveActionPerformed

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        dispose();
        new CartFrame().setVisible(true);
    }//GEN-LAST:event_btnBackActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnApply;
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnRemove;
    private javax.swing.JPanel btnsRow;
    private javax.swing.JPanel cardPanel;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JPanel inputRow;
    private javax.swing.JLabel lblActive;
    private javax.swing.JLabel lblCode;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JTextField txtCode;
    // End of variables declaration//GEN-END:variables
}
