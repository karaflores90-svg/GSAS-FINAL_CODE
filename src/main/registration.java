/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main;

import config.config;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;


public class registration extends javax.swing.JFrame {

 
    public registration() {
        initComponents();
        
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jTextField3 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        lbl_eye = new javax.swing.JLabel();
        lbl_eye1 = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();
        jPasswordField1 = new javax.swing.JPasswordField();
        jPasswordField2 = new javax.swing.JPasswordField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(204, 153, 255));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/dog1.png"))); // NOI18N
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, -20, 460, 500));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 360, 460));

        jLabel2.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Registration Form");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 70, 330, 50));

        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/logo.png"))); // NOI18N
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 10, 330, 60));

        jLabel4.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel4.setText("Full Name");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 120, 90, 20));

        jLabel5.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel5.setText("Email");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 170, 50, 20));

        jLabel6.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel6.setText("Contact");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 220, 70, 20));

        jLabel7.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel7.setText("Password");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 270, 120, 20));

        jLabel8.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel8.setText("Confirm Password");
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 320, 110, 20));

        jTextField1.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        jPanel1.add(jTextField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 140, 270, 30));

        jTextField2.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        jPanel1.add(jTextField2, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 190, 270, 30));

        jTextField3.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        jPanel1.add(jTextField3, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 240, 270, 30));

        jButton1.setBackground(new java.awt.Color(204, 153, 255));
        jButton1.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jButton1.setText("Back");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 390, 120, 30));

        lbl_eye.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_eye.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/eye close.png"))); // NOI18N
        lbl_eye.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                lbl_eyeMousePressed(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                lbl_eyeMouseReleased(evt);
            }
        });
        jPanel1.add(lbl_eye, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 290, 40, 30));

        lbl_eye1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_eye1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/eye close.png"))); // NOI18N
        lbl_eye1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                lbl_eye1MousePressed(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                lbl_eye1MouseReleased(evt);
            }
        });
        jPanel1.add(lbl_eye1, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 340, 40, 30));

        jButton2.setBackground(new java.awt.Color(204, 153, 255));
        jButton2.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jButton2.setText("Register");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 390, 120, 30));

        jPasswordField1.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        jPanel1.add(jPasswordField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 290, 270, 30));

        jPasswordField2.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        jPanel1.add(jPasswordField2, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 340, 270, 30));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 690, 460));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
                                               
    int response = JOptionPane.showConfirmDialog(
        null,
        "Are you sure you want to go back to the Login page?",
        "Back Confirmation",
        JOptionPane.YES_NO_OPTION,
        JOptionPane.QUESTION_MESSAGE
    );

    if (response == JOptionPane.YES_OPTION) {
        // 1. Ablihan ang Login Form (o kung unsa man nga form imong balikan)
        new landingForm().setVisible(true); 
        
        // 2. I-close lang ang Registration form, ayaw i-exit ang tibuok app
        this.dispose(); 
    }

    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
     String fullName = jTextField1.getText().trim();
    String email = jTextField2.getText().trim(); 
    String contact = jTextField3.getText().trim();
    String password = new String(jPasswordField1.getPassword());
    String confirmPassword = new String(jPasswordField2.getPassword());

    // Simple validation
    if (fullName.isEmpty() || email.isEmpty() || contact.isEmpty()
            || password.isEmpty() || confirmPassword.isEmpty()) {

        javax.swing.JOptionPane.showMessageDialog(
                this,
                "Please fill in all fields",
                "Error",
                javax.swing.JOptionPane.ERROR_MESSAGE
        );
        return;
    }

    if (!password.equals(confirmPassword)) {
        javax.swing.JOptionPane.showMessageDialog(
                this,
                "Passwords do not match",
                "Error",
                javax.swing.JOptionPane.ERROR_MESSAGE
        );
        return;
    }
    
    
     config db = new config();
     
     // Check if email already exists
    String checkEmailSql = "SELECT * FROM tbl_account WHERE email = ?";
    boolean exists = db.checkRecordExists(checkEmailSql, email);

    if (exists) {
        JOptionPane.showMessageDialog(
                this,
                "An account with this email already exists!",
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
        return;
    }
    String sql = "INSERT INTO tbl_account(full_name, email, contact, pass, role, status) VALUES (?, ?, ?, ?, ?, ?)";
         String hashedPassword = utils.hashPassword(password); 
        db.addRecord(sql, fullName, email, contact, hashedPassword, "Admin", "Pending" );

    
    // Success message
    javax.swing.JOptionPane.showMessageDialog(
            this,
            "Registration Successful!",
            "Success",
            javax.swing.JOptionPane.INFORMATION_MESSAGE
    );
    
  UserSession.setEmail(jTextField2.getText());
 UserSession.setPassword(new String(jPasswordField1.getPassword()));
    // Go back to Login Form
    landingForm login = new landingForm();
    login.setVisible(true);
    this.dispose();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void lbl_eye1MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl_eye1MousePressed
       // Inig pislit sa mata, ipakita ang password
    jPasswordField1.setEchoChar((char)0);
    jPasswordField2.setEchoChar((char)0);
    
    // Usba ang icon ngadto sa abli nga mata
    lbl_eye1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/eye open.png")));  
    }//GEN-LAST:event_lbl_eye1MousePressed

    private void lbl_eye1MouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl_eye1MouseReleased
                                           
    // Inig buhi sa mouse, itago balik ang password
    jPasswordField1.setEchoChar('•');
    jPasswordField2.setEchoChar('•');
    
    // Ibalik ang icon sa sirado nga mata
    lbl_eye1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/eye close.png")));
    }//GEN-LAST:event_lbl_eye1MouseReleased

    private void lbl_eyeMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl_eyeMouseReleased

        // Inig buhi sa mouse, itago balik ang password
        jPasswordField1.setEchoChar('•');
        jPasswordField2.setEchoChar('•');

        // Ibalik ang icon sa sirado nga mata
        lbl_eye.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/eye close.png")));
    }//GEN-LAST:event_lbl_eyeMouseReleased

    private void lbl_eyeMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl_eyeMousePressed

        // Inig pislit sa mata, ipakita ang password
        jPasswordField1.setEchoChar((char)0);
        jPasswordField2.setEchoChar((char)0);

        // Usba ang icon ngadto sa abli nga mata
        lbl_eye.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/eye open.png")));
    }//GEN-LAST:event_lbl_eyeMousePressed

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
            java.util.logging.Logger.getLogger(registration.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(registration.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(registration.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(registration.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new registration().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPasswordField jPasswordField1;
    private javax.swing.JPasswordField jPasswordField2;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JLabel lbl_eye;
    private javax.swing.JLabel lbl_eye1;
    // End of variables declaration//GEN-END:variables
}
