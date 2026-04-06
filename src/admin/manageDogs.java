/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package admin;

import java.sql.ResultSet;
import javax.swing.table.DefaultTableModel;
import main.UserSession;
import main.landingForm;

/**
 *
 * @author elinapajo
 */
public class manageDogs extends javax.swing.JFrame {

  private void styleComboBox(javax.swing.JComboBox combo) {
    combo.setBackground(java.awt.Color.WHITE);
    combo.setForeground(java.awt.Color.BLACK);
    combo.setFont(new java.awt.Font("Times New Roman", 0, 14));

    // ✅ remove violet border
    combo.setBorder(javax.swing.UIManager.getBorder("ComboBox.border"));
}

    public void loadDogs() {
    loadDogs("All Dogs"); // default load all dogs
}


    public manageDogs() {
        initComponents();
         setupSidebar();
        // ✅ STEP 1: Add "Origin" as a 5th column (Index 4)
        DogTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] { "ID", "Photo", "Dog Name", "Actions", "Origin" }
        ));

        // ✅ STEP 2: Hide the "Origin" column from the user
        DogTable.getColumnModel().getColumn(4).setMinWidth(0);
        DogTable.getColumnModel().getColumn(4).setMaxWidth(0);
        DogTable.getColumnModel().getColumn(4).setWidth(0);
              
  
         loadDogs();
        setActive(jLabel12);
         styleComboBox(jComboBox1);
         jComboBox1.setFocusable(false);
         
         jTextField1.addKeyListener(new java.awt.event.KeyAdapter() {
    @Override
    public void keyReleased(java.awt.event.KeyEvent evt) {
        String search = jTextField1.getText().trim();
        filterDogs(search);
    }
});
         jComboBox1.addActionListener(e -> {
    String selected = jComboBox1.getSelectedItem().toString();
    loadDogs(selected);
   });
         jScrollPane1.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
         jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
         
        DogTable.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);

    // Column widths
    DogTable.getColumnModel().getColumn(0).setPreferredWidth(50);  // ID
    DogTable.getColumnModel().getColumn(1).setPreferredWidth(100); // Photo
    DogTable.getColumnModel().getColumn(2).setPreferredWidth(250); // Name
    DogTable.getColumnModel().getColumn(3).setPreferredWidth(165); // Actions

    // ✅ CENTER HEADER TEXT
    javax.swing.table.JTableHeader header = DogTable.getTableHeader();
    javax.swing.table.DefaultTableCellRenderer headerRenderer =
            (javax.swing.table.DefaultTableCellRenderer) header.getDefaultRenderer();
    headerRenderer.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    
    // Table colors
DogTable.setBackground(java.awt.Color.WHITE);
DogTable.setForeground(java.awt.Color.BLACK);
DogTable.setGridColor(new java.awt.Color(220, 220, 220));

DogTable.setSelectionBackground(new java.awt.Color(230, 230, 250));
DogTable.setSelectionForeground(java.awt.Color.BLACK);

// Header colors
DogTable.getTableHeader().setBackground(java.awt.Color.WHITE);
DogTable.getTableHeader().setForeground(java.awt.Color.BLACK);
  header.setFont(new java.awt.Font("Times New Roman", java.awt.Font.PLAIN, 14));
  DogTable.setFont(new java.awt.Font("Times New Roman", java.awt.Font.PLAIN, 14));
// ScrollPane background
jScrollPane1.getViewport().setBackground(java.awt.Color.WHITE);

