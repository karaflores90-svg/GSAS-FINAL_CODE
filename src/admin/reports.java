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
public class reports extends javax.swing.JFrame {

    /**
     * Creates new form reports
     */
    public reports() {
    initComponents();
    
    // --- KINI ANG IDUGANG PARA MAPADAK-AN ANG COLUMN WIDTH ---
    if (jTable1.getColumnCount() >= 5) {
        // I-set ang preferred width sa "Approved By" column (Column Index 4)
        jTable1.getColumnModel().getColumn(4).setPreferredWidth(180); 
        
        // Pwede sab nimo gamay-an ang ID column para naay space ang uban
        jTable1.getColumnModel().getColumn(0).setPreferredWidth(30); 
    }
    // Gi-reorder: Adopter Name -> Status -> Approved By -> Date Approved
    String[] columnNames = {"ID", "Dog Name", "Adopter Name", "Status", "Approved By", "Date Approved"};
    javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel(columnNames, 0);
    jTable1.setModel(model);
    
    displayData(); 
    centerTableContents();

    
    // 3. I-center ang columns
    ((javax.swing.table.DefaultTableCellRenderer)jTable1.getTableHeader().getDefaultRenderer())
            .setHorizontalAlignment(javax.swing.JLabel.CENTER);
            
    javax.swing.table.DefaultTableCellRenderer centerRenderer = new javax.swing.table.DefaultTableCellRenderer();
    centerRenderer.setHorizontalAlignment(javax.swing.JLabel.CENTER);
    for(int i = 0; i < jTable1.getColumnCount(); i++){
        jTable1.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
    
}

    }
    
  public void displayData() {
    config.config dbc = new config.config(); 
    
   String sql = "SELECT a.application_id AS 'ID', "
           + "d.name AS 'Dog Name', "
           + "u.full_name AS 'Adopter', "
           + "a.status AS 'Status', "
           + "IFNULL((CASE WHEN s.role = 'Admin' THEN 'Admin_' ELSE 'Staff_' END || s.full_name), 'System/N/A') AS 'Approved By', " 
           + "a.application_date AS 'Date Approved' "
           + "FROM tbl_applications a "
           + "JOIN tbl_Dogs d ON a.dog_id = d.dog_id "
           + "JOIN tbl_account u ON a.adopter_id = u.u_id "
           + "LEFT JOIN tbl_account s ON a.approved_by = s.u_id "
           + "WHERE a.status = 'Approved'";
    
    // 1. I-load ang data
    dbc.displayData(sql, jTable1);
    
    // 2. I-center ang contents
    centerTableContents();
    applyTableStyle();

   jTable1.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
   
    if (jTable1.getColumnCount() >= 5) {
         // I-off para mo-sunod sa imong gusto nga size
        
        jTable1.getColumnModel().getColumn(0).setPreferredWidth(50);  // ID
        jTable1.getColumnModel().getColumn(1).setPreferredWidth(100); // Dog Name
        jTable1.getColumnModel().getColumn(2).setPreferredWidth(150); // Adopter
        jTable1.getColumnModel().getColumn(3).setPreferredWidth(100); // Status
        jTable1.getColumnModel().getColumn(4).setPreferredWidth(140); // Approved By (GIPALAPAD GYUD)
        jTable1.getColumnModel().getColumn(5).setPreferredWidth(155); // Date
    }

}
    
    public void centerTableContents() {
    ((javax.swing.table.DefaultTableCellRenderer)jTable1.getTableHeader().getDefaultRenderer())
            .setHorizontalAlignment(javax.swing.JLabel.CENTER);

    javax.swing.table.DefaultTableCellRenderer centerRenderer = new javax.swing.table.DefaultTableCellRenderer();
    centerRenderer.setHorizontalAlignment(javax.swing.JLabel.CENTER);
    
    for(int i = 0; i < jTable1.getColumnCount(); i++){
        jTable1.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
    }
}
    
