/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package staff;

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
        displayLogs();
      // I-set ang auto resize mode sa OFF para mugawas ang horizontal scrollbar kung gikinahangla
    jTable1.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
    jTable2.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
    resizeColumnWidth(jTable1);
    resizeColumnWidth(jTable2);
}

public void resizeColumnWidth(javax.swing.JTable table) {
    final javax.swing.table.TableColumnModel columnModel = table.getColumnModel();
    for (int column = 0; column < table.getColumnCount(); column++) {
        int width = 100; // Minimum width
        for (int row = 0; row < table.getRowCount(); row++) {
            javax.swing.table.TableCellRenderer renderer = table.getCellRenderer(row, column);
            java.awt.Component comp = table.prepareRenderer(renderer, row, column);
            width = Math.max(comp.getPreferredSize().width + 1, width);
        }
        if (width > 300) width = 300; // Maximum width para dili ra sad sobra ka lapad

        columnModel.getColumn(column).setPreferredWidth(width);
    }

java.awt.Font tabFont = new java.awt.Font("Times New Roman", java.awt.Font.PLAIN, 14);
jTabbedPane1.setFont(tabFont); // Para sa Surrender History tab
jTabbedPane2.setFont(tabFont); // Para sa Adoption History tab

    javax.swing.table.DefaultTableCellRenderer centerRenderer = new javax.swing.table.DefaultTableCellRenderer();

    centerRenderer.setHorizontalAlignment(javax.swing.JLabel.CENTER);

    ((javax.swing.table.DefaultTableCellRenderer)jTable1.getTableHeader().getDefaultRenderer())

        .setHorizontalAlignment(javax.swing.JLabel.CENTER);
    for (int i = 0; i < jTable1.getColumnCount(); i++) {

        jTable1.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);

    }
    ((javax.swing.table.DefaultTableCellRenderer)jTable2.getTableHeader().getDefaultRenderer())

        .setHorizontalAlignment(javax.swing.JLabel.CENTER);
    for (int i = 0; i < jTable2.getColumnCount(); i++) {
        jTable2.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);

    }
    // --- FONT SETTING (Times New Roman) ---

    java.awt.Font trnFont = new java.awt.Font("Times New Roman", java.awt.Font.PLAIN, 14);
    jTable1.getTableHeader().setFont(trnFont);
    jTable2.getTableHeader().setFont(trnFont);

    }



 public void displayLogs() {
    config.config conf = new config.config();
    try {
        // --- Setting Font for Tables ---
        java.awt.Font trnFont = new java.awt.Font("Times New Roman", java.awt.Font.PLAIN, 14);
        jTable1.setFont(trnFont);
        jTable2.setFont(trnFont);
        
        // --- 1. SURRENDER HISTORY LOGIC ---
        String sqlSurrender = "SELECT s.s_id, u.full_name, s.s_name, s.s_breed, s.s_date, s.s_status " +
                             "FROM tbl_surrender s " +
                             "JOIN tbl_account u ON s.u_id = u.u_id";
        
        java.sql.ResultSet rs1 = conf.getRecords(sqlSurrender);
        javax.swing.table.DefaultTableModel model1 = (javax.swing.table.DefaultTableModel) jTable1.getModel();
        model1.setRowCount(0);
        
        while (rs1.next()) {
            model1.addRow(new Object[]{
                rs1.getInt("s_id"), rs1.getString("full_name"), rs1.getString("s_name"),
                rs1.getString("s_breed"), rs1.getString("s_date"), rs1.getString("s_status")
            });
        }

        // --- 2. ADOPTION HISTORY LOGIC ---
        String sqlAdoption = "SELECT a.application_id, u.full_name, d.name, d.breed, a.application_date " +
                            "FROM tbl_applications a " +
                            "JOIN tbl_account u ON a.adopter_id = u.u_id " +
                            "JOIN tbl_Dogs d ON a.dog_id = d.dog_id";
        
        java.sql.ResultSet rs2 = conf.getRecords(sqlAdoption);
        javax.swing.table.DefaultTableModel model2 = (javax.swing.table.DefaultTableModel) jTable2.getModel();
        model2.setRowCount(0);
        
        while (rs2.next()) {
            model2.addRow(new Object[]{
                rs2.getInt("application_id"), rs2.getString("full_name"), rs2.getString("name"),
                rs2.getString("breed"), rs2.getString("application_date")
            });
        }
    } catch (Exception e) {
        System.out.println("Error Loading Logs: " + e.getMessage());
    }
}
 
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jTabbedPane2 = new javax.swing.JTabbedPane();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();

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
        jLabel1.setText("TRANSACTION LOGS");
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 710, 60));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 720, 60));

        jTable1.setBackground(new java.awt.Color(204, 153, 255));
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Owner Name", "Dog Name ", "Breed", "Date", "Status"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jTabbedPane1.addTab("Surrender History", jScrollPane1);

        jPanel1.add(jTabbedPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 360, 400));

        jTable2.setBackground(new java.awt.Color(204, 153, 255));
        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Adopter Name", "Dog Name", "Breed", "Date Adopted"
            }
        ));
        jScrollPane2.setViewportView(jTable2);

        jTabbedPane2.addTab("Adoption History", jScrollPane2);

        jPanel1.add(jTabbedPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 60, 350, 400));

        jButton2.setBackground(new java.awt.Color(204, 153, 255));
        jButton2.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jButton2.setText("Generate Receipt");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 460, 160, 40));

        jButton3.setBackground(new java.awt.Color(204, 153, 255));
        jButton3.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jButton3.setText("Generate Certificate");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 460, 180, 40));

        jButton1.setBackground(new java.awt.Color(204, 153, 255));
        jButton1.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jButton1.setText("Back ");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 460, 100, 40));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 710, 510));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
   int row = jTable1.getSelectedRow(); 