DogTable.addMouseListener(new java.awt.event.MouseAdapter() {
    @Override
    public void mouseClicked(java.awt.event.MouseEvent evt) {
        int row = DogTable.rowAtPoint(evt.getPoint());
        int col = DogTable.columnAtPoint(evt.getPoint());

        // 1. Validation: Kinahanglan Actions column (Index 3) ang gi-click
        if (row < 0 || col != 3) {
            return;
        }

        // 2. Safely get the ID and the Origin (Hidden Column 4)
        Object idObj = DogTable.getValueAt(row, 0);
        Object originObj = DogTable.getValueAt(row, 4); // Ang 'DogsTable' o 'SurrenderTable'

        if (idObj == null || originObj == null) {
            javax.swing.JOptionPane.showMessageDialog(null, 
                "Error: Could not retrieve record information.", "Selection Error", 0);
            return;
        }

        int dogId = (int) idObj;
        String origin = originObj.toString();

        // 3. Determine if Edit or Delete based on horizontal click position
        int colX = DogTable.getCellRect(row, col, true).x;
        int clickPos = evt.getX() - colX;
        int columnWidth = DogTable.getColumnModel().getColumn(col).getWidth();

        if (clickPos < columnWidth / 2) {
            // --- EDIT / REVIEW CLICKED ---
            if (origin.equals("SurrenderTable")) {
                // Kon surrender, ablihan ang review form (nga naay Approve button)
                admin.surrenderReviewForm review = new admin.surrenderReviewForm(dogId);
                review.setVisible(true);
                dispose(); // Close current frame
            } else {
                // Kon regular dog, ablihan ang normal edit form
                openEditForm(dogId);
            }
        } else {
            // --- DELETE CLICKED ---
            int confirm = javax.swing.JOptionPane.showConfirmDialog(
                null,
                "Are you sure you want to delete this record?",
                "Confirm Deletion",
                javax.swing.JOptionPane.YES_NO_OPTION,
                javax.swing.JOptionPane.WARNING_MESSAGE
            );

            if (confirm == javax.swing.JOptionPane.YES_OPTION) {
                try {
                    config.config conf = new config.config();
                    java.sql.Connection conn = conf.getConnection();
                    
                    // ✅ DYNAMIC DELETE: Mag-depende kung asa nga table
                    String tableName = (origin.equals("SurrenderTable")) ? "tbl_surrender" : "tbl_Dogs";
                    String idColumn = (origin.equals("SurrenderTable")) ? "s_id" : "dog_id";
                    
                    String sql = "DELETE FROM " + tableName + " WHERE " + idColumn + " = ?";
                    java.sql.PreparedStatement ps = conn.prepareStatement(sql);
                    ps.setInt(1, dogId);
                    
                    int result = ps.executeUpdate();
                    if (result > 0) {
                        javax.swing.JOptionPane.showMessageDialog(null, "Record deleted successfully.");
                        loadDogs(jComboBox1.getSelectedItem().toString()); // Refresh based on current filter
                    }

                    ps.close();
                    conn.close();
                } catch (Exception ex) {
                    javax.swing.JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
                    ex.printStackTrace();
                }
            }
        }
    }
});
    }
    
     
      private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {
    String selected = jComboBox1.getSelectedItem().toString();
    loadDogs(selected);
}
      

      
   private void setupSidebar() {
     
    javax.swing.JLabel[] labels = {
        jLabel11, jLabel12, jLabel13, jLabel14,
        jLabel15, jLabel16 
    };

    for (javax.swing.JLabel lbl : labels) {
        lbl.setOpaque(false); // 👈 NO background initially
        lbl.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    }
}
    private void resetSidebar() {
    javax.swing.JLabel[] labels = {
        jLabel11, jLabel12, jLabel13, jLabel14,
        jLabel15, jLabel16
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
public void loadDogs(String filter) {
    try {
        config.config conf = new config.config();
        String sql = "";
        
        // 1. SQL LOGIC: Depende sa gipili sa ComboBox
        if (filter.equalsIgnoreCase("Surrendered")) {
            sql = "SELECT s_id as id, s_photo as photo, s_name as name, 'SurrenderTable' as origin " +
                  "FROM tbl_surrender WHERE s_status = 'Pending'"; 
            
        } else if (filter.equalsIgnoreCase("Adopted")) {
            // ✅ Kuhaon ang mga dogs gikan sa tbl_Dogs nga Adopted na ang status
            sql = "SELECT dog_id as id, photo, name, 'DogsTable' as origin " +
                  "FROM tbl_Dogs WHERE status = 'Adopted'";
            
        } else if (filter.equalsIgnoreCase("All Dogs")) {
            sql = "SELECT dog_id as id, photo, name, 'DogsTable' as origin FROM tbl_Dogs " +
                  "UNION ALL " +
                  "SELECT s_id as id, s_photo as photo, s_name as name, 'SurrenderTable' as origin FROM tbl_surrender";
        } else {
            // Default (pananglitan 'Available' ra ang ipakita)
            sql = "SELECT dog_id as id, photo, name, 'DogsTable' as origin FROM tbl_Dogs WHERE status = 'Available'";
        }

        ResultSet rs = conf.getRecords(sql);
        DefaultTableModel model = (DefaultTableModel) DogTable.getModel();
        model.setRowCount(0);

        while (rs.next()) {
            String photoPath = rs.getString("photo"); 
            javax.swing.ImageIcon icon = null;

            if (photoPath != null && !photoPath.isEmpty()) {
                icon = new javax.swing.ImageIcon(
                    new javax.swing.ImageIcon(photoPath)
                        .getImage()
                        .getScaledInstance(45, 45, java.awt.Image.SCALE_SMOOTH)
                );
            }
            
            String origin = rs.getString("origin");
            String displayName = rs.getString("name");

            // ✅ I-check gihapon nato ang origin para sa (Surrendered) label 
            // pero wala na'y label para sa Adopted sumala sa imong hangyo.
            if (origin.equals("SurrenderTable")) {
                displayName = "<html>" + displayName + " <b style='color:red;'>(Surrendered)</b></html>";
            }

            model.addRow(new Object[]{
                rs.getInt("id"),     
                icon,
                displayName,        // Name ra gyud ni kung Adopted ang filter
                "Edit | Delete",
                rs.getString("origin") 
            });
        }

        DogTable.setRowHeight(50);
        
  

        // Photo renderer (Column 1)
      // Photo renderer (Column 1)
// Create the renderer object first
   javax.swing.table.DefaultTableCellRenderer photoRenderer = new javax.swing.table.DefaultTableCellRenderer() {
    @Override
    public void setValue(Object value) {
        if (value instanceof javax.swing.ImageIcon) {
            setIcon((javax.swing.ImageIcon) value);
            setText("");
        } else {
            setIcon(null);
            super.setValue(value);
        }
    }
};

// ✅ THE FIX: Set the alignment to the object directly
// This ensures it stays centered even during a PrintScreen or focus change
   photoRenderer.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

// Apply it to Column 1 (Photo)
   DogTable.getColumnModel().getColumn(1).setCellRenderer(photoRenderer);

// Apply your centerRenderer to other columns as you already have
   javax.swing.table.DefaultTableCellRenderer centerRenderer = new javax.swing.table.DefaultTableCellRenderer();
  centerRenderer.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

  for (int i = 0; i < DogTable.getColumnCount(); i++) {
    if (i == 1 || i == 3) continue; // Skip photo and actions
    DogTable.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
}

        // ✅ FIX 3: Change index 10 to index 3 for Actions
        DogTable.getColumnModel().getColumn(3).setCellRenderer(new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public void setValue(Object value) {
                if (value != null) {
                    String text = value.toString();
                    String html = text.replace("Edit", "<span style='color:purple;'>Edit</span>")
                                      .replace("Delete", "<span style='color:red;'>Delete</span>");
                    setText("<html>" + html + "</html>");
                    setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
                } else {
                    setText("");
                }
            }
        });
rs.close();
    } catch(Exception ex) {
        ex.printStackTrace();
    }
}





private void filterDogs(String keyword) {
   try {
        config.config conf = new config.config();
        
        // 1. Kinahanglan i-combine ang duha ka table (Dogs + Surrender) pareha sa loadDogs
        // para bisan unsaon nimo pag-search, makit-an gihapon ang taga SurrenderTable
        String sql = "SELECT dog_id as id, photo, name, 'DogsTable' as origin FROM tbl_Dogs " +
                     "UNION ALL " +
                     "SELECT s_id as id, s_photo as photo, s_name as name, 'SurrenderTable' as origin FROM tbl_surrender";

        // 2. I-wrap nato sa subquery para dali ma-filter ang combined results
        if (!keyword.isEmpty()) {
            sql = "SELECT * FROM (" + sql + ") AS combined WHERE name LIKE '%" + keyword + "%'";
        }

        ResultSet rs = conf.getRecords(sql);
        DefaultTableModel model = (DefaultTableModel) DogTable.getModel();
        model.setRowCount(0);

        while (rs.next()) {
            String photoPath = rs.getString("photo");
            javax.swing.ImageIcon icon = null;

            if (photoPath != null && !photoPath.isEmpty()) {
                icon = new javax.swing.ImageIcon(
                    new javax.swing.ImageIcon(photoPath)
                        .getImage()
                        .getScaledInstance(45, 45, java.awt.Image.SCALE_SMOOTH)
                );
            }
            // ✅ KUHAON ANG ORIGIN PARA SA LOGIC
    String origin = rs.getString("origin");
    String displayName = rs.getString("name");

    // ✅ KUNG SURRENDER, DUGANGAN OG "(Surrendered)" ANG NGALAN
    if (origin.equals("SurrenderTable")) {
        displayName = "<html>" + displayName + " <b style='color:red;'>(Surrendered)</b></html>";
    }
            // 3. Siguradoa nga 5 ka elements (apil ang Origin sa index 4)
           model.addRow(new Object[]{
           rs.getInt("id"),     
           icon,
          displayName,        // Column 2: Dog Name (with note)
          "Edit | Delete",    // Column 3: FIXED - I-type gyud ni nga text
          rs.getString("origin")
            });
        }

        DogTable.setRowHeight(50);

        // Photo column renderer
       // Create the renderer object first
javax.swing.table.DefaultTableCellRenderer photoRenderer = new javax.swing.table.DefaultTableCellRenderer() {
    @Override
    public void setValue(Object value) {
        if (value instanceof javax.swing.ImageIcon) {
            setIcon((javax.swing.ImageIcon) value);
            setText("");
        } else {
            setIcon(null);
            super.setValue(value);
        }
    }
};

// ✅ THE FIX: Set the alignment to the object directly
// This ensures it stays centered even during a PrintScreen or focus change
photoRenderer.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

// Apply it to Column 1 (Photo)
DogTable.getColumnModel().getColumn(1).setCellRenderer(photoRenderer);

// Apply your centerRenderer to other columns as you already have
javax.swing.table.DefaultTableCellRenderer centerRenderer = new javax.swing.table.DefaultTableCellRenderer();
centerRenderer.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

for (int i = 0; i < DogTable.getColumnCount(); i++) {
    if (i == 1 || i == 3) continue; // Skip photo and actions
    DogTable.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
}

        // ✅ FIX 3: Update Actions renderer to Column 3
        DogTable.getColumnModel().getColumn(3).setCellRenderer(new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public void setValue(Object value) {
                if (value != null) {
                    String text = value.toString();
                    String html = text.replace("Edit", "<span style='color:purple;'>Edit</span>")
                                      .replace("Delete", "<span style='color:red;'>Delete</span>");
                    setText("<html>" + html + "</html>");
                    setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
                } else {
                    setText("");
                }
            }
        });
        
        rs.close();

    } catch(Exception ex) {
        javax.swing.JOptionPane.showMessageDialog(this, "Error filtering dogs: " + ex.getMessage());
        ex.printStackTrace();
    }
}


