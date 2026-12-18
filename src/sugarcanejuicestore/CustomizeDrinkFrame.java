package sugarcanejuicestore;

import java.awt.Color;
import javax.swing.JOptionPane;

public class CustomizeDrinkFrame extends javax.swing.JFrame {

    public CustomizeDrinkFrame() {
        initComponents();
         Product p = Main.selectedProduct;
         if (p != null) {
            lblTitle.setText("Customize: " + p.getName());
            lblSubtitle.setText("Base Price: " + p.getBasePrice() + " EGP");
            lblDrinkImg.setIcon(Product.getProductIcon(p, 175, 175));
            lblDrinkName.setText(p.getName());
                       refreshLivePrice(false);
    }
    }

   

    private double computeUnitPrice() {
        double price = Main.selectedProduct.getBasePrice();
       
            if (rbMedium.isSelected()) {
                price += Main.MEDIUM_EXTRA;
            } else if (rbLarge.isSelected()) {
                price += Main.LARGE_EXTRA;
                    }
        if (cbMint.isSelected()) price += 3.0;
        if (cbLemon.isSelected()) price += 2.0;
        if (cbMilk.isSelected()) price += 6.0;
        if (cbIce.isSelected()) price += 1.0;
        return price;
    }

    private String getSelectedSizeText() {
             if (rbMedium.isSelected()) return "Medium";
        if (rbLarge.isSelected()) return "Large";
        return "Small";
    }

    private String getAddonsText() {
        String s = "";
        if (cbMint.isSelected()) s += "Mint ";
        if (cbLemon.isSelected()) s += "Lemon ";
        if (cbMilk.isSelected()) s += "Milk ";
        if (cbIce.isSelected()) s += "Ice ";
        if (s.trim().equals("")) {
            return "None";
        }
        return s.trim();
    }

