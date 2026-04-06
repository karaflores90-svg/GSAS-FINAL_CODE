
package adopters;

import config.config;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;
import main.UserSession;


public class application extends javax.swing.JFrame {

    
    public application() {
        initComponents();
        setupSidebar();
        setActive(jLabel4);
        loadApplications();
    }
    
    private void setupSidebar() {
     
    javax.swing.JLabel[] labels = {
        jLabel6, jLabel3, jLabel4, jLabel5,
       jLabel8 
    };

    for (javax.swing.JLabel lbl : labels) {
        lbl.setOpaque(false); // 👈 NO background initially
        lbl.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    }
}

   private void resetSidebar() {
    javax.swing.JLabel[] labels = {
        jLabel6, jLabel3, jLabel4, jLabel5,
       jLabel8 
    };

    for (javax.swing.JLabel lbl : labels) {
        lbl.setOpaque(false);   // remove background
        lbl.repaint();
    }
}
 private void setActive(javax.swing.JLabel label) {
    resetSidebar();
    label.setOpaque(true);
    label.setBackground(java.awt.Color.WHITE);
    label.repaint();
}
 

public void loadApplications() {
    try {
        config conf = new config();
        int currentAdopterId = main.UserSession.getUId();
        
        if (currentAdopterId == 0) return;

        // SQL base sa tbl_account structure
        String sql = "SELECT app.application_id, dog.name AS dog_name, acc.full_name AS adopter_name, " +
                     "app.application_date, app.status " +
                     "FROM tbl_applications app " +
                     "INNER JOIN tbl_Dogs dog ON app.dog_id = dog.dog_id " +
                     "INNER JOIN tbl_account acc ON app.adopter_id = acc.u_id " +
                     "WHERE app.adopter_id = " + currentAdopterId;

        java.sql.ResultSet rs = conf.getRecords(sql);
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0); 
        
        // 1. --- STYLING PARA SA HEADERS ---
        javax.swing.table.JTableHeader header = jTable1.getTableHeader();
        header.setFont(new java.awt.Font("Times New Roman", java.awt.Font.PLAIN, 14));
        ((javax.swing.table.DefaultTableCellRenderer)header.getDefaultRenderer())
                .setHorizontalAlignment(javax.swing.JLabel.CENTER);

        // --- STYLING PARA SA TABLE ROWS (CENTERED) ---
        javax.swing.table.DefaultTableCellRenderer centerRenderer = new javax.swing.table.DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(javax.swing.JLabel.CENTER);
        jTable1.setFont(new java.awt.Font("Times New Roman", java.awt.Font.PLAIN, 14));
        
        // I-apply ang centering sa tanan columns
        for (int i = 0; i < jTable1.getColumnCount(); i++) {
            jTable1.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getInt("application_id"),
                rs.getString("dog_name"),     // Gikan sa tbl_Dogs.name
                rs.getString("adopter_name"), // Gikan sa tbl_account.full_name
                rs.getString("application_date"),
                rs.getString("status")
            });
        }
        // 3. --- TABLE SETTINGS (IMPORTANTE) ---
        // I-set kini sa OFF aron mo-sunod ang table sa atong Preferred Width
        jTable1.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);

      

        // 4. --- MANUALLY I-SET ANG WIDTH SA MATAG COLUMN ---
        // Index 0: Application ID
        jTable1.getColumnModel().getColumn(0).setPreferredWidth(100);
        // Index 1: Dog Name
        jTable1.getColumnModel().getColumn(1).setPreferredWidth(120);
        // Index 2: Foster Parent
        jTable1.getColumnModel().getColumn(2).setPreferredWidth(150);
        // Index 3: Date Applied (Kini ang palapdan nato aron makita tanan)
        jTable1.getColumnModel().getColumn(3).setPreferredWidth(200);
        // Index 4: Status
        jTable1.getColumnModel().getColumn(4).setPreferredWidth(100);

        // I-apply ang centering sa tanan columns
        for (int i = 0; i < jTable1.getColumnCount(); i++) {
            jTable1.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
    } catch (Exception ex) {
        ex.printStackTrace();
    }
}
public void searchApplications(String searchTerm) {
    try {
        config conf = new config();
        int currentAdopterId = main.UserSession.getUId();
        
        // SQL JOIN para makuha ang names imbes nga IDs base sa imong tables
        // Kini nga SQL ang gigamit sa imong searchApplications karon:
String sql = "SELECT app.application_id, dog.name AS dog_name, acc.full_name AS adopter_name, " +
             "app.application_date, app.status " +
             "FROM tbl_applications app " +
             "INNER JOIN tbl_Dogs dog ON app.dog_id = dog.dog_id " +
             "INNER JOIN tbl_account acc ON app.adopter_id = acc.u_id " +
             "WHERE app.adopter_id = " + currentAdopterId + 
             " AND (dog.name LIKE '%" + searchTerm + "%' OR app.status LIKE '%" + searchTerm + "%')";
        java.sql.ResultSet rs = conf.getRecords(sql);
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0); // Clear table una

        // I-set ang font sa table ngadto sa Times New Roman para sa search results
        jTable1.setFont(new java.awt.Font("Times New Roman", java.awt.Font.PLAIN, 12));

        while (rs.next()) {
    model.addRow(new Object[]{
        rs.getInt("application_id"),
        rs.getString("dog_name"),     // Kani ang mugawas sa "Dog Name" column
        rs.getString("adopter_name"), // Kani ang mugawas sa "Foster Parent" column
        rs.getString("application_date"),
        rs.getString("status")
    });
}
    } catch (Exception ex) {
        System.out.println("Search Error: " + ex.getMessage());
    }
}
  
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jTextField1 = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jButton2 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowActivated(java.awt.event.WindowEvent evt) {
                formWindowActivated(evt);
            }
        });
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel3.setBackground(new java.awt.Color(204, 153, 255));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw.png"))); // NOI18N
        jLabel3.setText("Browse Dogs");
        jLabel3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel3MouseClicked(evt);
            }
        });
        jPanel3.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 140, 160, 30));

        jLabel4.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/google-forms.png"))); // NOI18N
        jLabel4.setText("My Application");
        jLabel4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel4MouseClicked(evt);
            }
        });
        jPanel3.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 190, 160, 30));

        jLabel5.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/dog-walking.png"))); // NOI18N
        jLabel5.setText("Surrender Dog");
        jLabel5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel5MouseClicked(evt);
            }
        });
        jPanel3.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 240, 160, 30));

        jLabel6.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/home-page (1).png"))); // NOI18N
        jLabel6.setText("Dashboard");
        jLabel6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel6MouseClicked(evt);
            }
        });
        jPanel3.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 90, 160, 30));

        jLabel8.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/user (2).png"))); // NOI18N
        jLabel8.setText("Profile");
        jLabel8.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel8MouseClicked(evt);
            }
        });
        jPanel3.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 290, 160, 30));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 160, 470));

        jButton1.setBackground(new java.awt.Color(204, 153, 255));
        jButton1.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jButton1.setText("Add ");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 20, 70, 30));

        jButton3.setBackground(new java.awt.Color(204, 153, 255));
        jButton3.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jButton3.setText("Delete");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 20, 80, 30));

        jTextField1.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        jTextField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField1ActionPerformed(evt);
            }
        });
        jTextField1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextField1KeyReleased(evt);
            }
        });
        jPanel1.add(jTextField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 20, 160, 30));

        jScrollPane1.setBackground(new java.awt.Color(255, 255, 255));

        jTable1.setBackground(new java.awt.Color(204, 153, 255));
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Application ID", "Dog Name", "Foster Parent", "Date Applied", "Status"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 60, 540, 400));

        jButton2.setBackground(new java.awt.Color(204, 153, 255));
        jButton2.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jButton2.setText("Surrender List");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 20, 140, 30));

        jLabel1.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jLabel1.setText("Search:");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 20, 70, 30));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 720, 470));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel3MouseClicked
         resetSidebar();
      setActive(jLabel3);
        jLabel3.setOpaque(true);
        jLabel3.setBackground(java.awt.Color.WHITE);
         browsedogs bd = new browsedogs();
        bd.setVisible(true);
          this.dispose();
    }//GEN-LAST:event_jLabel3MouseClicked

    private void jLabel4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel4MouseClicked
         resetSidebar();
      setActive(jLabel4);
        jLabel4.setOpaque(true);
        jLabel4.setBackground(java.awt.Color.WHITE);
        application appFrame = new application(); 
    appFrame.setVisible(true);
    this.dispose(); // I-close ang dashboard
    }//GEN-LAST:event_jLabel4MouseClicked

    private void jLabel5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel5MouseClicked
         resetSidebar();
      setActive(jLabel5);
        jLabel5.setOpaque(true);
        jLabel5.setBackground(java.awt.Color.WHITE);
        surrender adsurr = new surrender();
        adsurr.setVisible(true);
          this.dispose();
    }//GEN-LAST:event_jLabel5MouseClicked

    private void jLabel6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel6MouseClicked
         resetSidebar();
      setActive(jLabel6);
        jLabel6.setOpaque(true);
        jLabel6.setBackground(java.awt.Color.WHITE);
        adoptersDashboard dashboardForm = new adoptersDashboard();
        dashboardForm.setVisible(true);
      this.dispose();
    }//GEN-LAST:event_jLabel6MouseClicked

    private void jLabel8MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel8MouseClicked
         resetSidebar();
      setActive(jLabel8);
        jLabel8.setOpaque(true);
        jLabel8.setBackground(java.awt.Color.WHITE);

        adopteracc profileForm = new adopteracc();
        profileForm.setVisible(true);

        // Optionally close the dashboard
        this.dispose();
    }//GEN-LAST:event_jLabel8MouseClicked

    private void formWindowActivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowActivated
        // TODO add your handling code here:
    }//GEN-LAST:event_formWindowActivated

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed

    browsedogs bd = new browsedogs();
    bd.setVisible(true);
    
    // I-close kining 'application' list frame
    this.dispose(); 

    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
                                     
    int row = jTable1.getSelectedRow();
    
    // 1. Check if a row is selected in the table
    if (row == -1) {
        javax.swing.JOptionPane.showMessageDialog(this, "Please select an application to delete!");
        return;
    }
    
    // 2. Retrieve the Application ID (Column 0) and the Status (Column 4)
    String appId = jTable1.getModel().getValueAt(row, 0).toString();
    String status = jTable1.getModel().getValueAt(row, 4).toString();
    
    // 3. Restriction: Prevent deletion if the status is "Approved"
    if (status.equalsIgnoreCase("Approved")) {
        javax.swing.JOptionPane.showMessageDialog(this, 
            "This application cannot be deleted because it has already been 'Approved' by the Admin.", 
            "Delete Denied", 
            javax.swing.JOptionPane.ERROR_MESSAGE);
        return;
    }
    
    // 4. Ask for user confirmation before proceeding
    int confirm = javax.swing.JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete or cancel this application?", 
            "Confirm Deletion", 
            javax.swing.JOptionPane.YES_NO_OPTION,
            javax.swing.JOptionPane.WARNING_MESSAGE);
    
    if (confirm == javax.swing.JOptionPane.YES_OPTION) {
        try {
            config conf = new config();
            java.sql.Connection conn = conf.getConnection();
            
            // 5. SQL Query to remove the record
            String sql = "DELETE FROM tbl_applications WHERE application_id = ?";
            java.sql.PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, appId);
            
            int result = pst.executeUpdate();
            
            if (result > 0) {
                javax.swing.JOptionPane.showMessageDialog(this, "Application successfully deleted!");
                // Refresh the table to show updated data
                loadApplications();
            }
            
            pst.close();
            conn.close();
            
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error deleting application: " + e.getMessage());
        }
    }


    }//GEN-LAST:event_jButton3ActionPerformed

    private void jTextField1KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField1KeyReleased
        searchApplications(jTextField1.getText());
    }//GEN-LAST:event_jTextField1KeyReleased

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
         adopters.surrenderList list = new adopters.surrenderList();
        list.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton2ActionPerformed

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
            java.util.logging.Logger.getLogger(application.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(application.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(application.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(application.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new application().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField1;
    // End of variables declaration//GEN-END:variables
}