private void openEditForm(int dogId) {
    admin.editDogform editForm = new admin.editDogform(dogId); // pass dogId
    editForm.setVisible(true);
    this.dispose();
}






 
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        DogTable = new javax.swing.JTable();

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

        jLabel11.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel11.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/home-page (1).png"))); // NOI18N
        jLabel11.setText("Dashboard");
        jLabel11.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel11MouseClicked(evt);
            }
        });
        jPanel3.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 90, 160, 30));

        jLabel12.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel12.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw.png"))); // NOI18N
        jLabel12.setText("Manage Dogs");
        jLabel12.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel12MouseClicked(evt);
            }
        });
        jPanel3.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 140, 160, 30));

        jLabel13.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel13.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/love.png"))); // NOI18N
        jLabel13.setText("Adopters");
        jLabel13.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel13MouseClicked(evt);
            }
        });
        jPanel3.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, 190, 170, 30));

        jLabel14.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel14.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/google-forms.png"))); // NOI18N
        jLabel14.setText("Adoption");
        jLabel14.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel14MouseClicked(evt);
            }
        });
        jPanel3.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, 240, 170, 30));

        jLabel15.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel15.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel15.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/group.png"))); // NOI18N
        jLabel15.setText("Users");
        jLabel15.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel15MouseClicked(evt);
            }
        });
        jPanel3.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, 290, 170, 30));

        jLabel16.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel16.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel16.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/user (1).png"))); // NOI18N
        jLabel16.setText("Account");
        jLabel16.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel16MouseClicked(evt);
            }
        });
        jPanel3.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 430, 160, 30));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 160, 460));

        jLabel2.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jLabel2.setText("Filter: ");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 20, 90, 30));

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All Dogs", "Surrendered", "Adopted" }));
        jPanel1.add(jComboBox1, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 20, 120, 30));

        jLabel1.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jLabel1.setText("Search: ");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 20, 90, 30));

        jTextField1.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        jPanel1.add(jTextField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 20, 190, 30));

        jButton1.setBackground(new java.awt.Color(204, 153, 255));
        jButton1.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jButton1.setText("Add Dog");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 20, 90, 30));

        DogTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Photo", "Dog Name", "Actions"
            }
        ));
        DogTable.setToolTipText("");
        jScrollPane1.setViewportView(DogTable);
        if (DogTable.getColumnModel().getColumnCount() > 0) {
            DogTable.getColumnModel().getColumn(2).setResizable(false);
        }

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 60, 570, 390));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 750, 460));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel11MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel11MouseClicked
        resetSidebar();
        setActive(jLabel11);
        jLabel11.setOpaque(true);
        jLabel11.setBackground(java.awt.Color.WHITE);
        adminDashboard admin = new adminDashboard();
       admin.setVisible(true);
       this.dispose(); 
    }//GEN-LAST:event_jLabel11MouseClicked

    private void jLabel12MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel12MouseClicked
        resetSidebar();
        setActive(jLabel12);
        jLabel12.setOpaque(true);
        jLabel12.setBackground(java.awt.Color.WHITE);
        manageDogs ad = new manageDogs();
        ad.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jLabel12MouseClicked

    private void jLabel13MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel13MouseClicked
        resetSidebar();
        setActive(jLabel13);
        jLabel13.setOpaque(true);
        jLabel13.setBackground(java.awt.Color.WHITE);
        adoptersDashboard ad = new adoptersDashboard();
         ad.setVisible(true);
         this.dispose();
    }//GEN-LAST:event_jLabel13MouseClicked

    private void jLabel14MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel14MouseClicked
        resetSidebar();
        setActive(jLabel14);
        jLabel14.setOpaque(true);
        jLabel14.setBackground(java.awt.Color.WHITE);
        adoptionDashboard ad = new adoptionDashboard();
        ad.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jLabel14MouseClicked

    private void jLabel15MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel15MouseClicked
        resetSidebar();
        setActive(jLabel15);
        jLabel15.setOpaque(true);
        jLabel15.setBackground(java.awt.Color.WHITE);
        userTable ut = new userTable();
        ut.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jLabel15MouseClicked

    private void jLabel16MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel16MouseClicked
        resetSidebar();
        setActive(jLabel16);
        jLabel16.setOpaque(true);
        jLabel16.setBackground(java.awt.Color.WHITE);

        accounts acc = new accounts();
        acc.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jLabel16MouseClicked

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        dogForm form = new dogForm(); 
    form.setVisible(true); 
    this.dispose();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void formWindowActivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowActivated
        if (UserSession.getName() == null || UserSession.getName().isEmpty()) {
        javax.swing.JOptionPane.showMessageDialog(
            this,
            "Please log in first"
        );

        new landingForm().setVisible(true);  // open your login form
        this.dispose();  // close dashboard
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
            java.util.logging.Logger.getLogger(manageDogs.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(manageDogs.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(manageDogs.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(manageDogs.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new manageDogs().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable DogTable;
    private javax.swing.JButton jButton1;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextField1;
    // End of variables declaration//GEN-END:variables
}
