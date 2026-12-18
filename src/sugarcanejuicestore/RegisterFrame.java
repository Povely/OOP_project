package sugarcanejuicestore;

import java.awt.HeadlessException;
import javax.swing.JOptionPane;
import static sugarcanejuicestore.Main.users;

public class RegisterFrame extends javax.swing.JFrame {

    public RegisterFrame() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        lblUser = new javax.swing.JLabel();
        txtUser = new javax.swing.JTextField();
        lblPass = new javax.swing.JLabel();
        txtPass = new javax.swing.JPasswordField();
        lblConfirm = new javax.swing.JLabel();
        txtConfirm = new javax.swing.JPasswordField();
        lblPhone = new javax.swing.JLabel();
        txtPhone = new javax.swing.JTextField();
        lblAddress = new javax.swing.JLabel();
        txtAddress = new javax.swing.JTextField();
        btnCreate = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Qasab Express - Register");

        mainPanel.setBackground(new java.awt.Color(255, 246, 229));
        mainPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 24, 20, 24));
        mainPanel.setPreferredSize(new java.awt.Dimension(1050, 600));
        mainPanel.setLayout(new java.awt.GridLayout(0, 1, 0, 10));

        lblUser.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        lblUser.setText("Username:");
        mainPanel.add(lblUser);
        mainPanel.add(txtUser);

        lblPass.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        lblPass.setText("Password:");
        mainPanel.add(lblPass);
        mainPanel.add(txtPass);

        lblConfirm.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        lblConfirm.setText("Confirm Password:");
        mainPanel.add(lblConfirm);
        mainPanel.add(txtConfirm);

        lblPhone.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        lblPhone.setText("Phone Number:");
        mainPanel.add(lblPhone);
        mainPanel.add(txtPhone);

        lblAddress.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        lblAddress.setText("Address:");
        mainPanel.add(lblAddress);
        mainPanel.add(txtAddress);

        btnCreate.setBackground(new java.awt.Color(38, 159, 154));
        btnCreate.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        btnCreate.setForeground(new java.awt.Color(255, 255, 255));
        btnCreate.setText("Create Account");
        btnCreate.setPreferredSize(new java.awt.Dimension(20, 20));
        btnCreate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCreateActionPerformed(evt);
            }
        });
        mainPanel.add(btnCreate);

        btnBack.setBackground(new java.awt.Color(114, 201, 196));
        btnBack.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        btnBack.setForeground(new java.awt.Color(255, 255, 255));
        btnBack.setText("Back to Login");
        btnBack.setPreferredSize(new java.awt.Dimension(50, 50));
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
            .addComponent(mainPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 1313, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 678, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnCreateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCreateActionPerformed
             String u = txtUser.getText();
        String p1 = new String(txtPass.getPassword());
        String p2 = new String(txtConfirm.getPassword());
        String ph = txtPhone.getText();
        String ad = txtAddress.getText();
             
        if (!p1.equals(p2)) {
            JOptionPane.showMessageDialog(this, "Passwords do not match!",
                    "Error", JOptionPane.ERROR_MESSAGE);
        } else  if (u.equalsIgnoreCase("admin")) {
            JOptionPane.showMessageDialog(this,"Cannot register with reserved username 'admin'.");
        }
        else if (User.isUsernameTaken(u)) {
            JOptionPane.showMessageDialog(this,"Username is already taken. Choose another one.");
             
        } else if (p1.length() < 4) {
              JOptionPane.showMessageDialog(this,"Password must be at least 4 characters.");
        
       }else if (!User.isValidPhone(ph)) {
              JOptionPane.showMessageDialog(this,"Phone number must contain digits only (8 to 15 digits).");
       
        }else if (ad.length() < 5) {
              JOptionPane.showMessageDialog(this,"Please enter a valid delivery address.");
        }else{
            JOptionPane.showMessageDialog(this,
                    "Account created successfully for " + u + "!\nYou can now login.",
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            Customer newCustomer = new Customer(u, p1, ph, ad);
        users.add(newCustomer);  
        dispose();
            new LoginFrame().setVisible(true);
        }
           
                   
    }//GEN-LAST:event_btnCreateActionPerformed

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        dispose();
        new LoginFrame().setVisible(true);
    }//GEN-LAST:event_btnBackActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnCreate;
    private javax.swing.JLabel lblAddress;
    private javax.swing.JLabel lblConfirm;
    private javax.swing.JLabel lblPass;
    private javax.swing.JLabel lblPhone;
    private javax.swing.JLabel lblUser;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JTextField txtAddress;
    private javax.swing.JPasswordField txtConfirm;
    private javax.swing.JPasswordField txtPass;
    private javax.swing.JTextField txtPhone;
    private javax.swing.JTextField txtUser;
    // End of variables declaration//GEN-END:variables
}