    private boolean refreshLivePrice(boolean showDialogOnError) {
        try {
            int qty = Integer.parseInt(txtQty.getText().trim());
            if (qty <= 0) {
                throw new IllegalArgumentException("Quantity must be greater than 0.");
            }
            double unitPrice = computeUnitPrice();
            double total = unitPrice * qty;
            lblLivePrice.setText(String.format("Total: %.1f EGP (%.1f each)", total, unitPrice));
            return true;
        } catch (NumberFormatException ex) {
            if (showDialogOnError) {
                JOptionPane.showMessageDialog(this, "Please enter a valid whole number for quantity.",
                        "Number Error", JOptionPane.ERROR_MESSAGE);
            }
            return false;
        } catch (IllegalArgumentException ex) {
            if (showDialogOnError) {
                JOptionPane.showMessageDialog(this, ex.getMessage(),
                        "Invalid Quantity", JOptionPane.WARNING_MESSAGE);
            }
            return false;
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroupSize = new javax.swing.ButtonGroup();
        headerPanel = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        lblSubtitle = new javax.swing.JLabel();
        mainPanel = new javax.swing.JPanel();
        drinkCard = new javax.swing.JPanel();
        lblDrinkImg = new javax.swing.JLabel();
        lblDrinkName = new javax.swing.JLabel();
        lblLivePrice = new javax.swing.JLabel();
        optionsCard = new javax.swing.JPanel();
        sizeRow = new javax.swing.JPanel();
        lblSize = new javax.swing.JLabel();
        rbSmall = new javax.swing.JRadioButton();
        rbMedium = new javax.swing.JRadioButton();
        rbLarge = new javax.swing.JRadioButton();
        addonsPanel = new javax.swing.JPanel();
        cbMint = new javax.swing.JCheckBox();
        cbLemon = new javax.swing.JCheckBox();
        cbMilk = new javax.swing.JCheckBox();
        cbIce = new javax.swing.JCheckBox();
        sugarRow = new javax.swing.JPanel();
        lblSugarTitle = new javax.swing.JLabel();
        sliderSugar = new javax.swing.JSlider();
        lblSugarVal = new javax.swing.JLabel();
        qtyRow = new javax.swing.JPanel();
        lblQty = new javax.swing.JLabel();
        txtQty = new javax.swing.JTextField();
        btnPreview = new javax.swing.JButton();
        southPanel = new javax.swing.JPanel();
        btnAddCart = new javax.swing.JButton();
        btnGoCart = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Qasab Express - Customize Drink");

        headerPanel.setBackground(new java.awt.Color(27, 94, 58));
        headerPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 24, 16, 24));
        headerPanel.setLayout(new java.awt.GridLayout(2, 1, 0, 2));

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(255, 255, 255));
        lblTitle.setText("Customize Drink");
        headerPanel.add(lblTitle);

        lblSubtitle.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblSubtitle.setForeground(new java.awt.Color(209, 237, 216));
        lblSubtitle.setText("Pick size, add-ons, sweetness level, and quantity");
        headerPanel.add(lblSubtitle);

        mainPanel.setBackground(new java.awt.Color(255, 246, 229));
        mainPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(18, 22, 18, 22));
        mainPanel.setPreferredSize(new java.awt.Dimension(1050, 600));

        drinkCard.setBackground(new java.awt.Color(255, 255, 255));
        drinkCard.setBorder(javax.swing.BorderFactory.createCompoundBorder(new javax.swing.border.LineBorder(new java.awt.Color(214, 228, 214), 1, true), javax.swing.BorderFactory.createEmptyBorder(16, 16, 16, 16)));
        drinkCard.setPreferredSize(new java.awt.Dimension(240, 360));
        drinkCard.setLayout(new java.awt.BorderLayout(0, 10));

        lblDrinkImg.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblDrinkImg.setPreferredSize(new java.awt.Dimension(180, 180));
        drinkCard.add(lblDrinkImg, java.awt.BorderLayout.NORTH);

        lblDrinkName.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        lblDrinkName.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblDrinkName.setText("Drink Name");
        drinkCard.add(lblDrinkName, java.awt.BorderLayout.CENTER);

        lblLivePrice.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        lblLivePrice.setForeground(new java.awt.Color(27, 94, 58));
        lblLivePrice.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblLivePrice.setText("Estimated: 0 EGP");
        drinkCard.add(lblLivePrice, java.awt.BorderLayout.SOUTH);

        optionsCard.setBackground(new java.awt.Color(255, 255, 255));
        optionsCard.setBorder(javax.swing.BorderFactory.createCompoundBorder(new javax.swing.border.LineBorder(new java.awt.Color(214, 228, 214), 1, true), javax.swing.BorderFactory.createEmptyBorder(16, 20, 16, 20)));

        sizeRow.setOpaque(false);

        lblSize.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblSize.setText("Size:");

        buttonGroupSize.add(rbSmall);
        rbSmall.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        rbSmall.setSelected(true);
        rbSmall.setText("Small (+0)");
        rbSmall.setOpaque(false);
        rbSmall.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                optionChangedActionPerformed(evt);
            }
        });

        buttonGroupSize.add(rbMedium);
        rbMedium.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        rbMedium.setText("Medium (+5)");
        rbMedium.setOpaque(false);
        rbMedium.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                optionChangedActionPerformed(evt);
            }
        });

        buttonGroupSize.add(rbLarge);
        rbLarge.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        rbLarge.setText("Large (+10)");
        rbLarge.setOpaque(false);
        rbLarge.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                optionChangedActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout sizeRowLayout = new javax.swing.GroupLayout(sizeRow);
        sizeRow.setLayout(sizeRowLayout);
        sizeRowLayout.setHorizontalGroup(
            sizeRowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sizeRowLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblSize, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(rbSmall)
                .addGap(10, 10, 10)
                .addComponent(rbMedium)
                .addGap(10, 10, 10)
                .addComponent(rbLarge))
        );
        sizeRowLayout.setVerticalGroup(
            sizeRowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sizeRowLayout.createSequentialGroup()
                .addGap(3, 3, 3)
                .addGroup(sizeRowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(sizeRowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(rbSmall)
                        .addComponent(lblSize))
                    .addComponent(rbMedium)
                    .addComponent(rbLarge))
                .addGap(3, 3, 3))
        );

        addonsPanel.setOpaque(false);

        cbMint.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        cbMint.setText("Fresh Mint (+3 EGP)");
        cbMint.setOpaque(false);
        cbMint.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                optionChangedActionPerformed(evt);
            }
        });

        cbLemon.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        cbLemon.setText("Fresh Lemon (+2 EGP)");
        cbLemon.setOpaque(false);
        cbLemon.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                optionChangedActionPerformed(evt);
            }
        });

        cbMilk.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        cbMilk.setText("Fresh Milk (+6 EGP)");
        cbMilk.setOpaque(false);
        cbMilk.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                optionChangedActionPerformed(evt);
            }
        });

        cbIce.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        cbIce.setText("Extra Ice (+1 EGP)");
        cbIce.setOpaque(false);
        cbIce.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                optionChangedActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout addonsPanelLayout = new javax.swing.GroupLayout(addonsPanel);
        addonsPanel.setLayout(addonsPanelLayout);
        addonsPanelLayout.setHorizontalGroup(
            addonsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(addonsPanelLayout.createSequentialGroup()
                .addComponent(cbMint, javax.swing.GroupLayout.PREFERRED_SIZE, 370, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(cbLemon, javax.swing.GroupLayout.PREFERRED_SIZE, 370, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(addonsPanelLayout.createSequentialGroup()
                .addComponent(cbMilk, javax.swing.GroupLayout.PREFERRED_SIZE, 370, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(cbIce, javax.swing.GroupLayout.PREFERRED_SIZE, 370, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        addonsPanelLayout.setVerticalGroup(
            addonsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(addonsPanelLayout.createSequentialGroup()
                .addGroup(addonsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cbMint, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbLemon, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(addonsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cbMilk, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbIce, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        sugarRow.setOpaque(false);
        sugarRow.setLayout(new java.awt.BorderLayout(10, 0));

        lblSugarTitle.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblSugarTitle.setText("Sweetness / Ice:");
        sugarRow.add(lblSugarTitle, java.awt.BorderLayout.WEST);

        sliderSugar.setMajorTickSpacing(25);
        sliderSugar.setMinorTickSpacing(5);
        sliderSugar.setOpaque(false);
        sliderSugar.setPaintLabels(true);
        sliderSugar.setPaintTicks(true);
        sliderSugar.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                sliderSugarStateChanged(evt);
            }
        });
        sugarRow.add(sliderSugar, java.awt.BorderLayout.CENTER);

        lblSugarVal.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblSugarVal.setForeground(new java.awt.Color(27, 94, 58));
        lblSugarVal.setText("50%");
        sugarRow.add(lblSugarVal, java.awt.BorderLayout.EAST);

        qtyRow.setOpaque(false);

        lblQty.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblQty.setText("Quantity:");

        txtQty.setColumns(6);
        txtQty.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        txtQty.setText("1");

        btnPreview.setBackground(new java.awt.Color(72, 189, 176));
        btnPreview.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnPreview.setForeground(new java.awt.Color(255, 255, 255));
        btnPreview.setText("Calculate Price");
        btnPreview.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPreviewActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout qtyRowLayout = new javax.swing.GroupLayout(qtyRow);
        qtyRow.setLayout(qtyRowLayout);
        qtyRowLayout.setHorizontalGroup(
            qtyRowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(qtyRowLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(lblQty)
                .addGap(10, 10, 10)
                .addComponent(txtQty, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnPreview)
                .addContainerGap())
        );
        qtyRowLayout.setVerticalGroup(
            qtyRowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(qtyRowLayout.createSequentialGroup()
                .addGroup(qtyRowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(qtyRowLayout.createSequentialGroup()
                        .addGroup(qtyRowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(qtyRowLayout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(lblQty))
                            .addGroup(qtyRowLayout.createSequentialGroup()
                                .addGap(9, 9, 9)
                                .addComponent(txtQty, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(qtyRowLayout.createSequentialGroup()
                        .addGap(7, 7, 7)
                        .addComponent(btnPreview, javax.swing.GroupLayout.PREFERRED_SIZE, 32, Short.MAX_VALUE)))
                .addContainerGap())
        );

        javax.swing.GroupLayout optionsCardLayout = new javax.swing.GroupLayout(optionsCard);
        optionsCard.setLayout(optionsCardLayout);
        optionsCardLayout.setHorizontalGroup(
            optionsCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(sizeRow, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(addonsPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(sugarRow, javax.swing.GroupLayout.PREFERRED_SIZE, 748, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(qtyRow, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        optionsCardLayout.setVerticalGroup(
            optionsCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(optionsCardLayout.createSequentialGroup()
                .addGap(1, 1, 1)
                .addComponent(sizeRow, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(addonsPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(sugarRow, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(qtyRow, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        southPanel.setOpaque(false);

        btnAddCart.setBackground(new java.awt.Color(38, 159, 154));
        btnAddCart.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnAddCart.setForeground(new java.awt.Color(255, 255, 255));
        btnAddCart.setText("Add to Cart");
        btnAddCart.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddCartActionPerformed(evt);
            }
        });

        btnGoCart.setBackground(new java.awt.Color(114, 201, 196));
        btnGoCart.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnGoCart.setForeground(new java.awt.Color(255, 255, 255));
        btnGoCart.setText("Go to Cart");
        btnGoCart.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGoCartActionPerformed(evt);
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

        javax.swing.GroupLayout southPanelLayout = new javax.swing.GroupLayout(southPanel);
        southPanel.setLayout(southPanelLayout);
        southPanelLayout.setHorizontalGroup(
            southPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(southPanelLayout.createSequentialGroup()
                .addGap(287, 287, 287)
                .addComponent(btnAddCart, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(49, 49, 49)
                .addComponent(btnGoCart)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 55, Short.MAX_VALUE)
                .addComponent(btnBack, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        southPanelLayout.setVerticalGroup(
            southPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(southPanelLayout.createSequentialGroup()
                .addGap(4, 4, 4)
                .addGroup(southPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGoCart, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAddCart, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBack, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(5, 5, 5))
        );

        javax.swing.GroupLayout mainPanelLayout = new javax.swing.GroupLayout(mainPanel);
        mainPanel.setLayout(mainPanelLayout);
        mainPanelLayout.setHorizontalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addComponent(drinkCard, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(optionsCard, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addGap(69, 69, 69)
                        .addComponent(southPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        mainPanelLayout.setVerticalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(drinkCard, javax.swing.GroupLayout.PREFERRED_SIZE, 546, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addGap(58, 58, 58)
                        .addComponent(optionsCard, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(12, 12, 12)
                .addComponent(southPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(headerPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 1092, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(mainPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 1092, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(headerPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(mainPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 629, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void sliderSugarStateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_sliderSugarStateChanged
        lblSugarVal.setText(sliderSugar.getValue() + "%");
    }//GEN-LAST:event_sliderSugarStateChanged

    private void optionChangedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_optionChangedActionPerformed
        refreshLivePrice(false);
    }//GEN-LAST:event_optionChangedActionPerformed

    private void btnPreviewActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPreviewActionPerformed
        refreshLivePrice(true);
    }//GEN-LAST:event_btnPreviewActionPerformed

    private void btnAddCartActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddCartActionPerformed
        if (!refreshLivePrice(true)) {
            return;
        }
        int qty = Integer.parseInt(txtQty.getText().trim());
        double unitPrice = computeUnitPrice();
        CartItem item = new CartItem(
                Main.selectedProduct,
                getSelectedSizeText(),
                getAddonsText(),
                sliderSugar.getValue(),
                qty,
                unitPrice
        );
        Main.currentCart.add(item);
        JOptionPane.showMessageDialog(this,
                "Added to Cart:\n" + item.getSummary(),
                "Added", JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_btnAddCartActionPerformed

    private void btnGoCartActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGoCartActionPerformed
        dispose();
        new CartFrame().setVisible(true);
    }//GEN-LAST:event_btnGoCartActionPerformed

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        dispose();
        new AllMenuFrame().setVisible(true);
    }//GEN-LAST:event_btnBackActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel addonsPanel;
    private javax.swing.JButton btnAddCart;
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnGoCart;
    private javax.swing.JButton btnPreview;
    private javax.swing.ButtonGroup buttonGroupSize;
    private javax.swing.JCheckBox cbIce;
    private javax.swing.JCheckBox cbLemon;
    private javax.swing.JCheckBox cbMilk;
    private javax.swing.JCheckBox cbMint;
    private javax.swing.JPanel drinkCard;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JLabel lblDrinkImg;
    private javax.swing.JLabel lblDrinkName;
    private javax.swing.JLabel lblLivePrice;
    private javax.swing.JLabel lblQty;
    private javax.swing.JLabel lblSize;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JLabel lblSugarTitle;
    private javax.swing.JLabel lblSugarVal;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JPanel optionsCard;
    private javax.swing.JPanel qtyRow;
    private javax.swing.JRadioButton rbLarge;
    private javax.swing.JRadioButton rbMedium;
    private javax.swing.JRadioButton rbSmall;
    private javax.swing.JPanel sizeRow;
    private javax.swing.JSlider sliderSugar;
    private javax.swing.JPanel southPanel;
    private javax.swing.JPanel sugarRow;
    private javax.swing.JTextField txtQty;
    // End of variables declaration//GEN-END:variables
}
