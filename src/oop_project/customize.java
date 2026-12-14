/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package oop_project;

/**
 *
 * @author DrEmad
 */
public class customize extends javax.swing.JFrame {

    /**
     * Creates new form customize
     */
    public customize() {
        initComponents();
        jSpinner1.setModel(new javax.swing.SpinnerNumberModel(1, 1, 50, 1));
        jSpinner1.addChangeListener(e -> calculatePrice());

    }
private int juiceIndex = -1;
    private double unitPrice = 0;

    // إضافة: علشان new customize("...") اللي في كودك يفضل شغال
    public customize(String juice) {
        this();
        String n = juice.toLowerCase();
        String key = n.contains("mango") ? "mango" : n.contains("sobia") ? "sobia" : n.contains("sugarcane") ? "sugarcane" : "";
        int i = Main.menuJuiceKeys.indexOf(key);
        if (i != -1) {
            open(i);
        }
    }

    void open(int index) {
        juiceIndex = index;
        String key = Main.menuJuiceKeys.get(index);
        jLabel2_customize.setText("Customize Your " + Main.menuJuiceNames.get(index));
        javax.swing.JRadioButton[] sizes = {jRadiosmall, jRadioButton2, jRadioButton3};
        String[] sizeNames = {"Small", "Medium", "Large"};
        for (int s = 0; s < 3; s++) {
            sizes[s].setText(sizeNames[s] + " - " + (Main.menuJuicePrices.get(index) + Main.sizeExtra(key, s)) + " EGP");
        }
        String[] names = key.equals("sugarcane") ? new String[]{"Lemon", "Mint", "Sobia"}
                : key.equals("mango") ? new String[]{"Vanilla", "Sobia", "Milk"}
                : key.equals("sobia") ? new String[]{"Milk", "Vanilla", "Fresh Coconut"} : null;
        javax.swing.JCheckBox[] boxes = {jCheckBox1, jCheckBox2, jCheckBox3};
        for (int b = 0; b < 3; b++) {
            boxes[b].setSelected(false);
            boxes[b].setVisible(names != null);
            if (names != null) {
                boxes[b].setText(names[b] + " (+" + (int) extrasFor(key)[b] + " EGP)");
            }
        }
        jRadioButton2.setSelected(true);
        jSpinner1.setValue(1);
        calculatePrice();
    }

    private static double[] extrasFor(String key) {
        if (key.equals("sugarcane")) return new double[]{2, 2, 5};
        if (key.equals("mango")) return new double[]{5, 10, 15};
        if (key.equals("sobia")) return new double[]{10, 5, 5};
        return new double[]{0, 0, 0};
    }

    private int selectedSize() {
        return jRadiosmall.isSelected() ? 0 : jRadioButton3.isSelected() ? 2 : 1;
    }

