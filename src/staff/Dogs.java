/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package staff;

import java.awt.Color;
import java.sql.ResultSet;
import javax.swing.table.DefaultTableModel;
import main.UserSession;
import main.landingForm;

/**
 *
 * @author elinapajo
 */
public class Dogs extends javax.swing.JFrame {

    /**
     * Creates new form Dogs
     */
   public Dogs(String filterQuery) {
        initComponents();
        setupSidebar();
        setActive(jLabel4);
        
        // 1. I-set ang Table Model
        DogTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] { "ID", "Photo", "Dog Name", "Actions" }
        ));

        // 2. I-apply ang Styling
        styleComboBox(jComboBox1);
        
        // 3. Table Appearance
        DogTable.setSelectionBackground(Color.WHITE);
        DogTable.setSelectionForeground(Color.BLACK);
        DogTable.setFocusable(false);
        DogTable.setBackground(java.awt.Color.WHITE);
        DogTable.setGridColor(new java.awt.Color(240, 240, 240));
        DogTable.setRowHeight(50);
        jScrollPane1.getViewport().setBackground(java.awt.Color.WHITE);
        
        // Column Widths
        DogTable.getColumnModel().getColumn(0).setPreferredWidth(50);
        DogTable.getColumnModel().getColumn(1).setPreferredWidth(100);
        DogTable.getColumnModel().getColumn(2).setPreferredWidth(250);
        DogTable.getColumnModel().getColumn(3).setPreferredWidth(165);

        // Header Styling
        javax.swing.table.JTableHeader header = DogTable.getTableHeader();
        javax.swing.table.DefaultTableCellRenderer headerRenderer = (javax.swing.table.DefaultTableCellRenderer) header.getDefaultRenderer();
        headerRenderer.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        header.setFont(new java.awt.Font("Times New Roman", java.awt.Font.PLAIN, 14));

        // ✅ PAGTAWAG SA DATA: Gamiton ang filter query kung naa, kung wala, default display
        if (filterQuery != null) {
            displayData(filterQuery);
        } else {
            displayData(null); 
        }
    }

    // Default Constructor (Kinahanglan gihapon ni para sa normal nga pag-open)
    public Dogs() {
        this(null);
    
}
     private void styleComboBox(javax.swing.JComboBox combo) {
    combo.setBackground(java.awt.Color.WHITE);
    combo.setForeground(java.awt.Color.BLACK);
    combo.setFont(new java.awt.Font("Times New Roman", 0, 14));

    // ✅ remove violet border
    combo.setBorder(javax.swing.UIManager.getBorder("ComboBox.border"));
}
     private void setupSidebar() {
     
    javax.swing.JLabel[] labels = {
        jLabel3, jLabel4, jLabel5, jLabel6,
        jLabel7, jLabel8 
    };

    for (javax.swing.JLabel lbl : labels) {
        lbl.setOpaque(false); // 👈 NO background initially
        lbl.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    }
}

   private void resetSidebar() {
    javax.swing.JLabel[] labels = {
        jLabel3, jLabel4, jLabel5, jLabel6,
        jLabel7, jLabel8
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
public void displayData(String manualQuery) {
 
    try {
        config.config conf = new config.config();
        String baseSql;
        String searchText = jTextField1.getText().trim();

        // STEP 1: Pilia ang Base SQL
        if (manualQuery != null) {
            baseSql = manualQuery;
        } else {
            String statusFilter = jComboBox1.getSelectedItem().toString();
            if (statusFilter.equals("Surrendered")) {
                baseSql = "SELECT s_id AS dog_id, s_name AS name, s_photo AS photo, 'SurrenderTable' AS origin FROM tbl_surrender";
            } else if (statusFilter.equals("Adopted")) {
                baseSql = "SELECT dog_id, name, photo, 'DogsTable' AS origin FROM tbl_Dogs WHERE status = 'Adopted'";
            } else if (statusFilter.equals("All Dogs")) {
                // Sa UNION ALL, ang column names sa UNA nga SELECT statement maoy sundon sa SQLite
                baseSql = "SELECT dog_id, name, photo, 'DogsTable' AS origin FROM tbl_Dogs " +
                          "UNION ALL " +
                          "SELECT s_id, s_name, s_photo, 'SurrenderTable' FROM tbl_surrender";
            } else {
                baseSql = "SELECT dog_id, name, photo, 'DogsTable' AS origin FROM tbl_Dogs";
            }
        }

        // STEP 2: I-wrap ang tanan sa "tempTable" para sigurado nga naay 'origin' column
        String finalQuery = "SELECT * FROM (" + baseSql + ") AS tempTable";
        
        if (!searchText.isEmpty()) {
            finalQuery += " WHERE name LIKE '%" + searchText + "%'";
        }

        ResultSet rs = conf.getRecords(finalQuery);
        DefaultTableModel model = (DefaultTableModel) DogTable.getModel();
        model.setRowCount(0);

        while (rs.next()) {
            // Diri dapit ang Line 155 nimo. Karon, sigurado na nga naay 'origin' sa ResultSet.
            int id = rs.getInt("dog_id");
            String name = rs.getString("name");
            String photoPath = rs.getString("photo");
            String origin = rs.getString("origin"); 

            // ... (imong icon logic) ...
            javax.swing.ImageIcon icon = null;
            if (photoPath != null && !photoPath.isEmpty()) {
                java.io.File imgFile = new java.io.File(photoPath);
                if (imgFile.exists()) {
                    icon = new javax.swing.ImageIcon(new javax.swing.ImageIcon(photoPath)
                        .getImage().getScaledInstance(45, 45, java.awt.Image.SCALE_SMOOTH));
                }
            }

            if ("SurrenderTable".equals(origin)) {
                name = "<html>" + name + " <b style='color:red;'>(Surrendered)</b></html>";
            }

            model.addRow(new Object[]{id, icon, name, "Update Status"});
        }
 
        // (Imong existing table renderers diri...)
        
  



            // --- RENDERERS ---
            DogTable.getColumnModel().getColumn(1).setCellRenderer(new javax.swing.table.DefaultTableCellRenderer() {
                @Override
                public void setValue(Object value) {
                    if (value instanceof javax.swing.ImageIcon) {
                        setIcon((javax.swing.ImageIcon) value);
                        setText("");
                        setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
                    } else {
                        setIcon(null);
                        super.setValue(value);
                    }
                }
            });

            DogTable.getColumnModel().getColumn(3).setCellRenderer(new javax.swing.table.DefaultTableCellRenderer() {
                @Override
                public java.awt.Component getTableCellRendererComponent(javax.swing.JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                    super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                    if (value != null) {
                       setText("<html><body style='font-family:Times New Roman; color:#6F42C1;'>" + value.toString() + "</body></html>");
                    }
                    setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
                    setBackground(java.awt.Color.WHITE);
                    setBorder(null);
                    return this;
                }
            });

            javax.swing.table.DefaultTableCellRenderer center = new javax.swing.table.DefaultTableCellRenderer();
            center.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
            DogTable.getColumnModel().getColumn(0).setCellRenderer(center);
            DogTable.getColumnModel().getColumn(2).setCellRenderer(center);
            DogTable.setFont(new java.awt.Font("Times New Roman", java.awt.Font.PLAIN, 14));

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
 public void filterByInjured() {
    // Gi-combine ang tbl_Dogs ug tbl_surrender gamit ang UNION ALL
    // Siguruha nga ang 'health_status' column anaa sa duha ka tables
    String query = "SELECT dog_id AS dog_id, name AS name, photo AS photo, 'DogsTable' AS origin FROM tbl_Dogs WHERE health_status = 'Injured' " +
                   "UNION ALL " +
                   "SELECT s_id AS dog_id, s_name AS name, s_photo AS photo, 'SurrenderTable' AS origin FROM tbl_surrender WHERE s_healthstat = 'Injured'";
    
    displayData(query);
}

public void filterByNeedsVaccination() {
    // Kinahanglan i-include ang 'DogsTable' AS origin
    String query = "SELECT dog_id, name, photo, 'DogsTable' AS origin FROM tbl_Dogs WHERE health_status IN ('Healthy', 'Injured')";
    displayData(query);
}

public void filterByHealthyAndReady() {
    // Siguroa nga 'DogsTable' ang alias para consistent sa imong logic sa displayData
    String sql = "SELECT dog_id, name, photo, 'DogsTable' AS origin FROM tbl_Dogs WHERE health_status = 'Vaccinated'";
    displayData(sql); 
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
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        DogTable = new javax.swing.JTable();
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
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
        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/home-page (1).png"))); // NOI18N
        jLabel3.setText("Dashboard");
        jLabel3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel3MouseClicked(evt);
            }
        });
        jPanel3.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 90, 160, 30));

        jLabel4.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw.png"))); // NOI18N
        jLabel4.setText("Dogs");
        jLabel4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel4MouseClicked(evt);
            }
        });
        jPanel3.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(-30, 140, 190, 30));

        jLabel5.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/google-forms.png"))); // NOI18N
        jLabel5.setText("Adoption Request");
        jLabel5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel5MouseClicked(evt);
            }
        });
        jPanel3.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 190, 160, 30));

        jLabel6.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw-print.png"))); // NOI18N
        jLabel6.setText("Surrender Requests");
        jLabel6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel6MouseClicked(evt);
            }
        });
        jPanel3.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 240, 160, 30));

        jLabel7.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/love.png"))); // NOI18N
        jLabel7.setText("Adopters");
        jLabel7.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel7MouseClicked(evt);
            }
        });
        jPanel3.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, 290, 170, 30));

        jLabel8.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/user (1).png"))); // NOI18N
        jLabel8.setText("Account");
        jLabel8.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel8MouseClicked(evt);
            }
        });
        jPanel3.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, 430, 170, 30));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 160, 460));

        DogTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Photo", "Dog Name", "Actions"
            }
        ));
        DogTable.setToolTipText("");
        DogTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                DogTableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(DogTable);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 60, 530, 390));

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All Dogs", "Surrendered", "Adopted" }));
        jComboBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox1ActionPerformed(evt);
            }
        });
        jPanel1.add(jComboBox1, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 20, 120, 30));

        jLabel2.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jLabel2.setText("Filter: ");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 20, 90, 30));

        jTextField1.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jTextField1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jTextField1KeyReleased(evt);
            }
        });
        jPanel1.add(jTextField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 20, 190, 30));

        jLabel1.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jLabel1.setText("Search: ");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 20, 90, 30));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 710, 460));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel3MouseClicked
          resetSidebar();
      setActive(jLabel3);
        jLabel3.setOpaque(true);
        jLabel3.setBackground(java.awt.Color.WHITE);
        staffdashboard staffDash = new staffdashboard();
        staffDash.setVisible(true);

        this.dispose();
    }//GEN-LAST:event_jLabel3MouseClicked

    private void jLabel4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel4MouseClicked
          resetSidebar();
      setActive(jLabel4);
        jLabel4.setOpaque(true);
        jLabel4.setBackground(java.awt.Color.WHITE);
    }//GEN-LAST:event_jLabel4MouseClicked

    private void jLabel5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel5MouseClicked
          resetSidebar();
      setActive(jLabel5);
        jLabel5.setOpaque(true);
        jLabel5.setBackground(java.awt.Color.WHITE);
        adoptreq staffreq = new adoptreq();
        staffreq.setVisible(true);

        this.dispose();
    }//GEN-LAST:event_jLabel5MouseClicked

    private void jLabel6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel6MouseClicked
          resetSidebar();
      setActive(jLabel6);
        jLabel6.setOpaque(true);
        jLabel6.setBackground(java.awt.Color.WHITE);
        surrender staffsurr = new surrender();
        staffsurr.setVisible(true);

        this.dispose();
    }//GEN-LAST:event_jLabel6MouseClicked

    private void jLabel7MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel7MouseClicked
          resetSidebar();
      setActive(jLabel7);
        jLabel7.setOpaque(true);
        jLabel7.setBackground(java.awt.Color.WHITE);
         adopters staffadopt = new adopters();
        staffadopt.setVisible(true);

        this.dispose();

    }//GEN-LAST:event_jLabel7MouseClicked

    private void jLabel8MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel8MouseClicked
          resetSidebar();
      setActive(jLabel8);
        jLabel8.setOpaque(true);
        jLabel8.setBackground(java.awt.Color.WHITE);

        staffacc acc = new staffacc();
        acc.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jLabel8MouseClicked

    private void DogTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_DogTableMouseClicked
                                     
    int row = DogTable.getSelectedRow();
    int col = DogTable.getSelectedColumn();
    
    if (col == 3) { // Actions column ("Update Status")
        String nameValue = DogTable.getValueAt(row, 2).toString();

        // ❌ Check kung Surrendered pa ba
        if (nameValue.contains("(Surrendered)")) {
            javax.swing.JOptionPane.showMessageDialog(this, 
                "Wait for Admin Approval.\nThis dog's profile is still being reviewed by the Admin.", 
                "Action Not Allowed", 
                javax.swing.JOptionPane.INFORMATION_MESSAGE);
            return; // Dili mo-proceed sa edit form
        }

        // ✅ Kung Approved na (naa na sa tbl_Dogs), proceed sa Edit Form
        try {
            int dogId = Integer.parseInt(DogTable.getValueAt(row, 0).toString());
            admin.editDogform staffEdit = new admin.editDogform(dogId);
            
            staffEdit.accessRole = "Staff"; 
            staffEdit.setStaffMode(); // Siguroa nga gi-disable nimo ang delete button sa staff mode
            staffEdit.setVisible(true);
            this.dispose(); 
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }



    }//GEN-LAST:event_DogTableMouseClicked

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed
      displayData(null);
    }//GEN-LAST:event_jComboBox1ActionPerformed

    private void jTextField1KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField1KeyReleased
    displayData(null);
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
            java.util.logging.Logger.getLogger(Dogs.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Dogs.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Dogs.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Dogs.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Dogs().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable DogTable;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextField1;
    // End of variables declaration//GEN-END:variables
}