if (row == -1) {
    javax.swing.JOptionPane.showMessageDialog(this, "Please select a record from the table first!");
} else {
    // 1. Siguraduha nga saktong class name (ReceiptFrame) ang imong gamit
    ReportsFrame rcp = new ReportsFrame(); 
    
    // 2. I-pasa ang data sa mga "DATA LABELS" (ang mga blank labels tapad sa titles)
    // Pananglitan: rcp.lbl_id, rcp.lbl_name...
    try {
        rcp.lbl_id.setText(jTable1.getValueAt(row, 0).toString());     // Transaction ID
        rcp.lbl_owner.setText(jTable1.getValueAt(row, 1).toString());  // Foster Parent
        rcp.lbl_dog.setText(jTable1.getValueAt(row, 2).toString());    // Dog Name
        rcp.lbl_breed.setText(jTable1.getValueAt(row, 3).toString());  // Breed
        rcp.lbl_date.setText(jTable1.getValueAt(row, 4).toString());   // Date
        
        rcp.setVisible(true);
    } catch (Exception e) {
        javax.swing.JOptionPane.showMessageDialog(this, "Error passing data: " + e.getMessage());
    }
}
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
                                          
    int row = jTable2.getSelectedRow(); 

    if (row == -1) {
        javax.swing.JOptionPane.showMessageDialog(this, "Please select a record from the table first!");
    } else {
        try {
            CertificateFrame cert = new CertificateFrame(); 
            
            // 1. Kuhaa ang full date string gikan sa jTable2
            String fullDate = jTable2.getValueAt(row, 4).toString(); 
            
            // 2. Split nato gamit ang space (" ") aron makuha lang ang date (index 0)
            // Example: "2026-02-28 04:01:59" mahimong "2026-02-28"
            String dateOnly = fullDate.split(" ")[0]; 
            
            cert.lbl_adopter.setText(jTable2.getValueAt(row, 1).toString().toUpperCase());
            cert.lbl_dogname.setText(jTable2.getValueAt(row, 2).toString());
            
            // 3. I-set ang date nga wala nay time
            cert.lbl_date.setText(dateOnly); 
            
            cert.setLocationRelativeTo(null); 
            cert.setVisible(true);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

  
        
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
       staffacc acc = new staffacc();
        acc.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton1ActionPerformed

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
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTabbedPane jTabbedPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    // End of variables declaration//GEN-END:variables
}
