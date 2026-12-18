package sugarcanejuicestore;

import java.awt.Color;
import javax.swing.JOptionPane;

public class AdminPromoFrame extends javax.swing.JFrame {

    public AdminPromoFrame() {
        initComponents();
       refreshPromos();
    }

    
      private void refreshPromos() {
        String[] arr = new String[Main.promoCodes.size()];
        for (int i = 0; i < Main.promoCodes.size(); i++) {
            arr[i] = Main.promoCodes.get(i).toString();
        }
        listPromos.setListData(arr);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        headerPanel = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        lblSubtitle = new javax.swing.JLabel();
        mainPanel = new javax.swing.JPanel();
        scrollPane = new javax.swing.JScrollPane();
        listPromos = new javax.swing.JList<>();
        southCard = new javax.swing.JPanel();
        addRow = new javax.swing.JPanel();
        lblCode = new javax.swing.JLabel();
        txtCode = new javax.swing.JTextField();
        lblPercent = new javax.swing.JLabel();
        txtPercent = new javax.swing.JTextField();
        btnAdd = new javax.swing.JButton();
        btnRow = new javax.swing.JPanel();
        btnToggle = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Qasab Express - Admin - Promo Codes");

        headerPanel.setBackground(new java.awt.Color(27, 94, 58));
        headerPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 24, 16, 24));
        headerPanel.setLayout(new java.awt.GridLayout(2, 1, 0, 2));

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(255, 255, 255));
        lblTitle.setText("Manage Promo Codes");
        headerPanel.add(lblTitle);

        lblSubtitle.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblSubtitle.setForeground(new java.awt.Color(209, 237, 216));
        lblSubtitle.setText("Create new discount codes or activate/deactivate existing ones");
        headerPanel.add(lblSubtitle);

        mainPanel.setBackground(new java.awt.Color(255, 246, 229));
        mainPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(18, 22, 18, 22));
        mainPanel.setPreferredSize(new java.awt.Dimension(1050, 600));

        listPromos.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        listPromos.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        scrollPane.setViewportView(listPromos);

        southCard.setBackground(new java.awt.Color(255, 255, 255));
        southCard.setBorder(javax.swing.BorderFactory.createCompoundBorder(new javax.swing.border.LineBorder(new java.awt.Color(214, 228, 214), 1, true), javax.swing.BorderFactory.createEmptyBorder(10, 14, 10, 14)));

        addRow.setOpaque(false);
        addRow.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 10, 3));

        lblCode.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblCode.setText("Code:");
        addRow.add(lblCode);

        txtCode.setColumns(10);
        addRow.add(txtCode);

        lblPercent.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblPercent.setText("Discount %:");
        addRow.add(lblPercent);

        txtPercent.setColumns(5);
        addRow.add(txtPercent);

        btnAdd.setBackground(new java.awt.Color(38, 159, 154));
        btnAdd.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnAdd.setForeground(new java.awt.Color(255, 255, 255));
        btnAdd.setText("Add Promo");
        btnAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddActionPerformed(evt);
            }
        });
        addRow.add(btnAdd);

        btnRow.setOpaque(false);

        btnToggle.setBackground(new java.awt.Color(114, 201, 196));
        btnToggle.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnToggle.setForeground(new java.awt.Color(255, 255, 255));
        btnToggle.setText("Toggle Active / Inactive");
        btnToggle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnToggleActionPerformed(evt);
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

        javax.swing.GroupLayout btnRowLayout = new javax.swing.GroupLayout(btnRow);
        btnRow.setLayout(btnRowLayout);
        btnRowLayout.setHorizontalGroup(
            btnRowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnRowLayout.createSequentialGroup()
                .addGap(258, 258, 258)
                .addComponent(btnToggle)
                .addGap(72, 72, 72)
                .addComponent(btnBack))
        );
        btnRowLayout.setVerticalGroup(
            btnRowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnRowLayout.createSequentialGroup()
                .addGap(3, 3, 3)
                .addGroup(btnRowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnBack)
                    .addComponent(btnToggle)))
        );

        javax.swing.GroupLayout southCardLayout = new javax.swing.GroupLayout(southCard);
        southCard.setLayout(southCardLayout);
        southCardLayout.setHorizontalGroup(
            southCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(addRow, javax.swing.GroupLayout.PREFERRED_SIZE, 976, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btnRow, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        southCardLayout.setVerticalGroup(
            southCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(southCardLayout.createSequentialGroup()
                .addComponent(addRow, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(btnRow, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        javax.swing.GroupLayout mainPanelLayout = new javax.swing.GroupLayout(mainPanel);
        mainPanel.setLayout(mainPanelLayout);
        mainPanelLayout.setHorizontalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(scrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 1006, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(southCard, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        mainPanelLayout.setVerticalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addComponent(scrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 366, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(southCard, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );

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
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 560, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        try {
            String code = txtCode.getText().trim().toUpperCase();
            double pct = Double.parseDouble(txtPercent.getText().trim());
            if (code.length() < 3 || pct <= 0 || pct > 90) {
                throw new IllegalArgumentException("Code >= 3 chars and Discount between 1 and 90.");
            }
            if (PromoCode.findPromo(code) != null) {
                throw new IllegalArgumentException("Promo code already exists!");
            }
            Main.promoCodes.add(new PromoCode(code, pct, true));
            txtCode.setText("");
            txtPercent.setText("");
            refreshPromos();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid number for discount %.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Error", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnToggleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnToggleActionPerformed
        int idx = listPromos.getSelectedIndex();
        if (idx < 0) {
            JOptionPane.showMessageDialog(this, "Select a promo code first.",
                    "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        PromoCode pc = Main.promoCodes.get(idx);
        pc.setActive(!pc.isActive());
        refreshPromos();
    }//GEN-LAST:event_btnToggleActionPerformed

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        dispose();
        new AdminDashboardFrame().setVisible(true);
    }//GEN-LAST:event_btnBackActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel addRow;
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnBack;
    private javax.swing.JPanel btnRow;
    private javax.swing.JButton btnToggle;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JLabel lblCode;
    private javax.swing.JLabel lblPercent;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JList<String> listPromos;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JPanel southCard;
    private javax.swing.JTextField txtCode;
    private javax.swing.JTextField txtPercent;
    // End of variables declaration//GEN-END:variables
}
