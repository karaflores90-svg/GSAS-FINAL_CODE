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
public class staffdashboard extends javax.swing.JFrame {

    
    
    public staffdashboard() {
        initComponents();
         setupSidebar();
          displayMedicalAlerts();
        setActive(jLabel3);
        
        // --- 1. QUICK ACTION PANELS HOVER EFFECT ---
    javax.swing.JPanel[] actionPanels = {jPanel10, jPanel11, jPanel12};
    for (javax.swing.JPanel panel : actionPanels) {
        panel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        panel.setBackground(new java.awt.Color(204, 153, 255)); // Light grey default
        
        panel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                panel.setBackground(new java.awt.Color(225, 200, 255)); // Light purple on hover
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                panel.setBackground(new java.awt.Color(245, 245, 245)); // Back to light grey
            }
        });
    }

    // --- 2. TOP CARDS HOVER EFFECT (Total Dogs, etc.) ---
    javax.swing.JPanel[] topCards = {jPanel4, jPanel5, jPanel6, jPanel7};
    for (javax.swing.JPanel card : topCards) {
        card.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        // Note: Ang original color nimo kay (204, 153, 255)
        
        card.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                card.setBackground(new java.awt.Color(180, 130, 240)); // Darker purple on hover
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                card.setBackground(new java.awt.Color(204, 153, 255)); // Back to original purple
            }
        });
    }

    // --- EXISTING TIMER & COUNTS ---
    new javax.swing.Timer(5000, new java.awt.event.ActionListener() {
        @Override
        public void actionPerformed(java.awt.event.ActionEvent e) {
            displayMedicalAlerts(); 
            updateStaffDashboardCounts();
        }
    }).start();

    updateStaffDashboardCounts();

        // --- STYLING (Same sa Admin) ---
    lblTotalDogsCount.setFont(new java.awt.Font("Times New Roman", 1, 24));
    lbltotalInjuredDogs.setFont(new java.awt.Font("Times New Roman", 1, 24));
    lblneedsVaccination.setFont(new java.awt.Font("Times New Roman", 1, 24));
    lblHealthy.setFont(new java.awt.Font("Times New Roman", 1, 24));
    
    lblTotalDogsCount.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    lbltotalInjuredDogs.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    lblneedsVaccination.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    lblHealthy.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

    // Load the data
    updateStaffDashboardCounts();
    
    // I-set ang width sa columns (adjust base sa imong gusto)
medicalAlertTable.getColumnModel().getColumn(0).setPreferredWidth(50);  // ID
medicalAlertTable.getColumnModel().getColumn(1).setPreferredWidth(120); // Name
medicalAlertTable.getColumnModel().getColumn(2).setPreferredWidth(200); // Alert Status
     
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
 
private void updateStaffDashboardCounts() {
    config.config conf = new config.config(); 
    try {
        int countFromDogsTable = 0;
        int countFromSurrenderTable = 0;

        // 1. TOTAL DOGS (Sum of tbl_Dogs + tbl_surrender)
        java.sql.ResultSet rsDogs = conf.getRecords("SELECT COUNT(*) AS total FROM tbl_Dogs");
        if (rsDogs.next()) countFromDogsTable = rsDogs.getInt("total");

        java.sql.ResultSet rsSurrender = conf.getRecords("SELECT COUNT(*) AS total FROM tbl_surrender");
        if (rsSurrender.next()) countFromSurrenderTable = rsSurrender.getInt("total");

        int overallTotal = countFromDogsTable + countFromSurrenderTable;
        lblTotalDogsCount.setText(String.valueOf(overallTotal));

        // 2. INJURED DOGS
        // 2. INJURED DOGS (Combined count para accurate ang dashboard)
String injuredQuery = "SELECT (SELECT COUNT(*) FROM tbl_Dogs WHERE health_status = 'Injured') + " +
                     "(SELECT COUNT(*) FROM tbl_surrender WHERE s_healthstat = 'Injured') AS total";
java.sql.ResultSet rsInjured = conf.getRecords(injuredQuery);
if (rsInjured.next()) {
    lbltotalInjuredDogs.setText(String.valueOf(rsInjured.getInt("total")));
}

        // 3. NEEDS VACCINATION (Healthy OR Injured)
        java.sql.ResultSet rsNeedsVac = conf.getRecords("SELECT COUNT(*) AS total FROM tbl_Dogs WHERE health_status IN ('Healthy', 'Injured')");
        if (rsNeedsVac.next()) {
            lblneedsVaccination.setText(String.valueOf(rsNeedsVac.getInt("total")));
        }

        // 4. HEALTHY AND READY (Vaccinated)
        java.sql.ResultSet rsReady = conf.getRecords("SELECT COUNT(*) AS total FROM tbl_Dogs WHERE health_status = 'Vaccinated'");
        if (rsReady.next()) {
         lblHealthy.setText(String.valueOf(rsReady.getInt("total")));
        }

    } catch (java.sql.SQLException e) {
        System.out.println("Error update counts: " + e.getMessage());
    }

}

