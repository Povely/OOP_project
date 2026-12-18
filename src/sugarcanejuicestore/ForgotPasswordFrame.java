package sugarcanejuicestore;

import javax.swing.JOptionPane;

public class ForgotPasswordFrame extends javax.swing.JFrame {

    public ForgotPasswordFrame() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        lblUser = new javax.swing.JLabel();
        txtUser = new javax.swing.JTextField();
        lblPhone = new javax.swing.JLabel();
        txtPhone = new javax.swing.JTextField();
        lblNewPass = new javax.swing.JLabel();
        txtNewPass = new javax.swing.JPasswordField();
        btnReset = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Qasab Express - Reset Password");

        mainPanel.setBackground(new java.awt.Color(255, 246, 229));
        mainPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 24, 20, 24));
        mainPanel.setPreferredSize(new java.awt.Dimension(1050, 600));
        mainPanel.setLayout(new java.awt.GridLayout(0, 1, 0, 10));

        lblUser.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        lblUser.setText("Username:");
        mainPanel.add(lblUser);
        mainPanel.add(txtUser);

        lblPhone.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        lblPhone.setText("Registered Phone:");
        mainPanel.add(lblPhone);
        mainPanel.add(txtPhone);

        lblNewPass.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        lblNewPass.setText("New Password:");
        mainPanel.add(lblNewPass);
        mainPanel.add(txtNewPass);

        btnReset.setBackground(new java.awt.Color(38, 159, 154));
        btnReset.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        btnReset.setForeground(new java.awt.Color(255, 255, 255));
        btnReset.setText("Reset Password");
        btnReset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetActionPerformed(evt);
            }
        });
        mainPanel.add(btnReset);

        btnBack.setBackground(new java.awt.Color(72, 189, 176));
        btnBack.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        btnBack.setForeground(new java.awt.Color(255, 255, 255));
        btnBack.setText("Back to Login");
        btnBack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBackActionPerformed(evt);
            }
        });
        mainPanel.add(btnBack);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetActionPerformed
        String u = txtUser.getText().trim();
        String ph = txtPhone.getText().trim();
        String np = new String(txtNewPass.getPassword());

        if (np.length() < 4) {
            JOptionPane.showMessageDialog(this, "New password must be at least 4 characters.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        User found = null;
        for (int i = 0; i < Main.users.size(); i++) {
            User curr = Main.users.get(i);
            if (curr instanceof Customer && curr.getUsername().equalsIgnoreCase(u) && curr.getPhone().equals(ph)) {
                found = curr;
                break;
            }
        }

        if (found == null) {
            JOptionPane.showMessageDialog(this, "No matching Customer found with that username and phone.",
                    "Not Found", JOptionPane.ERROR_MESSAGE);
        } else {
            found.setPassword(np);
            JOptionPane.showMessageDialog(this, "Password updated successfully!",
                    "Done", JOptionPane.INFORMATION_MESSAGE);
            dispose();
            new LoginFrame().setVisible(true);
        }
    }//GEN-LAST:event_btnResetActionPerformed

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        dispose();
        new LoginFrame().setVisible(true);
    }//GEN-LAST:event_btnBackActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnReset;
    private javax.swing.JLabel lblNewPass;
    private javax.swing.JLabel lblPhone;
    private javax.swing.JLabel lblUser;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JPasswordField txtNewPass;
    private javax.swing.JTextField txtPhone;
    private javax.swing.JTextField txtUser;
    // End of variables declaration//GEN-END:variables
}
