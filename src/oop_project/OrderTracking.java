package oop_project;
import javax.swing.JOptionPane;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JPanel;
   


public class OrderTracking extends javax.swing.JFrame{

    private static final String[] STATUS = {"Received", "Preparing", "Out for Delivery", "Delivered"};
    private static final String[] ETA = {"about 40 min", "about 30 min", "about 10 min", "Arrived"};
    private JPanel[] stepPanels;
    private JLabel[] stepLabels;

    public OrderTracking() {
        initComponents();
        this.setLocationRelativeTo(null);
        stepPanels = new JPanel[]{received_jPanel, preparing_jPanel, outfordelivery_jPanel, delivered_jPanel};
        stepLabels = new JLabel[]{received_jLabel, preparing_jLabel, outfordelivery_jLabel, delivered_jLabel};
        updateScreen();
    }

    // الحالة جاية من الأوردر نفسه (الأدمن هو اللي بيغيّرها)
    private void updateScreen() {
        // ===== كودك القديم =====
        // orderid_jLabel.setText("Order #" + orderId);
        // statuesoforder_jLabel3.setText("Status: " + STATUS[currentStep] + "  -  ETA " + ETA[currentStep]);
        // if (currentStep < 3) {
        // timer_jLabel4.setText("Next update in " + secondsLeft + " sec");
        // } else {
        // timer_jLabel4.setText("Your order has been delivered!");
        // }
        // for (int i = 0; i < 4; i++) {
        // boolean done = (i <= currentStep);
        // stepPanels[i].setBackground(done ? new Color(0x6B, 0xA5, 0x39) : new Color(0xBF, 0xBF, 0xBF));
        // stepLabels[i].setForeground(done ? Color.WHITE : Color.DARK_GRAY);
        // }
        // ===== الكود الجديد =====
        int idx = Main.orderIds.indexOf(Main.trackedOrderId);
        int step = -1;
        if (idx == -1) {
            orderid_jLabel.setText("No order to track");
            statuesoforder_jLabel3.setText("");
            timer_jLabel4.setText("");
        } else {
            String status = Main.orderStatuses.get(idx);
            step = java.util.Arrays.asList(STATUS).indexOf(status);
            orderid_jLabel.setText("Order #" + Main.trackedOrderId);
            statuesoforder_jLabel3.setText("Status: " + status + (step >= 0 ? "  -  ETA " + ETA[step] : ""));
            timer_jLabel4.setText("Press Refresh for the latest status");
        }
        for (int i = 0; i < 4; i++) {
            boolean done = i <= step;
            stepPanels[i].setBackground(done ? new Color(0x6B, 0xA5, 0x39) : new Color(0xBF, 0xBF, 0xBF));
            stepLabels[i].setForeground(done ? Color.WHITE : Color.DARK_GRAY);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        refersh_jButton1 = new javax.swing.JButton();
        cancelorder_jButton2 = new javax.swing.JButton();
        orderhistory_jButton3 = new javax.swing.JButton();
        home_jButton4 = new javax.swing.JButton();
        orderid_jLabel = new javax.swing.JLabel();
        statuesoforder_jLabel3 = new javax.swing.JLabel();
        timer_jLabel4 = new javax.swing.JLabel();
        received_jPanel = new javax.swing.JPanel();
        received_jLabel = new javax.swing.JLabel();
        preparing_jPanel = new javax.swing.JPanel();
        preparing_jLabel = new javax.swing.JLabel();
        outfordelivery_jPanel = new javax.swing.JPanel();
        outfordelivery_jLabel = new javax.swing.JLabel();
        delivered_jPanel = new javax.swing.JPanel();
        delivered_jLabel = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();

        jLabel2.setText("jLabel2");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel2.setBackground(new java.awt.Color(255, 204, 153));
        jPanel2.setToolTipText("x");
        jPanel2.setPreferredSize(new java.awt.Dimension(550, 350));

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(51, 153, 0));
        jLabel1.setText("Order Tracking ");

        refersh_jButton1.setBackground(new java.awt.Color(255, 153, 51));
        refersh_jButton1.setText("Refresh");
        refersh_jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                refersh_jButton1ActionPerformed(evt);
            }
        });

        cancelorder_jButton2.setBackground(new java.awt.Color(255, 0, 51));
        cancelorder_jButton2.setText("Cancel Order ");
        cancelorder_jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cancelorder_jButton2ActionPerformed(evt);
            }
        });

        orderhistory_jButton3.setBackground(new java.awt.Color(255, 102, 0));
        orderhistory_jButton3.setText("Order History");
        orderhistory_jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                orderhistory_jButton3ActionPerformed(evt);
            }
        });

        home_jButton4.setBackground(new java.awt.Color(255, 102, 0));
        home_jButton4.setText("Home");
        home_jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                home_jButton4ActionPerformed(evt);
            }
        });

        orderid_jLabel.setText("x");

        statuesoforder_jLabel3.setText("y");

        timer_jLabel4.setText("z");

        received_jPanel.setBackground(new java.awt.Color(204, 204, 204));
        received_jPanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        received_jLabel.setText("Received");

        javax.swing.GroupLayout received_jPanelLayout = new javax.swing.GroupLayout(received_jPanel);
        received_jPanel.setLayout(received_jPanelLayout);
        received_jPanelLayout.setHorizontalGroup(
            received_jPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(received_jPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(received_jLabel)
                .addContainerGap(25, Short.MAX_VALUE))
        );
        received_jPanelLayout.setVerticalGroup(
            received_jPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(received_jPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(received_jLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        preparing_jPanel.setBackground(new java.awt.Color(204, 204, 204));
        preparing_jPanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        preparing_jLabel.setText("Preparing");

        javax.swing.GroupLayout preparing_jPanelLayout = new javax.swing.GroupLayout(preparing_jPanel);
        preparing_jPanel.setLayout(preparing_jPanelLayout);
        preparing_jPanelLayout.setHorizontalGroup(
            preparing_jPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, preparing_jPanelLayout.createSequentialGroup()
                .addContainerGap(17, Short.MAX_VALUE)
                .addComponent(preparing_jLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        preparing_jPanelLayout.setVerticalGroup(
            preparing_jPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(preparing_jPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(preparing_jLabel)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        outfordelivery_jPanel.setBackground(new java.awt.Color(204, 204, 204));
        outfordelivery_jPanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        outfordelivery_jLabel.setText("Out for Delivery");

        javax.swing.GroupLayout outfordelivery_jPanelLayout = new javax.swing.GroupLayout(outfordelivery_jPanel);
        outfordelivery_jPanel.setLayout(outfordelivery_jPanelLayout);
        outfordelivery_jPanelLayout.setHorizontalGroup(
            outfordelivery_jPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(outfordelivery_jPanelLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(outfordelivery_jLabel)
                .addContainerGap(20, Short.MAX_VALUE))
        );
        outfordelivery_jPanelLayout.setVerticalGroup(
            outfordelivery_jPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(outfordelivery_jPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(outfordelivery_jLabel)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        delivered_jPanel.setBackground(new java.awt.Color(204, 204, 204));
        delivered_jPanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        delivered_jLabel.setText("Delivered");

        javax.swing.GroupLayout delivered_jPanelLayout = new javax.swing.GroupLayout(delivered_jPanel);
        delivered_jPanel.setLayout(delivered_jPanelLayout);
        delivered_jPanelLayout.setHorizontalGroup(
            delivered_jPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(delivered_jPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(delivered_jLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        delivered_jPanelLayout.setVerticalGroup(
            delivered_jPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(delivered_jPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(delivered_jLabel)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jButton1.setText("Rating & Feedback");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(orderid_jLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(27, 27, 27)
                                .addComponent(statuesoforder_jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addGap(18, 18, 18)
                        .addComponent(timer_jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(received_jPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(30, 30, 30)
                                .addComponent(preparing_jPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(28, 28, 28)
                                .addComponent(outfordelivery_jPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(26, 26, 26)
                                .addComponent(delivered_jPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(14, 14, 14)
                                .addComponent(refersh_jButton1)
                                .addGap(18, 18, 18)
                                .addComponent(cancelorder_jButton2)
                                .addGap(18, 18, 18)
                                .addComponent(orderhistory_jButton3)
                                .addGap(30, 30, 30)
                                .addComponent(home_jButton4)))
                        .addGap(0, 198, Short.MAX_VALUE)))
                .addGap(165, 165, 165)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 191, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(orderid_jLabel)
                    .addComponent(statuesoforder_jLabel3)
                    .addComponent(timer_jLabel4))
                .addGap(30, 30, 30)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(delivered_jPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(received_jPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(outfordelivery_jPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(preparing_jPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 482, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(refersh_jButton1)
                    .addComponent(cancelorder_jButton2)
                    .addComponent(orderhistory_jButton3)
                    .addComponent(home_jButton4)
                    .addComponent(jButton1))
                .addGap(38, 38, 38))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, 1050, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, 700, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void refersh_jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_refersh_jButton1ActionPerformed
        
        OrderTracking newPage = new OrderTracking();
          newPage.setVisible(true);
          this.dispose();
    }//GEN-LAST:event_refersh_jButton1ActionPerformed

    private void cancelorder_jButton2ActionPerformed(java.awt.event.ActionEvent evt) {
        // ===== كودك القديم =====
        // int choice = JOptionPane.showConfirmDialog(this, "Are you sure you want to cancel your order?","Cancel Order",JOptionPane.YES_NO_OPTION,JOptionPane.WARNING_MESSAGE );
        // if (choice == JOptionPane.YES_OPTION)
        // {JOptionPane.showMessageDialog( this,"Your order has been cancelled successfully!");
        // this.dispose();
        // }
        // ===== الكود الجديد =====
        int idx = Main.orderIds.indexOf(Main.trackedOrderId);
        if (idx == -1 || !Main.orderStatuses.get(idx).equals("Received")) {
            JOptionPane.showMessageDialog(this, "You can only cancel an order while it is 'Received'");
            return;
        }
        int choice = JOptionPane.showConfirmDialog(this, "Are you sure you want to cancel your order?",
                "Cancel Order", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (choice == JOptionPane.YES_OPTION) {
            Main.cancelOrder(Main.trackedOrderId);
            JOptionPane.showMessageDialog(this, "Your order has been cancelled successfully!");
            updateScreen();
        }
    }//GEN-LAST:event_cancelorder_jButton2ActionPerformed

    private void orderhistory_jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_orderhistory_jButton3ActionPerformed
      
        OrderHistory history = new OrderHistory();
        history.setLocation(this.getLocation());
        history.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_orderhistory_jButton3ActionPerformed

    private void home_jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_home_jButton4ActionPerformed
        
        home h = new home();  
   h.setLocation(this.getLocation());
 h.setVisible(true);
    this.dispose();
    }//GEN-LAST:event_home_jButton4ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
       Main.RatingFeedback.setVisible(true);
       setVisible(false);
    }//GEN-LAST:event_jButton1ActionPerformed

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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(OrderTracking.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(OrderTracking.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(OrderTracking.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(OrderTracking.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new OrderTracking().setVisible(true);
            }
        });
    }

    @Override
    public void setVisible(boolean visible) {
        if (visible) {
            updateScreen();
        }
        super.setVisible(visible);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton cancelorder_jButton2;
    private javax.swing.JLabel delivered_jLabel;
    private javax.swing.JPanel delivered_jPanel;
    private javax.swing.JButton home_jButton4;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JButton orderhistory_jButton3;
    private javax.swing.JLabel orderid_jLabel;
    private javax.swing.JLabel outfordelivery_jLabel;
    private javax.swing.JPanel outfordelivery_jPanel;
    private javax.swing.JLabel preparing_jLabel;
    private javax.swing.JPanel preparing_jPanel;
    private javax.swing.JLabel received_jLabel;
    private javax.swing.JPanel received_jPanel;
    private javax.swing.JButton refersh_jButton1;
    private javax.swing.JLabel statuesoforder_jLabel3;
    private javax.swing.JLabel timer_jLabel4;
    // End of variables declaration//GEN-END:variables
}