private void displayMedicalAlerts() {
    config.config conf = new config.config();
    try {
        String sql = "SELECT dog_id, name, health_status FROM tbl_Dogs WHERE health_status = 'Injured'";
        java.sql.ResultSet rs = conf.getRecords(sql);
        
        // --- 1. SET NON-EDITABLE TABLE MODEL ---
        javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] { "ID", "Dog Name", "Alert Status" }
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Dili na ma-edit ang table cells
            }
        };
        medicalAlertTable.setModel(model);

        // --- 2. HEADER STYLING (CENTERED & PURPLE) ---
        medicalAlertTable.getTableHeader().setFont(new java.awt.Font("Times New Roman", java.awt.Font.PLAIN, 14));
        medicalAlertTable.getTableHeader().setOpaque(false);
        medicalAlertTable.getTableHeader().setBackground(new java.awt.Color(204, 153, 255)); 
        medicalAlertTable.getTableHeader().setForeground(java.awt.Color.BLACK); 

        // I-center ang alignment sa Header Titles
        javax.swing.table.DefaultTableCellRenderer headerRenderer = (javax.swing.table.DefaultTableCellRenderer) 
            medicalAlertTable.getTableHeader().getDefaultRenderer();
        headerRenderer.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        
        // --- 3. TABLE BODY STYLING (CENTERED) ---
        medicalAlertTable.setBackground(java.awt.Color.WHITE);
        medicalAlertTable.setRowHeight(35);
        medicalAlertTable.setShowGrid(false); 
        medicalAlertTable.setFont(new java.awt.Font("Times New Roman", java.awt.Font.PLAIN, 13));
        
        // Selection Color
        medicalAlertTable.setSelectionBackground(new java.awt.Color(235, 215, 255));
        medicalAlertTable.setSelectionForeground(java.awt.Color.BLACK);

        // Paghimo og renderer para i-center ang data sa rows
        javax.swing.table.DefaultTableCellRenderer cellCenterRenderer = new javax.swing.table.DefaultTableCellRenderer();
        cellCenterRenderer.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        
        // --- 4. LOAD DATA ---
        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getInt("dog_id"),
                rs.getString("name"), 
                "CRITICAL: INJURED" // Limpyo nga text status
            });
        }

        // I-apply ang centering sa tanang columns
        for (int i = 0; i < medicalAlertTable.getColumnCount(); i++) {
            medicalAlertTable.getColumnModel().getColumn(i).setCellRenderer(cellCenterRenderer);
        }
        
        // Fix column widths
        medicalAlertTable.getColumnModel().getColumn(0).setPreferredWidth(50);
        medicalAlertTable.getColumnModel().getColumn(1).setPreferredWidth(120);
        medicalAlertTable.getColumnModel().getColumn(2).setPreferredWidth(200);

        // --- 5. CONTAINER CLEANUP ---
        jScrollPane1.getViewport().setBackground(java.awt.Color.WHITE);
        jScrollPane1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 153, 255)));

    } catch (Exception e) {
        System.out.println("Medical Alert Error: " + e.getMessage());
    }
}


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        lblTotalDogsCount = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        lbltotalInjuredDogs = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        lblneedsVaccination = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jLabel12 = new javax.swing.JLabel();
        lblHealthy = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        medicalAlertTable = new javax.swing.JTable();
        jPanel8 = new javax.swing.JPanel();
        jPanel10 = new javax.swing.JPanel();
        jLabel19 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jPanel11 = new javax.swing.JPanel();
        jLabel20 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jPanel12 = new javax.swing.JPanel();
        jLabel21 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jPanel9 = new javax.swing.JPanel();
        jLabel16 = new javax.swing.JLabel();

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

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/logo.png"))); // NOI18N
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(-170, -80, 340, 220));

        jLabel1.setFont(new java.awt.Font("Times New Roman", 0, 24)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("STAFF DASHBOARD");
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 0, 590, 70));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 730, 70));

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
        jPanel3.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 160, 30));

        jLabel4.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw.png"))); // NOI18N
        jLabel4.setText("Dogs");
        jLabel4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel4MouseClicked(evt);
            }
        });
        jPanel3.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(-30, 100, 190, 30));

        jLabel5.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/google-forms.png"))); // NOI18N
        jLabel5.setText("Adoption Request");
        jLabel5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel5MouseClicked(evt);
            }
        });
        jPanel3.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 140, 160, 30));

        jLabel6.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw-print.png"))); // NOI18N
        jLabel6.setText("Surrender Requests");
        jLabel6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel6MouseClicked(evt);
            }
        });
        jPanel3.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 190, 160, 30));

        jLabel7.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/love.png"))); // NOI18N
        jLabel7.setText("Adopters");
        jLabel7.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel7MouseClicked(evt);
            }
        });
        jPanel3.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, 240, 170, 30));

        jLabel8.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/user (1).png"))); // NOI18N
        jLabel8.setText("Account");
        jLabel8.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel8MouseClicked(evt);
            }
        });
        jPanel3.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, 360, 170, 30));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 160, 390));

        jPanel4.setBackground(new java.awt.Color(204, 153, 255));
        jPanel4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel4MouseClicked(evt);
            }
        });
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel9.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel9.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel9.setText("Total Dogs");
        jPanel4.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 130, 30));
        jPanel4.add(lblTotalDogsCount, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 40, 100, 50));

        jLabel14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw (1).png"))); // NOI18N
        jPanel4.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 50, 60, 40));

        jPanel1.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 80, 130, 90));

        jPanel5.setBackground(new java.awt.Color(204, 153, 255));
        jPanel5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel5MouseClicked(evt);
            }
        });
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel10.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel10.setText("Injured Dogs");
        jPanel5.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 130, 30));
        jPanel5.add(lbltotalInjuredDogs, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 40, 90, 50));

        jLabel15.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/first-aid-kit.png"))); // NOI18N
        jPanel5.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 40, 50, 50));

        jPanel1.add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 80, 130, 90));

        jPanel6.setBackground(new java.awt.Color(204, 153, 255));
        jPanel6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel6MouseClicked(evt);
            }
        });
        jPanel6.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel11.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel11.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel11.setText("Needs Vaccination");
        jPanel6.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 130, 30));
        jPanel6.add(lblneedsVaccination, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 40, 100, 50));

        jLabel17.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/injection.png"))); // NOI18N
        jPanel6.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 40, 60, 50));

        jPanel1.add(jPanel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 80, 130, 90));

        jPanel7.setBackground(new java.awt.Color(204, 153, 255));
        jPanel7.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel7MouseClicked(evt);
            }
        });
        jPanel7.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel12.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel12.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel12.setText("Healthy & Ready");
        jPanel7.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 130, 30));
        jPanel7.add(lblHealthy, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 40, 100, 50));

        jLabel18.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/security.png"))); // NOI18N
        jPanel7.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 40, 50, 50));

        jPanel1.add(jPanel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 80, 130, 90));

        medicalAlertTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Dog Name", "Alert Status"
            }
        ));
        jScrollPane1.setViewportView(medicalAlertTable);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 200, 380, 250));

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));
        jPanel8.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Quick Actions", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Times New Roman", 0, 14))); // NOI18N
        jPanel8.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel10.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel10MouseClicked(evt);
            }
        });
        jPanel10.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel19.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        jLabel19.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel19.setText("Update Health Status");
        jPanel10.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 50, 110, 20));

        jLabel22.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel22.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/refresh.png"))); // NOI18N
        jLabel22.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel22MouseClicked(evt);
            }
        });
        jPanel10.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 110, 50));

        jPanel8.add(jPanel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, 110, 70));

        jPanel11.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel11MouseClicked(evt);
            }
        });
        jPanel11.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel20.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        jLabel20.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel20.setText("Vaccination Log");
        jPanel11.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 50, 100, 20));

        jLabel23.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel23.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/vaccine.png"))); // NOI18N
        jPanel11.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 100, 50));

        jPanel8.add(jPanel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 110, 100, 70));

        jPanel12.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel12MouseClicked(evt);
            }
        });
        jPanel12.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel21.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        jLabel21.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel21.setText("Dog Search");
        jPanel12.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 50, 110, 20));

        jLabel24.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel24.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/data-search.png"))); // NOI18N
        jPanel12.add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 110, 50));

        jPanel8.add(jPanel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 190, 110, 70));

        jPanel1.add(jPanel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 180, 160, 270));

        jPanel9.setBackground(new java.awt.Color(204, 153, 255));
        jPanel9.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel16.setBackground(new java.awt.Color(204, 153, 255));
        jLabel16.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel16.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel16.setText("Medical Alerts");
        jPanel9.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 140, 20));

        jPanel1.add(jPanel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 180, 140, 20));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 730, 460));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel3MouseClicked
        resetSidebar();
      setActive(jLabel3);
        jLabel3.setOpaque(true);
        jLabel3.setBackground(java.awt.Color.WHITE);
    }//GEN-LAST:event_jLabel3MouseClicked

    private void jLabel4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel4MouseClicked
       resetSidebar();
      setActive(jLabel4);
        jLabel4.setOpaque(true);
        jLabel4.setBackground(java.awt.Color.WHITE);
        Dogs staffDog = new Dogs();
        staffDog.setVisible(true);

        this.dispose();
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

    private void jPanel4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel4MouseClicked
        new Dogs().setVisible(true);
    this.dispose();
    }//GEN-LAST:event_jPanel4MouseClicked

    private void jPanel5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel5MouseClicked
                                    
    // 1. Paghimo og instance sa Dogs frame (Default constructor lang)
    staff.Dogs dogFrame = new staff.Dogs();
    
    // 2. Tawgon ang filter method nga atong gi-ayo sa Dogs.java
    // Kini nga method naay saktong SQL nga naay 'origin' column
    dogFrame.filterByInjured();
    
    // 3. I-pakita ang frame
    dogFrame.setVisible(true);
    
    // 4. I-close ang dashboard
    this.dispose();

    }//GEN-LAST:event_jPanel5MouseClicked

    private void jPanel6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel6MouseClicked
                                            
    // 1. Paghimo og instance sa Dogs frame
    staff.Dogs dogFrame = new staff.Dogs();
    
    // 2. Tawgon ang filter method nga atong gihimo
    dogFrame.filterByNeedsVaccination();
    
    // 3. I-pakita ang frame
    dogFrame.setVisible(true);
    
    // 4. I-close ang dashboard
    this.dispose();

    }//GEN-LAST:event_jPanel6MouseClicked

    private void jPanel7MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel7MouseClicked
                                     
    // 1. Paghimo og instance sa Dogs frame
    staff.Dogs dogFrame = new staff.Dogs();
    
    // 2. Tawgon ang filter method para sa Vaccinated dogs
    dogFrame.filterByHealthyAndReady();
    
    // 3. I-pakita ang frame
    dogFrame.setVisible(true);
    
    // 4. I-close ang dashboard
    this.dispose();

    }//GEN-LAST:event_jPanel7MouseClicked

    private void jPanel10MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel10MouseClicked
        staff.Dogs dogFrame = new staff.Dogs();
        dogFrame.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jPanel10MouseClicked

    private void jLabel22MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel22MouseClicked

    }//GEN-LAST:event_jLabel22MouseClicked

    private void jPanel12MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel12MouseClicked
       staff.Dogs dogFrame = new staff.Dogs();
        dogFrame.setVisible(true);
        // Tip: Sa Dogs.java, pwede nimo butangan og 'searchField.requestFocus()' sa constructor
        this.dispose();
        
    }//GEN-LAST:event_jPanel12MouseClicked

    private void jPanel11MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel11MouseClicked
                                     
    // 1. Paghimo og instance sa Dogs frame
    staff.Dogs dogFrame = new staff.Dogs();
    
    // 2. Tawgon ang filter method para sa mga kinahanglan og vaccine
    dogFrame.filterByNeedsVaccination();
    
    // 3. I-pakita ang frame
    dogFrame.setVisible(true);
    
    // 4. I-close ang dashboard
    this.dispose();

    }//GEN-LAST:event_jPanel11MouseClicked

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
            java.util.logging.Logger.getLogger(staffdashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(staffdashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(staffdashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(staffdashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new staffdashboard().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblHealthy;
    private javax.swing.JLabel lblTotalDogsCount;
    private javax.swing.JLabel lblneedsVaccination;
    private javax.swing.JLabel lbltotalInjuredDogs;
    private javax.swing.JTable medicalAlertTable;
    // End of variables declaration//GEN-END:variables
}
