package sugarcanejuicestore;

import java.awt.Color;
import javax.swing.JOptionPane;

public class FeedbackFrame extends javax.swing.JFrame {

    public FeedbackFrame() {
        initComponents();
        
    }



    private void loadFeedbacks() {
        txtExisting.setText("Recent Customer Reviews:\n----------------------------------------\n");
        for (int i = 0; i < Main.feedbacks.size(); i++) {
            txtExisting.append(Main.feedbacks.get(i).toString() + "\n");
        }
        txtExisting.setCaretPosition(0);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        headerPanel = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        lblSubtitle = new javax.swing.JLabel();
        mainPanel = new javax.swing.JPanel();
        topCard = new javax.swing.JPanel();
        fieldsGrid = new javax.swing.JPanel();
        lblDrink = new javax.swing.JLabel();
        cbDrinks = new javax.swing.JComboBox<>();
        lblRate = new javax.swing.JLabel();
        sliderRate = new javax.swing.JSlider();
        lblComment = new javax.swing.JLabel();
        scrollComment = new javax.swing.JScrollPane();
        txtComment = new javax.swing.JTextArea();
        btnRow = new javax.swing.JPanel();
        btnSubmit = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();
        scrollExisting = new javax.swing.JScrollPane();
        txtExisting = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Qasab Express - Customer Feedback");

        headerPanel.setBackground(new java.awt.Color(27, 94, 58));
        headerPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 24, 16, 24));
        headerPanel.setLayout(new java.awt.GridLayout(2, 1, 0, 2));

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(255, 255, 255));
        lblTitle.setText("Rate Our Sugarcane Drinks");
        headerPanel.add(lblTitle);

        lblSubtitle.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblSubtitle.setForeground(new java.awt.Color(209, 237, 216));
        lblSubtitle.setText("Share your review so our team can serve you better");
        headerPanel.add(lblSubtitle);

        mainPanel.setBackground(new java.awt.Color(255, 246, 229));
        mainPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(18, 24, 18, 24));
        mainPanel.setPreferredSize(new java.awt.Dimension(1050, 600));
        mainPanel.setLayout(new java.awt.BorderLayout(0, 14));

        topCard.setBackground(new java.awt.Color(255, 255, 255));
        topCard.setBorder(javax.swing.BorderFactory.createCompoundBorder(new javax.swing.border.LineBorder(new java.awt.Color(214, 228, 214), 1, true), javax.swing.BorderFactory.createEmptyBorder(14, 18, 14, 18)));

        fieldsGrid.setOpaque(false);
        fieldsGrid.setLayout(new java.awt.GridLayout(3, 2, 12, 10));

        lblDrink.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblDrink.setText("Select Drink:");
        fieldsGrid.add(lblDrink);
        fieldsGrid.add(cbDrinks);

        lblRate.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblRate.setText("Rating (1-5):");
        fieldsGrid.add(lblRate);

        sliderRate.setMajorTickSpacing(1);
        sliderRate.setMaximum(5);
        sliderRate.setMinimum(1);
        sliderRate.setOpaque(false);
        sliderRate.setPaintLabels(true);
        sliderRate.setPaintTicks(true);
        fieldsGrid.add(sliderRate);

        lblComment.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblComment.setText("Comment:");
        fieldsGrid.add(lblComment);

        txtComment.setColumns(20);
        txtComment.setLineWrap(true);
        txtComment.setRows(2);
        txtComment.setWrapStyleWord(true);
        scrollComment.setViewportView(txtComment);

        fieldsGrid.add(scrollComment);

        btnRow.setOpaque(false);

        btnSubmit.setBackground(new java.awt.Color(38, 159, 154));
        btnSubmit.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnSubmit.setForeground(new java.awt.Color(255, 255, 255));
        btnSubmit.setText("Submit Feedback");
        btnSubmit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSubmitActionPerformed(evt);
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

        javax.swing.GroupLayout btnRowLayout = new javax.swing.GroupLayout(btnRow);
        btnRow.setLayout(btnRowLayout);
        btnRowLayout.setHorizontalGroup(
            btnRowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnRowLayout.createSequentialGroup()
                .addGap(98, 98, 98)
                .addComponent(btnSubmit, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(226, 226, 226)
                .addComponent(btnBack, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        btnRowLayout.setVerticalGroup(
            btnRowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(btnRowLayout.createSequentialGroup()
                .addGap(2, 2, 2)
                .addGroup(btnRowLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnBack, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnSubmit, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        javax.swing.GroupLayout topCardLayout = new javax.swing.GroupLayout(topCard);
        topCard.setLayout(topCardLayout);
        topCardLayout.setHorizontalGroup(
            topCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(fieldsGrid, javax.swing.GroupLayout.PREFERRED_SIZE, 964, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGroup(topCardLayout.createSequentialGroup()
                .addGap(100, 100, 100)
                .addComponent(btnRow, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        topCardLayout.setVerticalGroup(
            topCardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(topCardLayout.createSequentialGroup()
                .addComponent(fieldsGrid, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 25, Short.MAX_VALUE)
                .addComponent(btnRow, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        mainPanel.add(topCard, java.awt.BorderLayout.NORTH);

        txtExisting.setEditable(false);
        txtExisting.setColumns(20);
        txtExisting.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtExisting.setRows(5);
        scrollExisting.setViewportView(txtExisting);

        mainPanel.add(scrollExisting, java.awt.BorderLayout.CENTER);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(headerPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(headerPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 495, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnSubmitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSubmitActionPerformed
        String drink = (String) cbDrinks.getSelectedItem();
        String comment = txtComment.getText().trim();
        if (comment.equals("")) {
            JOptionPane.showMessageDialog(this, "Please write a short comment first.",
                    "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String uname = (Main.currentUser != null) ? Main.currentUser.getUsername() : "guest";
        Main.feedbacks.add(new FeedbackItem(uname, drink, sliderRate.getValue(), comment));
        txtComment.setText("");
        loadFeedbacks();
        JOptionPane.showMessageDialog(this, "Thank you for your feedback!",
                "Submitted", JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_btnSubmitActionPerformed

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        dispose();
        new CustomerHomeFrame().setVisible(true);
    }//GEN-LAST:event_btnBackActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JPanel btnRow;
    private javax.swing.JButton btnSubmit;
    private javax.swing.JComboBox<String> cbDrinks;
    private javax.swing.JPanel fieldsGrid;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JLabel lblComment;
    private javax.swing.JLabel lblDrink;
    private javax.swing.JLabel lblRate;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JScrollPane scrollComment;
    private javax.swing.JScrollPane scrollExisting;
    private javax.swing.JSlider sliderRate;
    private javax.swing.JPanel topCard;
    private javax.swing.JTextArea txtComment;
    private javax.swing.JTextArea txtExisting;
    // End of variables declaration//GEN-END:variables
}
