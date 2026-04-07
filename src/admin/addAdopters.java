/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package admin;

import main.UserSession;
import main.landingForm;

/**
 *
 * @author elinapajo
 */
public class addAdopters extends javax.swing.JFrame {

    public int adopterId;
    public String destination = "";
    public String accessRole = "Admin";
    
    public addAdopters() {
        initComponents();
        // Custom Styling for ComboBox
    jComboBox1.setBackground(java.awt.Color.WHITE); 
    jComboBox1.setFont(new java.awt.Font("Times New Roman", 0, 14));
    jComboBox1.setFocusable(false); // Removes the thin blue border when clicked
    
    jTextField1.setFont(new java.awt.Font("Times New Roman", 0, 14));
    jTextField2.setFont(new java.awt.Font("Times New Roman", 0, 14));
    jTextField3.setFont(new java.awt.Font("Times New Roman", 0, 14));

    }

public javax.swing.ImageIcon resizeImage(String imgPath, byte[] pic) {
    javax.swing.ImageIcon myImage = null;
    try {
        if (imgPath != null && !imgPath.isEmpty()) {
            myImage = new javax.swing.ImageIcon(imgPath);
        } else if (pic != null) {
            myImage = new javax.swing.ImageIcon(pic);
        } else {
            return null;
        }

        java.awt.Image img = myImage.getImage();
        
        // Importante: Kung 0 ang size sa label, gamitan og default size (190x170)
        int width = (jLabel7.getWidth() <= 0) ? 190 : jLabel7.getWidth();
        int height = (jLabel7.getHeight() <= 0) ? 170 : jLabel7.getHeight();

        // Gamita ang SCALE_SMOOTH, dili SCALE_SMART
        java.awt.Image newImage = img.getScaledInstance(width, height, java.awt.Image.SCALE_SMOOTH);
        
        // SIGUROHA nga naay 'return' sa sugod ani nga linya
        return new javax.swing.ImageIcon(newImage);
        
    } catch (Exception e) {
        System.out.println("Error resizing image: " + e.getMessage());
        return null;
    }
}
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jTextField3 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        jButton3 = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        lbl_eye = new javax.swing.JLabel();
        jPasswordField1 = new javax.swing.JPasswordField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowActivated(java.awt.event.WindowEvent evt) {
                formWindowActivated(evt);
            }
        });
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(204, 153, 255));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Times New Roman", 0, 24)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("ADD FOSTER PARENT");
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 730, 50));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 730, 50));

        jPanel3.setBackground(new java.awt.Color(204, 153, 255));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jLabel2.setText("Full Name: ");
        jPanel3.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 30, 90, 40));

        jLabel3.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jLabel3.setText("Email: ");
        jPanel3.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 100, 90, 40));

        jLabel4.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jLabel4.setText("Contact:");
        jPanel3.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 170, 90, 40));

        jLabel5.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jLabel5.setText("Status: ");
        jPanel3.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 240, 90, 40));

        jTextField1.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jPanel3.add(jTextField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 30, 210, 40));

        jTextField2.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jTextField2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField2ActionPerformed(evt);
            }
        });
        jPanel3.add(jTextField2, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 100, 210, 40));

        jTextField3.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jPanel3.add(jTextField3, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 170, 210, 40));

        jButton1.setBackground(new java.awt.Color(204, 153, 255));
        jButton1.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jButton1.setText("Add");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel3.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 330, 90, 40));

        jButton2.setBackground(new java.awt.Color(204, 153, 255));
        jButton2.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jButton2.setText("Cancel");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel3.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 330, 90, 40));

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Pending", "Active" }));
        jPanel3.add(jComboBox1, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 240, 210, 40));

        jLabel6.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jLabel6.setText("Image:");
        jPanel3.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 100, 80, 40));

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/add.png"))); // NOI18N
        jPanel4.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 190, 170));

        jPanel3.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 100, 190, 170));

        jButton3.setBackground(new java.awt.Color(204, 153, 255));
        jButton3.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jButton3.setText("Browse");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel3.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 280, 110, 40));

        jLabel8.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jLabel8.setText("Password:");
        jPanel3.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 30, 80, 40));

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
        jPanel3.add(lbl_eye, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 30, 30, 40));

        jPasswordField1.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jPanel3.add(jPasswordField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 30, 210, 40));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 730, 400));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 730, 460));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jTextField2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField2ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
                                       
    String name = jTextField1.getText().trim();
    String email = jTextField2.getText().trim();
    String contact = jTextField3.getText().trim();
    String status = jComboBox1.getSelectedItem().toString(); // <--- Siguroa nga nakuha ang "Active"
    String role = "Foster Parent"; 
    String pass = new String(jPasswordField1.getPassword());
    
    if(name.isEmpty() || email.isEmpty() || contact.isEmpty()){
        javax.swing.JOptionPane.showMessageDialog(this, "All fields are required!");
        return;
    }

    try {
        config.config conf = new config.config();
        
        // 1. I-hash ang password
        String hashedPassword = main.utils.hashPassword(pass);
        
        if (jButton1.getText().equalsIgnoreCase("Update")) {
            // --- LOGIC PARA SA UPDATE ---
            // Siguroa nga ang order sa ? motukma sa parameters sa executeUpdate
            String sql = "UPDATE tbl_account SET full_name = ?, email = ?, contact = ?, status = ?, pass = ?, u_image = ? WHERE u_id = ?";
            
            // Gamita ang executeUpdate (mas luwas ug sigurado nga mo-save)
            conf.executeUpdate(sql, name, email, contact, status, hashedPassword, destination, adopterId);
            
            javax.swing.JOptionPane.showMessageDialog(this, "Foster Parent Updated Successfully!");
        } else {
            // --- LOGIC PARA SA INSERT ---
            String sql = "INSERT INTO tbl_account (full_name, email, contact, status, role, pass, u_image) VALUES (?, ?, ?, ?, ?, ?, ?)";
            
            conf.executeUpdate(sql, name, email, contact, status, role, hashedPassword, destination);
            
            javax.swing.JOptionPane.showMessageDialog(this, "Foster Parent Added Successfully!");
        }

        // REDIRECT LOGIC
        if (this.accessRole.equals("Staff")) {
            new staff.adopters().setVisible(true);
        } else {
            new admin.adoptersDashboard().setVisible(true);
        }
        this.dispose();

    } catch(Exception ex) {
        System.out.println("Error saving to database: " + ex.getMessage());
        javax.swing.JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage());
    }




    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
   
    // 1. Show a confirmation dialog
    int confirm = javax.swing.JOptionPane.showConfirmDialog(
        this, 
        "Are you sure you want to cancel? Any unsaved changes will be lost.", 
        "Cancel Confirmation", 
        javax.swing.JOptionPane.YES_NO_OPTION,
        javax.swing.JOptionPane.QUESTION_MESSAGE
    );

    // 2. If the user clicks 'YES'
    if (confirm == javax.swing.JOptionPane.YES_OPTION) {
        
        // DINHI NATO USABON: I-check nato ang role sa nka-login
        if (this.accessRole.equals("Staff")) {
            // Kung Staff, mobalik sa Staff Adopters page
            new staff.adopters().setVisible(true); 
        } else {
            // Kung Admin, mobalik sa Admin Adopters Dashboard
            new admin.adoptersDashboard().setVisible(true);
        }
        
        // Isira ang current nga form
        this.dispose();
    }


    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
                                        
    javax.swing.JFileChooser fileChooser = new javax.swing.JFileChooser();
    int result = fileChooser.showOpenDialog(null);
    
    // Kinahanglan APPROVE_OPTION, dili APPROVE_MESSAGE
    if (result == javax.swing.JFileChooser.APPROVE_OPTION) {
        java.io.File selectedFile = fileChooser.getSelectedFile();
        destination = selectedFile.getAbsolutePath();
        
        // I-display ang image
        jLabel7.setIcon(resizeImage(destination, null));
        System.out.println("Selected Image: " + destination);
    }


    }//GEN-LAST:event_jButton3ActionPerformed

    private void lbl_eyeMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl_eyeMousePressed
                     // Inig pislit sa mata, ipakita ang password
    
    jPasswordField1.setEchoChar((char)0);
    // Usba ang icon ngadto sa abli nga mata
    lbl_eye.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/eye open.png"))); 
    }//GEN-LAST:event_lbl_eyeMousePressed

    private void lbl_eyeMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl_eyeMouseReleased
                                                        
    // Inig buhi sa mouse, itago balik ang password
    
    jPasswordField1.setEchoChar('•');
    
    // Ibalik ang icon sa sirado nga mata
    lbl_eye.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/eye close.png")));
    }//GEN-LAST:event_lbl_eyeMouseReleased

    private void formWindowActivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowActivated
       if (UserSession.getName() == null || UserSession.getName().isEmpty()) {
        javax.swing.JOptionPane.showMessageDialog(this, "Please log in first");
        new landingForm().setVisible(true);  
        this.dispose();  
        return;  // exit the method, no need for inner if
    }

    }//GEN-LAST:event_formWindowActivated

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
            java.util.logging.Logger.getLogger(addAdopters.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(addAdopters.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(addAdopters.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(addAdopters.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new addAdopters().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    public javax.swing.JComboBox<String> jComboBox1;
    public javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    public javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPasswordField jPasswordField1;
    public javax.swing.JTextField jTextField1;
    public javax.swing.JTextField jTextField2;
    public javax.swing.JTextField jTextField3;
    private javax.swing.JLabel lbl_eye;
    // End of variables declaration//GEN-END:variables
}
