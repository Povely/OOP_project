package sugarcanejuicestore;

import java.awt.Color;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.border.LineBorder;

public class AllMenuFrame extends javax.swing.JFrame {

    private ArrayList<Product> shownList = new ArrayList<Product>();

    public AllMenuFrame() {
        initComponents();
        loadProducts("");
    }

    

    private void loadProducts(String query) {
        shownList.clear();
        String q = query.trim().toLowerCase();
        for (int i = 0; i < Main.menuProducts.size(); i++) {
            Product p = Main.menuProducts.get(i);
            if (q.equals("") || p.getName().toLowerCase().indexOf(q) >= 0) {
                shownList.add(p);
            }
        }
        String[] arr = new String[shownList.size()];
        for (int i = 0; i < shownList.size(); i++) {
            arr[i] = shownList.get(i).toString();
        }
        listProducts.setListData(arr);
        if (shownList.size() > 0) {
            listProducts.setSelectedIndex(0);
        } else {
            updatePreview(null);
        }
    }

    private void updatePreview(Product p) {
        if (p == null) {
         
            lblPreviewName.setText("No drink selected");
            txtPreviewDesc.setText("Try clearing the search box to see all fresh sugarcane drinks.");
            lblPreviewPrice.setText("");
            return;
        }
        lblPreviewImg.setIcon(Product.getProductIcon(p, 170, 170));
        lblPreviewName.setText(p.getName());
        txtPreviewDesc.setText(p.getDescription());
        lblPreviewPrice.setText(String.format("%.0f %s", p.getBasePrice(), Main.CURRENCY));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        headerPanel = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        lblSubtitle = new javax.swing.JLabel();
        mainPanel = new javax.swing.JPanel();
        topSearch = new javax.swing.JPanel();
        lblSearch = new javax.swing.JLabel();
        txtSearch = new javax.swing.JTextField();
        btnSearch = new javax.swing.JButton();
        btnShowAll = new javax.swing.JButton();
        scrollPane = new javax.swing.JScrollPane();
        listProducts = new javax.swing.JList<>();
        previewCard = new javax.swing.JPanel();
        lblPreviewImg = new javax.swing.JLabel();
        previewInfo = new javax.swing.JPanel();
        lblPreviewName = new javax.swing.JLabel();
        txtPreviewDesc = new javax.swing.JTextArea();
        lblPreviewPrice = new javax.swing.JLabel();
        southPanel = new javax.swing.JPanel();
        btnDetails = new javax.swing.JButton();
        btnCustomize = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Qasab Express - Menu");

        headerPanel.setBackground(new java.awt.Color(27, 94, 58));
        headerPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 24, 16, 24));
        headerPanel.setLayout(new java.awt.GridLayout(2, 1, 0, 2));

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(255, 255, 255));
        lblTitle.setText("Sugarcane Menu");
        headerPanel.add(lblTitle);

        lblSubtitle.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblSubtitle.setForeground(new java.awt.Color(209, 237, 216));
        lblSubtitle.setText("Search or select any drink to preview, inspect details, or customize");
        headerPanel.add(lblSubtitle);

        getContentPane().add(headerPanel, java.awt.BorderLayout.NORTH);

        mainPanel.setBackground(new java.awt.Color(255, 246, 229));
        mainPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 20, 16, 20));
        mainPanel.setPreferredSize(new java.awt.Dimension(1050, 600));

        topSearch.setBackground(new java.awt.Color(255, 255, 255));
        topSearch.setBorder(javax.swing.BorderFactory.createCompoundBorder(new javax.swing.border.LineBorder(new java.awt.Color(214, 228, 214), 1, true), javax.swing.BorderFactory.createEmptyBorder(8, 12, 8, 12)));
        topSearch.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 5));

        lblSearch.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblSearch.setText("Search Drink:");
        topSearch.add(lblSearch);

        txtSearch.setColumns(22);
        topSearch.add(txtSearch);

        btnSearch.setBackground(new java.awt.Color(72, 189, 176));
        btnSearch.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnSearch.setForeground(new java.awt.Color(255, 255, 255));
        btnSearch.setText("Search");
        btnSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSearchActionPerformed(evt);
            }
        });
        topSearch.add(btnSearch);

        btnShowAll.setBackground(new java.awt.Color(38, 159, 154));
        btnShowAll.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnShowAll.setForeground(new java.awt.Color(255, 255, 255));
        btnShowAll.setText("Show All");
        btnShowAll.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnShowAllActionPerformed(evt);
            }
        });
        topSearch.add(btnShowAll);

        listProducts.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        listProducts.addListSelectionListener(new javax.swing.event.ListSelectionListener() {
            public void valueChanged(javax.swing.event.ListSelectionEvent evt) {
                listProductsValueChanged(evt);
            }
        });
        scrollPane.setViewportView(listProducts);

        previewCard.setBackground(new java.awt.Color(255, 255, 255));
        previewCard.setBorder(javax.swing.BorderFactory.createCompoundBorder(new javax.swing.border.LineBorder(new java.awt.Color(214, 228, 214), 1, true), javax.swing.BorderFactory.createEmptyBorder(16, 16, 16, 16)));
        previewCard.setPreferredSize(new java.awt.Dimension(250, 360));
        previewCard.setLayout(new java.awt.BorderLayout(0, 12));

        lblPreviewImg.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblPreviewImg.setPreferredSize(new java.awt.Dimension(180, 180));
        previewCard.add(lblPreviewImg, java.awt.BorderLayout.NORTH);

        previewInfo.setOpaque(false);
        previewInfo.setLayout(new java.awt.BorderLayout(0, 6));

        lblPreviewName.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        lblPreviewName.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblPreviewName.setText("Select a drink");
        previewInfo.add(lblPreviewName, java.awt.BorderLayout.NORTH);

        txtPreviewDesc.setEditable(false);
        txtPreviewDesc.setColumns(16);
        txtPreviewDesc.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        txtPreviewDesc.setLineWrap(true);
        txtPreviewDesc.setOpaque(false);
        txtPreviewDesc.setRows(3);
        txtPreviewDesc.setWrapStyleWord(true);
        previewInfo.add(txtPreviewDesc, java.awt.BorderLayout.CENTER);

        lblPreviewPrice.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblPreviewPrice.setForeground(new java.awt.Color(27, 94, 58));
        lblPreviewPrice.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblPreviewPrice.setText("0 EGP");
        previewInfo.add(lblPreviewPrice, java.awt.BorderLayout.SOUTH);

        previewCard.add(previewInfo, java.awt.BorderLayout.CENTER);

        southPanel.setOpaque(false);

        btnDetails.setBackground(new java.awt.Color(38, 159, 154));
        btnDetails.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnDetails.setForeground(new java.awt.Color(255, 255, 255));
        btnDetails.setText("View Details");
        btnDetails.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDetailsActionPerformed(evt);
            }
        });

        btnCustomize.setBackground(new java.awt.Color(114, 201, 196));
        btnCustomize.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnCustomize.setForeground(new java.awt.Color(255, 255, 255));
        btnCustomize.setText("Customize & Add");
        btnCustomize.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCustomizeActionPerformed(evt);
            }
        });

        btnBack.setBackground(new java.awt.Color(72, 189, 176));
        btnBack.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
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
                .addGap(147, 147, 147)
                .addComponent(btnDetails, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(87, 87, 87)
                .addComponent(btnCustomize, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 86, Short.MAX_VALUE)
                .addComponent(btnBack, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        southPanelLayout.setVerticalGroup(
            southPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(southPanelLayout.createSequentialGroup()
                .addGap(4, 4, 4)
                .addGroup(southPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnDetails, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnCustomize, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(southPanelLayout.createSequentialGroup()
                        .addComponent(btnBack, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(0, 0, Short.MAX_VALUE))))
        );

        javax.swing.GroupLayout mainPanelLayout = new javax.swing.GroupLayout(mainPanel);
        mainPanel.setLayout(mainPanelLayout);
        mainPanelLayout.setHorizontalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(topSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 1010, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(scrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 732, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(previewCard, javax.swing.GroupLayout.PREFERRED_SIZE, 248, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addGap(93, 93, 93)
                        .addComponent(southPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        mainPanelLayout.setVerticalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addComponent(topSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(22, 22, 22)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(scrollPane)
                    .addComponent(previewCard, javax.swing.GroupLayout.DEFAULT_SIZE, 428, Short.MAX_VALUE))
                .addGap(22, 22, 22)
                .addComponent(southPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        getContentPane().add(mainPanel, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        loadProducts(txtSearch.getText());
    }//GEN-LAST:event_btnSearchActionPerformed

    private void btnShowAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnShowAllActionPerformed
        txtSearch.setText("");
        loadProducts("");
    }//GEN-LAST:event_btnShowAllActionPerformed

    private void listProductsValueChanged(javax.swing.event.ListSelectionEvent evt) {//GEN-FIRST:event_listProductsValueChanged
        if (!evt.getValueIsAdjusting()) {
            int idx = listProducts.getSelectedIndex();
            updatePreview((idx >= 0 && idx < shownList.size()) ? shownList.get(idx) : null);
        }
    }//GEN-LAST:event_listProductsValueChanged

    private void btnDetailsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDetailsActionPerformed
        openSelected(true);
    }//GEN-LAST:event_btnDetailsActionPerformed

    private void btnCustomizeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCustomizeActionPerformed
        openSelected(false);
    }//GEN-LAST:event_btnCustomizeActionPerformed

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        dispose();
        new CustomerHomeFrame().setVisible(true);
    }//GEN-LAST:event_btnBackActionPerformed

    private void openSelected(boolean details) {
        int idx = listProducts.getSelectedIndex();
        if (idx < 0) {
            JOptionPane.showMessageDialog(this, "Please select a drink first!",
                    "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Main.selectedProduct = shownList.get(idx);
        dispose();
        if (details) {
            new DrinkDetailsFrame().setVisible(true);
        } else {
            new CustomizeDrinkFrame().setVisible(true);
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnCustomize;
    private javax.swing.JButton btnDetails;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnShowAll;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JLabel lblPreviewImg;
    private javax.swing.JLabel lblPreviewName;
    private javax.swing.JLabel lblPreviewPrice;
    private javax.swing.JLabel lblSearch;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JList<String> listProducts;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JPanel previewCard;
    private javax.swing.JPanel previewInfo;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JPanel southPanel;
    private javax.swing.JPanel topSearch;
    private javax.swing.JTextArea txtPreviewDesc;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}
