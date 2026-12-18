package sugarcanejuicestore;

import javax.swing.JOptionPane;

public class EditProfileFrame extends javax.swing.JFrame {

    public EditProfileFrame() {
        initComponents();
        if (Main.currentUser instanceof Customer) {
            Customer c = (Customer) Main.currentUser;
            txtPhone.setText(c.getPhone());
            txtAddress.setText(c.getAddress());
            txtPass.setText(c.getPassword());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        lblPhone = new javax.swing.JLabel();
        txtPhone = new javax.swing.JTextField();
        lblAddress = new javax.swing.JLabel();
        txtAddress = new javax.swing.JTextField();
        lblPass = new javax.swing.JLabel();
        txtPass = new javax.swing.JPasswordField();
        btnSave = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Qasab Express - Edit Profile");

        mainPanel.setBackground(new java.awt.Color(255, 246, 229));
        mainPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 24, 20, 24));
        mainPanel.setPreferredSize(new java.awt.Dimension(1050, 600));
        mainPanel.setLayout(new java.awt.GridLayout(0, 1, 0, 10));

        lblPhone.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        lblPhone.setText("Phone:");
        mainPanel.add(lblPhone);
        mainPanel.add(txtPhone);

        lblAddress.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        lblAddress.setText("Address:");
        mainPanel.add(lblAddress);
        mainPanel.add(txtAddress);

        lblPass.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        lblPass.setText("Password:");
        mainPanel.add(lblPass);
        mainPanel.add(txtPass);

        btnSave.setBackground(new java.awt.Color(255, 211, 110));
        btnSave.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        btnSave.setText("Save Changes");
        btnSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaveActionPerformed(evt);
            }
        });
        mainPanel.add(btnSave);

        btnBack.setBackground(new java.awt.Color(255, 211, 110));
        btnBack.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        btnBack.setText("Back");
        btnBack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBackActionPerformed(evt);
            }
        });
        mainPanel.add(btnBack);

        getContentPane().add(mainPanel, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveActionPerformed
        String ph = txtPhone.getText().trim();
        String ad = txtAddress.getText().trim();
        String pw = new String(txtPass.getPassword());

        if (!User.isValidPhone(ph)) {
            JOptionPane.showMessageDialog(this, "Phone must be 8-15 digits only!",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (ad.length() < 5 || pw.length() < 4) {
            JOptionPane.showMessageDialog(this, "Address or password is too short.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (Main.currentUser instanceof Customer) {
            Customer c = (Customer) Main.currentUser;
            c.setPhone(ph);
            c.setAddress(ad);
            c.setPassword(pw);
            Main.pendingDeliveryAddress = ad;
        }
        JOptionPane.showMessageDialog(this, "Profile updated successfully!",
                "Saved", JOptionPane.INFORMATION_MESSAGE);
        dispose();
        new CustomerProfileFrame().setVisible(true);
    }//GEN-LAST:event_btnSaveActionPerformed

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        dispose();
        new CustomerProfileFrame().setVisible(true);
    }//GEN-LAST:event_btnBackActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnSave;
    private javax.swing.JLabel lblAddress;
    private javax.swing.JLabel lblPass;
    private javax.swing.JLabel lblPhone;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JTextField txtAddress;
    private javax.swing.JPasswordField txtPass;
    private javax.swing.JTextField txtPhone;
    // End of variables declaration//GEN-END:variables
}
