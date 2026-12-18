package sugarcanejuicestore;

import java.awt.Color;

public class DrinkDetailsFrame extends javax.swing.JFrame {

    public DrinkDetailsFrame() {
        initComponents();
        Product p = Main.selectedProduct;
        if (p == null && Main.menuProducts.size() > 0) {
            p = Main.menuProducts.get(0);
            Main.selectedProduct = p;
        }

        if (p != null) {
            lblTitle.setText(p.getName());
            lblDrinkImg.setIcon(Product.getProductIcon(p, 200, 200));
            lblPriceBadge.setText(String.format("%.0f %s", p.getBasePrice(), Main.CURRENCY));
            txtDetails.setText(
                    "Product ID: #" + p.getId() + "\n"
                    + "Name: " + p.getName() + "\n"
                    + "Base Price: " + p.getBasePrice() + " EGP\n\n"
                    + "Description:\n" + p.getDescription() + "\n\n"
                    + "Summary: " + p.getSummary()
            );
            txtDetails.setCaretPosition(0);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        headerPanel = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        lblSubtitle = new javax.swing.JLabel();
        mainPanel = new javax.swing.JPanel();
        imageCard = new javax.swing.JPanel();
        lblDrinkImg = new javax.swing.JLabel();
        lblPriceBadge = new javax.swing.JLabel();
        scrollPane = new javax.swing.JScrollPane();
        txtDetails = new javax.swing.JTextArea();
        southPanel = new javax.swing.JPanel();
        btnCustomize = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Qasab Express - Drink Details");

        headerPanel.setBackground(new java.awt.Color(27, 94, 58));
        headerPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 24, 16, 24));
        headerPanel.setLayout(new java.awt.GridLayout(2, 1, 0, 2));

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(255, 255, 255));
        lblTitle.setText("Drink Details");
        headerPanel.add(lblTitle);

        lblSubtitle.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblSubtitle.setForeground(new java.awt.Color(209, 237, 216));
        lblSubtitle.setText("Product Details & Specifications");
        headerPanel.add(lblSubtitle);

        getContentPane().add(headerPanel, java.awt.BorderLayout.NORTH);

        mainPanel.setBackground(new java.awt.Color(255, 246, 229));
        mainPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 24, 20, 24));
        mainPanel.setPreferredSize(new java.awt.Dimension(1050, 600));

        imageCard.setBackground(new java.awt.Color(255, 255, 255));
        imageCard.setBorder(javax.swing.BorderFactory.createCompoundBorder(new javax.swing.border.LineBorder(new java.awt.Color(214, 228, 214), 1, true), javax.swing.BorderFactory.createEmptyBorder(16, 16, 16, 16)));
        imageCard.setPreferredSize(new java.awt.Dimension(250, 290));
        imageCard.setLayout(new java.awt.BorderLayout(0, 10));

        lblDrinkImg.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        imageCard.add(lblDrinkImg, java.awt.BorderLayout.CENTER);

        lblPriceBadge.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblPriceBadge.setForeground(new java.awt.Color(27, 94, 58));
        lblPriceBadge.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblPriceBadge.setText("0 EGP");
        imageCard.add(lblPriceBadge, java.awt.BorderLayout.SOUTH);

        txtDetails.setEditable(false);
        txtDetails.setColumns(20);
        txtDetails.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtDetails.setLineWrap(true);
        txtDetails.setRows(5);
        txtDetails.setWrapStyleWord(true);
        scrollPane.setViewportView(txtDetails);

        southPanel.setOpaque(false);

        btnCustomize.setBackground(new java.awt.Color(38, 159, 154));
        btnCustomize.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnCustomize.setForeground(new java.awt.Color(255, 255, 255));
        btnCustomize.setText("Customize & Add to Cart");
        btnCustomize.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCustomizeActionPerformed(evt);
            }
        });

        btnBack.setBackground(new java.awt.Color(72, 189, 176));
        btnBack.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnBack.setForeground(new java.awt.Color(255, 255, 255));
        btnBack.setText("Back to Menu");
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
                .addGap(169, 169, 169)
                .addComponent(btnCustomize, javax.swing.GroupLayout.PREFERRED_SIZE, 206, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 124, Short.MAX_VALUE)
                .addComponent(btnBack, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(42, 42, 42))
        );
        southPanelLayout.setVerticalGroup(
            southPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(southPanelLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addGroup(southPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCustomize, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBack, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(7, 7, 7))
        );

        javax.swing.GroupLayout mainPanelLayout = new javax.swing.GroupLayout(mainPanel);
        mainPanel.setLayout(mainPanelLayout);
        mainPanelLayout.setHorizontalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addComponent(imageCard, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(scrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 734, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addGap(98, 98, 98)
                .addComponent(southPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        mainPanelLayout.setVerticalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(imageCard, javax.swing.GroupLayout.PREFERRED_SIZE, 421, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(scrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 421, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14)
                .addComponent(southPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        getContentPane().add(mainPanel, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnCustomizeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCustomizeActionPerformed
        dispose();
        new CustomizeDrinkFrame().setVisible(true);
    }//GEN-LAST:event_btnCustomizeActionPerformed

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        dispose();
        new AllMenuFrame().setVisible(true);
    }//GEN-LAST:event_btnBackActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnCustomize;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JPanel imageCard;
    private javax.swing.JLabel lblDrinkImg;
    private javax.swing.JLabel lblPriceBadge;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JPanel southPanel;
    private javax.swing.JTextArea txtDetails;
    // End of variables declaration//GEN-END:variables
}