    private void calculatePrice() {
        // ===== كودك القديم =====
        // double price = 20;
        // if (jCheckBox1.getText().startsWith("Vanilla")) {
        // // Mango
        // if (jRadiosmall.isSelected()) {
        // price = 60;
        // } else if (jRadioButton2.isSelected()) {
        // price = 80;
        // } else if (jRadioButton3.isSelected()) {
        // price = 90;
        // }
        // if (jCheckBox1.isSelected()) price += 5;
        // if (jCheckBox2.isSelected()) price += 10;
        // if (jCheckBox3.isSelected()) price += 15;
        // } else if (jCheckBox1.getText().startsWith("Milk")
        // && jCheckBox2.getText().startsWith("Vanilla")) {
        // // Sobia
        // if (jRadiosmall.isSelected()) {
        // price = 30;
        // } else if (jRadioButton2.isSelected()) {
        // price = 40;
        // } else if (jRadioButton3.isSelected()) {
        // price = 45;
        // }
        // if (jCheckBox1.isSelected()) price += 10;
        // if (jCheckBox2.isSelected()) price += 5;
        // if (jCheckBox3.isSelected()) price += 5;
        // } else {
        // // Sugarcane
        // if (jRadiosmall.isSelected()) {
        // price = 20;
        // } else if (jRadioButton2.isSelected()) {
        // price = 25;
        // } else if (jRadioButton3.isSelected()) {
        // price = 30;
        // }
        // if (jCheckBox1.isSelected()) price += 2;
        // if (jCheckBox2.isSelected()) price += 2;
        // if (jCheckBox3.isSelected()) price += 5;
        // }
        // int quantity = (Integer) jSpinner1.getValue();
        // jLabel7.setText("Price Each: " + price + " EGP");
        // jLabel8.setText("Total: " + (price * quantity) + " EGP");
        // ===== الكود الجديد =====
        if (juiceIndex < 0 || juiceIndex >= Main.menuJuiceKeys.size()) {
            return;
        }
        String key = Main.menuJuiceKeys.get(juiceIndex);
        double price = Main.menuJuicePrices.get(juiceIndex) + Main.sizeExtra(key, selectedSize());
        double[] extra = extrasFor(key);
        if (jCheckBox1.isSelected()) price += extra[0];
        if (jCheckBox2.isSelected()) price += extra[1];
        if (jCheckBox3.isSelected()) price += extra[2];
        unitPrice = price;
        int quantity = (Integer) jSpinner1.getValue();
        jLabel7.setText("Price Each: " + price + " EGP");
        jLabel8.setText("Total: " + (price * quantity) + " EGP");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2_customize = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jRadiosmall = new javax.swing.JRadioButton();
        jRadioButton2 = new javax.swing.JRadioButton();
        jRadioButton3 = new javax.swing.JRadioButton();
        jLabel4 = new javax.swing.JLabel();
        jCheckBox1 = new javax.swing.JCheckBox();
        jCheckBox2 = new javax.swing.JCheckBox();
        jCheckBox3 = new javax.swing.JCheckBox();
        jLabel5 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        jSpinner1 = new javax.swing.JSpinner();
        jButton1_addtocart = new javax.swing.JButton();
        jButton2_menue = new javax.swing.JButton();
        jButton3_home = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(550, 350));

        jPanel2.setBackground(new java.awt.Color(251, 251, 215));
        jPanel2.setPreferredSize(new java.awt.Dimension(550, 350));

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel1.setText("Customize your juice");

        jLabel2_customize.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel2_customize.setText("label");

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel3.setText("Size:");

        buttonGroup1.add(jRadiosmall);
        jRadiosmall.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jRadiosmall.setText("Small");
        jRadiosmall.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jRadiosmallActionPerformed(evt);
            }
        });

        buttonGroup1.add(jRadioButton2);
        jRadioButton2.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jRadioButton2.setSelected(true);
        jRadioButton2.setText("Medium(+$5.00)");
        jRadioButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jRadioButton2ActionPerformed(evt);
            }
        });

        buttonGroup1.add(jRadioButton3);
        jRadioButton3.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jRadioButton3.setText("Large(+$10.00)");
        jRadioButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jRadioButton3ActionPerformed(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel4.setText("Add_ons:");

        jCheckBox1.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jCheckBox1.setText("Limon(+$2.00)");
        jCheckBox1.setToolTipText("");
        jCheckBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCheckBox1ActionPerformed(evt);
            }
        });

        jCheckBox2.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jCheckBox2.setText("Mint(+$2.00)");
        jCheckBox2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCheckBox2ActionPerformed(evt);
            }
        });

        jCheckBox3.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jCheckBox3.setText("Sobia(+$5.00)");
        jCheckBox3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCheckBox3ActionPerformed(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel5.setText("Ice level:");

        jComboBox1.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Nurmal ice", "Extra ice", "No ice" }));
        jComboBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox1ActionPerformed(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel6.setText("Quantity");

        jSpinner1.setModel(new javax.swing.SpinnerNumberModel(1, 1, null, 1));
        jSpinner1.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                jSpinner1StateChanged(evt);
            }
        });

        jButton1_addtocart.setBackground(new java.awt.Color(0, 153, 153));
        jButton1_addtocart.setText("Add to card");
        jButton1_addtocart.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1_addtocartActionPerformed(evt);
            }
        });

        jButton2_menue.setBackground(new java.awt.Color(0, 153, 153));
        jButton2_menue.setText("Menue");
        jButton2_menue.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2_menueActionPerformed(evt);
            }
        });

        jButton3_home.setBackground(new java.awt.Color(0, 153, 153));
        jButton3_home.setText("Home");
        jButton3_home.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3_homeActionPerformed(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel7.setText("Price each:$0.00");

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel8.setText("Total:$0.00");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2_customize, javax.swing.GroupLayout.PREFERRED_SIZE, 234, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel4)
                            .addComponent(jLabel3))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jRadiosmall)
                            .addComponent(jCheckBox1))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jRadioButton2)
                            .addComponent(jCheckBox2))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jCheckBox3)
                            .addComponent(jRadioButton3)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel5)
                            .addComponent(jLabel6))
                        .addGap(26, 26, 26)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jSpinner1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jButton1_addtocart)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton2_menue)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButton3_home))
                    .addComponent(jLabel7)
                    .addComponent(jLabel8))
                .addContainerGap(86, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2_customize, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(1, 1, 1)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jRadiosmall)
                    .addComponent(jRadioButton2)
                    .addComponent(jRadioButton3))
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(4, 4, 4)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jCheckBox2)
                            .addComponent(jCheckBox3)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(jCheckBox1))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6)
                    .addComponent(jSpinner1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel8)
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1_addtocart)
                    .addComponent(jButton2_menue)
                    .addComponent(jButton3_home))
                .addContainerGap(59, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 9, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jRadiosmallActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jRadiosmallActionPerformed
calculatePrice();
        // TODO add your handling code here:

    }//GEN-LAST:event_jRadiosmallActionPerformed

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBox1ActionPerformed

    private void jRadioButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jRadioButton2ActionPerformed
        // TODO add your handling code here:
        calculatePrice();
    }//GEN-LAST:event_jRadioButton2ActionPerformed

    private void jRadioButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jRadioButton3ActionPerformed
      calculatePrice();
        // TODO add your handling code here:
    }//GEN-LAST:event_jRadioButton3ActionPerformed

    private void jCheckBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBox1ActionPerformed
      
        calculatePrice();// TODO add your handling code here:
    }//GEN-LAST:event_jCheckBox1ActionPerformed

    private void jCheckBox2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBox2ActionPerformed