    private void applyTableStyle() {
    // 1. Font ug Alignment para sa Table Header
    jTable1.getTableHeader().setFont(new java.awt.Font("Times New Roman", java.awt.Font.PLAIN, 14));
    ((javax.swing.table.DefaultTableCellRenderer)jTable1.getTableHeader().getDefaultRenderer())
            .setHorizontalAlignment(javax.swing.JLabel.CENTER);

    // 2. Font para sa sulod sa Table
    jTable1.setFont(new java.awt.Font("Times New Roman", java.awt.Font.PLAIN, 14));
    jTable1.setRowHeight(25);

    // 3. Center Alignment para sa tanan data
    javax.swing.table.DefaultTableCellRenderer centerRenderer = new javax.swing.table.DefaultTableCellRenderer();
    centerRenderer.setHorizontalAlignment(javax.swing.JLabel.CENTER);
    
    for (int i = 0; i < jTable1.getColumnCount(); i++) {
        jTable1.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
    }
    
    // 4. I-maintain ang Column Widths
    if (jTable1.getColumnCount() >= 6) {
        jTable1.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        jTable1.getColumnModel().getColumn(0).setPreferredWidth(50);  // ID
        jTable1.getColumnModel().getColumn(1).setPreferredWidth(100); // Dog Name
        jTable1.getColumnModel().getColumn(2).setPreferredWidth(150); // Adopter
        jTable1.getColumnModel().getColumn(3).setPreferredWidth(100); // Status
        jTable1.getColumnModel().getColumn(4).setPreferredWidth(140); // Approved By
        jTable1.getColumnModel().getColumn(5).setPreferredWidth(155); // Date Approved
    }
}
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jTextField1 = new javax.swing.JTextField();
        jButton3 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jButton5 = new javax.swing.JButton();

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
        jLabel1.setText("ADOPTION TRANSACTIONS REPORTS");
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 5, 710, 40));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 720, 50));

        jButton1.setBackground(new java.awt.Color(204, 153, 255));
        jButton1.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jButton1.setText("Print Reports");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 70, 130, 40));

        jButton2.setBackground(new java.awt.Color(204, 153, 255));
        jButton2.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jButton2.setText("Refresh");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 70, 110, 40));

        jTextField1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextField1KeyReleased(evt);
            }
        });
        jPanel1.add(jTextField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 70, 200, 40));

        jButton3.setBackground(new java.awt.Color(204, 153, 255));
        jButton3.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jButton3.setText("Search");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 70, 110, 40));

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 120, 700, 330));

        jButton5.setBackground(new java.awt.Color(204, 153, 255));
        jButton5.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jButton5.setText("Back");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 70, 110, 40));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 720, 460));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
                                             
    try {
        java.text.MessageFormat header = new java.text.MessageFormat("DOG SHELTER - ADOPTION TRANSACTION REPORT");
        java.text.MessageFormat footer = new java.text.MessageFormat("Page {0,number,integer}");
        
        // I-print ang sulod sa jTable1
        boolean complete = jTable1.print(javax.swing.JTable.PrintMode.FIT_WIDTH, header, footer);
        
        if (complete) {
            javax.swing.JOptionPane.showMessageDialog(this, "Printing Complete!", "Success", javax.swing.JOptionPane.INFORMATION_MESSAGE);
        }
    } catch (java.awt.print.PrinterException e) {
        javax.swing.JOptionPane.showMessageDialog(this, "Printer Error: " + e.getMessage());
    }

    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
      displayData();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
                                          
    accounts acc = new accounts();
    acc.setVisible(true);
    this.dispose();

    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
                                                                        
                                          
    config.config dbc = new config.config();
    String search = jTextField1.getText(); 
    
    // Gi-usab sab ang 's.u_type' ngadto sa 's.role' diri
    String sql = "SELECT a.application_id AS 'ID', d.name AS 'Dog Name', u.full_name AS 'Adopter', "
               + "a.status AS 'Status', "
               + "(CASE WHEN s.role = 'Admin' THEN 'Admin_' ELSE 'Staff_' END || s.full_name) AS 'Approved By', "
               + "a.application_date AS 'Date' "
               + "FROM tbl_applications a "
               + "JOIN tbl_Dogs d ON a.dog_id = d.dog_id "
               + "JOIN tbl_account u ON a.adopter_id = u.u_id "
               + "LEFT JOIN tbl_account s ON a.approved_by = s.u_id "
               + "WHERE a.status = 'Approved' AND (u.full_name LIKE '%"+search+"%' OR d.name LIKE '%"+search+"%')";
               
    dbc.displayData(sql, jTable1);
    centerTableContents();

    }//GEN-LAST:event_jButton3ActionPerformed

    private void jTextField1KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField1KeyReleased
                                              
    config.config dbc = new config.config();
    String search = jTextField1.getText().trim(); 
    
    // SQL query nga naggamit og 'search' variable
    String sql = "SELECT a.application_id AS 'ID', d.name AS 'Dog Name', u.full_name AS 'Adopter', "
               + "a.status AS 'Status', "
               + "IFNULL((CASE WHEN s.role = 'Admin' THEN 'Admin_' ELSE 'Staff_' END || s.full_name), 'System/N/A') AS 'Approved By', "
               + "a.application_date AS 'Date Approved' "
               + "FROM tbl_applications a "
               + "JOIN tbl_Dogs d ON a.dog_id = d.dog_id "
               + "JOIN tbl_account u ON a.adopter_id = u.u_id "
               + "LEFT JOIN tbl_account s ON a.approved_by = s.u_id "
               + "WHERE a.status = 'Approved' AND ("
               + "u.full_name LIKE '%" + search + "%' OR "
               + "d.name LIKE '%" + search + "%' OR "
               + "a.application_id LIKE '%" + search + "%')";
               
    // I-refresh ang table contents
    dbc.displayData(sql, jTable1);
    
    // I-center balik ang alignment sa table
    centerTableContents();
    applyTableStyle();
    
    // I-maintain ang column widths
    if (jTable1.getColumnCount() >= 5) {
        jTable1.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        jTable1.getColumnModel().getColumn(0).setPreferredWidth(50);  // ID
        jTable1.getColumnModel().getColumn(1).setPreferredWidth(100); // Dog Name
        jTable1.getColumnModel().getColumn(2).setPreferredWidth(150); // Adopter
        jTable1.getColumnModel().getColumn(3).setPreferredWidth(100); // Status
        jTable1.getColumnModel().getColumn(4).setPreferredWidth(140); // Approved By
        jTable1.getColumnModel().getColumn(5).setPreferredWidth(155); // Date
    }

    }//GEN-LAST:event_jTextField1KeyReleased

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
            java.util.logging.Logger.getLogger(reports.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(reports.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(reports.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(reports.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new reports().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField1;
    // End of variables declaration//GEN-END:variables
}