calculatePrice();        // TODO add your handling code here:
    }//GEN-LAST:event_jCheckBox2ActionPerformed

    private void jCheckBox3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBox3ActionPerformed
calculatePrice();        // TODO add your handling code here:
    }//GEN-LAST:event_jCheckBox3ActionPerformed

    private void jSpinner1StateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_jSpinner1StateChanged
        calculatePrice();
// TODO add your handling code here:
    }//GEN-LAST:event_jSpinner1StateChanged

    private void jButton1_addtocartActionPerformed(java.awt.event.ActionEvent evt) {
        // إضافة: الدالة كانت فاضية
        if (juiceIndex < 0) {
            return;
        }
        String details = new String[]{"Small", "Medium", "Large"}[selectedSize()];
        for (javax.swing.JCheckBox box : new javax.swing.JCheckBox[]{jCheckBox1, jCheckBox2, jCheckBox3}) {
            if (box.isSelected()) {
                details += ", " + box.getText().replaceAll(" \\(.*\\)", "");
            }
        }
        details += ", " + jComboBox1.getSelectedItem();
        Main.addOrder(Main.menuJuiceNames.get(juiceIndex), (Integer) jSpinner1.getValue(), details, unitPrice);
        javax.swing.JOptionPane.showMessageDialog(this, "Added to cart");
        Main.go(this, Main.Cart);
    }//GEN-LAST:event_jButton1_addtocartActionPerformed

    private void jButton2_menueActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2_menueActionPerformed
        
menu m= new menu();
m.setVisible(true);
this.dispose();// TODO add your handling code here:
    }//GEN-LAST:event_jButton2_menueActionPerformed

    private void jButton3_homeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3_homeActionPerformed
       
        home p = new home();
p.setVisible(true);
this.dispose();// TODO add your handling code here:
    }//GEN-LAST:event_jButton3_homeActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(customize.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            new customize().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JButton jButton1_addtocart;
    private javax.swing.JButton jButton2_menue;
    private javax.swing.JButton jButton3_home;
    private javax.swing.JCheckBox jCheckBox1;
    private javax.swing.JCheckBox jCheckBox2;
    private javax.swing.JCheckBox jCheckBox3;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2_customize;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JRadioButton jRadioButton2;
    private javax.swing.JRadioButton jRadioButton3;
    private javax.swing.JRadioButton jRadiosmall;
    private javax.swing.JSpinner jSpinner1;
    // End of variables declaration//GEN-END:variables
}
