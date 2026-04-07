/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package adopters;

import main.UserSession;
import main.landingForm;
import staff.Dogs;

/**
 *
 * @author USER39
 */
public class adoptersDashboard extends javax.swing.JFrame {

   private int featuredDogId;
   
    public adoptersDashboard() {
        initComponents();
        setupSidebar();
        setActive(jLabel6);
        displayFeaturedDog();
        setupPanelHover();
        
            // --- STYLING (Same sa Admin) ---
     lblavailableDogs.setFont(new java.awt.Font("Times New Roman", 1, 24));
     lblmyapplication.setFont(new java.awt.Font("Times New Roman", 1, 24));
    lblsurrender.setFont(new java.awt.Font("Times New Roman", 1, 24));
    
    lblavailableDogs.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    lblmyapplication.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    lblsurrender.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    
        updateDashboardCounts();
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
private void updateDashboardCounts() {
    config.config conf = new config.config(); 
    try {
        // 1. Available Dogs (Base sa tbl_Dogs)
        java.sql.ResultSet rsDogs = conf.getRecords("SELECT COUNT(*) FROM tbl_Dogs WHERE status='Available'"); // Usba 'health_status' kon mao ni imong gigamit sa Available
        if (rsDogs != null && rsDogs.next()) {
            lblavailableDogs.setText(rsDogs.getString(1));
        }

        // 2. Kuhaon ang ID sa user gikan sa imong Static UserSession
        int userId = main.UserSession.getUId(); 
        System.out.println("DEBUG: User ID is " + userId); // I-check kon dili ba 0 ang mogawas

        // 3. My Applications (Base sa tbl_applications adopter_id column)
        java.sql.ResultSet rsMyApps = conf.getRecords("SELECT COUNT(*) FROM tbl_applications WHERE adopter_id = " + userId);
        if (rsMyApps != null && rsMyApps.next()) {
            lblmyapplication.setText(rsMyApps.getString(1));
        }

        // 4. Dogs Surrendered (Kinahanglan ang user_id column sa tbl_Dogs)
      java.sql.ResultSet rsSurr = conf.getRecords("SELECT COUNT(*) AS total FROM tbl_surrender WHERE u_id = " + userId);
        if (rsSurr != null && rsSurr.next()) {
            lblsurrender.setText(rsSurr.getString(1));
        }

    } catch (Exception e) {
        System.out.println("Error display stats: " + e.getMessage());
    }
}

private void displayFeaturedDog() {
    config.config conf = new config.config();
    try {
        String query = "SELECT * FROM tbl_Dogs WHERE status = 'Available' ORDER BY RANDOM() LIMIT 1";
        java.sql.ResultSet rs = conf.getRecords(query);

        if (rs != null && rs.next()) {
            // --- KINI NGA LINE ANG IMPORTANTE ---
            featuredDogId = rs.getInt("dog_id"); 
            
            lblFeaturedName.setText("Name: " + rs.getString("name"));
            lblFeaturedBreed.setText("Breed: " + rs.getString("breed"));
            
            String path = rs.getString("photo");
            if (path != null && !path.isEmpty()) {
                javax.swing.ImageIcon imageIcon = new javax.swing.ImageIcon(
                    new javax.swing.ImageIcon(path).getImage().getScaledInstance(
                        lblFeaturedPhoto.getWidth(), lblFeaturedPhoto.getHeight(), java.awt.Image.SCALE_SMOOTH
                    )
                );
                lblFeaturedPhoto.setIcon(imageIcon);
            }
        }
    } catch (Exception e) {
        System.out.println("Featured Dog Error: " + e.getMessage());
    }
}

private void setupPanelHover() {
    javax.swing.JPanel[] panels = {
        jPanel4, jPanel5, jPanel6, // Statistics Panels
        jPanel9, jPanel10, jPanel11 // Quick Action Panels
    };

    for (javax.swing.JPanel pnl : panels) {
        pnl.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        
        pnl.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                // Inig sulod sa mouse, himoon natong mas hayag ang color
                pnl.setBackground(new java.awt.Color(220, 180, 255)); 
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                // Inig gawas, mobalik sa original color (204, 153, 255)
                // Note: Ang jPanel9, 10, 11 default background is white/gray sa imong screenshot
                // I-check kon unsa ang original color sa matag panel
                if (pnl == jPanel4 || pnl == jPanel5 || pnl == jPanel6) {
                    pnl.setBackground(new java.awt.Color(204, 153, 255));
                } else {
                    pnl.setBackground(new java.awt.Color(240, 240, 240)); // Default gray color
                }
            }
        });
    }
}
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        lblavailableDogs = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        lblmyapplication = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        lblsurrender = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jPanel8 = new javax.swing.JPanel();
        lblFeaturedPhoto = new javax.swing.JLabel();
        lblFeaturedName = new javax.swing.JLabel();
        lblFeaturedBreed = new javax.swing.JLabel();
        btnAdoptFeatured = new javax.swing.JButton();
        jPanel7 = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();
        jLabel12 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jPanel10 = new javax.swing.JPanel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jPanel11 = new javax.swing.JPanel();
        jLabel15 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();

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

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/logo.png"))); // NOI18N
        jLabel2.setText("ADOPTERS DASHBOARD");
        jPanel3.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(-170, -110, 330, 280));

        jLabel11.setFont(new java.awt.Font("Times New Roman", 0, 24)); // NOI18N
        jLabel11.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel11.setText("FOSTER PARENT DASHBOARD");
        jPanel3.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 4, 480, 70));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 590, 70));

        jPanel2.setBackground(new java.awt.Color(204, 153, 255));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw.png"))); // NOI18N
        jLabel3.setText("Browse Dogs");
        jLabel3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel3MouseClicked(evt);
            }
        });
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 100, 160, 30));

        jLabel4.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/google-forms.png"))); // NOI18N
        jLabel4.setText("My Application");
        jLabel4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel4MouseClicked(evt);
            }
        });
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 150, 160, 30));

        jLabel5.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/dog-walking.png"))); // NOI18N
        jLabel5.setText("Surrender Dog");
        jLabel5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel5MouseClicked(evt);
            }
        });
        jPanel2.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 200, 160, 30));

        jLabel6.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/home-page (1).png"))); // NOI18N
        jLabel6.setText("Dashboard");
        jLabel6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel6MouseClicked(evt);
            }
        });
        jPanel2.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 50, 160, 30));

        jLabel8.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/user (2).png"))); // NOI18N
        jLabel8.setText("Profile");
        jLabel8.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel8MouseClicked(evt);
            }
        });
        jPanel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 250, 160, 30));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 160, 390));

        jPanel4.setBackground(new java.awt.Color(204, 153, 255));
        jPanel4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel4MouseClicked(evt);
            }
        });
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel9.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel9.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel9.setText("Available Dogs");
        jPanel4.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 130, 30));
        jPanel4.add(lblavailableDogs, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 40, 100, 50));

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
        jLabel10.setText("My Application");
        jPanel5.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 130, 30));
        jPanel5.add(lblmyapplication, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 40, 90, 50));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/form.png"))); // NOI18N
        jPanel5.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 40, 60, 50));

        jPanel1.add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 80, 130, 90));

        jPanel6.setBackground(new java.awt.Color(204, 153, 255));
        jPanel6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel6MouseClicked(evt);
            }
        });
        jPanel6.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel13.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel13.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel13.setText("Dog Surrendered");
        jPanel6.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 130, 30));
        jPanel6.add(lblsurrender, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 40, 100, 50));

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/surrender.png"))); // NOI18N
        jPanel6.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 40, 50, 50));

        jPanel1.add(jPanel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 80, 130, 90));

        jPanel8.setBackground(new java.awt.Color(204, 153, 255));
        jPanel8.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Featured Dog of the Day", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Times New Roman", 0, 14))); // NOI18N
        jPanel8.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel8.add(lblFeaturedPhoto, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 30, 170, 160));

        lblFeaturedName.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jPanel8.add(lblFeaturedName, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 180, 110, 40));

        lblFeaturedBreed.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jPanel8.add(lblFeaturedBreed, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 180, 120, 40));

        btnAdoptFeatured.setBackground(new java.awt.Color(204, 153, 255));
        btnAdoptFeatured.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        btnAdoptFeatured.setText("Adopt Me");
        btnAdoptFeatured.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAdoptFeaturedActionPerformed(evt);
            }
        });
        jPanel8.add(btnAdoptFeatured, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 220, 110, 40));

        jPanel1.add(jPanel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 180, 250, 270));

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Quick Actions", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Times New Roman", 0, 14))); // NOI18N
        jPanel7.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel9.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel9MouseClicked(evt);
            }
        });
        jPanel9.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel12.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel12.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel12.setText("Guide");
        jPanel9.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 50, 80, 20));

        jLabel18.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel18.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/information.png"))); // NOI18N
        jPanel9.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 80, 50));

        jPanel7.add(jPanel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, 80, 70));

        jPanel10.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel10MouseClicked(evt);
            }
        });
        jPanel10.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel16.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel16.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel16.setText("Donate");
        jPanel10.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 50, 80, 20));

        jLabel17.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel17.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/donation.png"))); // NOI18N
        jPanel10.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 80, 50));

        jPanel7.add(jPanel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 110, 80, 70));

        jPanel11.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel11MouseClicked(evt);
            }
        });
        jPanel11.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel15.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel15.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel15.setText("Contact Us");
        jPanel11.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 50, 80, 20));

        jLabel19.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel19.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/contact-us.png"))); // NOI18N
        jPanel11.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 80, 50));

        jPanel7.add(jPanel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 190, 80, 70));

        jPanel1.add(jPanel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 180, 150, 270));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 590, 460));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel6MouseClicked
        resetSidebar();
      setActive(jLabel6);
        jLabel6.setOpaque(true);
        jLabel6.setBackground(java.awt.Color.WHITE);
        
    }//GEN-LAST:event_jLabel6MouseClicked

    private void jLabel5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel5MouseClicked
          resetSidebar();
      setActive(jLabel5);
        jLabel5.setOpaque(true);
        jLabel5.setBackground(java.awt.Color.WHITE);
        surrender adsurr = new surrender();
        adsurr.setVisible(true);
          this.dispose();
    }//GEN-LAST:event_jLabel5MouseClicked

    private void jLabel4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel4MouseClicked
         resetSidebar();
      setActive(jLabel4);
        jLabel4.setOpaque(true);
        jLabel4.setBackground(java.awt.Color.WHITE);
        application myapp = new application();
        myapp.setVisible(true);
          this.dispose();
    }//GEN-LAST:event_jLabel4MouseClicked

    private void jLabel3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel3MouseClicked
         resetSidebar();
      setActive(jLabel3);
        jLabel3.setOpaque(true);
        jLabel3.setBackground(java.awt.Color.WHITE);
        browsedogs bd = new browsedogs();
        bd.setVisible(true);
          this.dispose();
    }//GEN-LAST:event_jLabel3MouseClicked

    private void jLabel8MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel8MouseClicked
       resetSidebar();
      setActive(jLabel8);
        jLabel8.setOpaque(true);
        jLabel8.setBackground(java.awt.Color.WHITE);
        
        adopteracc profileForm = new adopteracc();
        profileForm.setVisible(true);

   
    this.dispose();
    }//GEN-LAST:event_jLabel8MouseClicked

    private void jPanel4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel4MouseClicked
         browsedogs bd = new browsedogs();
        bd.setVisible(true);
          this.dispose();
    }//GEN-LAST:event_jPanel4MouseClicked

    private void btnAdoptFeaturedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAdoptFeaturedActionPerformed
                                                
    config.config conf = new config.config();
    int userId = main.UserSession.getUId(); 
    
    try {
        // 1. Double Check
        String checkQuery = "SELECT COUNT(*) FROM tbl_application WHERE dog_id = " + featuredDogId + " AND adopter_id = " + userId;
        java.sql.ResultSet rs = conf.getRecords(checkQuery);
        
        if (rs != null && rs.next() && rs.getInt(1) > 0) {
            javax.swing.JOptionPane.showMessageDialog(null, "You have already submitted an application for this dog!", "Duplicate Entry", javax.swing.JOptionPane.WARNING_MESSAGE);
        } else {
            // 2. Insert Data (Siguroha nga 'tbl_application' ang table name base sa imong DB)
            java.time.LocalDate now = java.time.LocalDate.now();
            String dateToday = now.toString();

            String insertQuery = "INSERT INTO tbl_application (dog_id, adopter_id, application_date, status) "
                               + "VALUES (" + featuredDogId + ", " + userId + ", '" + dateToday + "', 'Pending')";

            if (conf.insertRecord(insertQuery) == 1) {
                javax.swing.JOptionPane.showMessageDialog(null, "Application submitted successfully! Redirecting to My Applications...");
                
                // --- KINI NGA BAHIN PARA MO-ADTO SA MY APPLICATION ---
                application myapp = new application();
                myapp.setVisible(true);
                this.dispose(); // I-close ang dashboard
                
            } else {
                javax.swing.JOptionPane.showMessageDialog(null, "Failed to submit application.");
            }
        }
    } catch (java.sql.SQLException e) {
        System.out.println("Error: " + e.getMessage());
    }

    }//GEN-LAST:event_btnAdoptFeaturedActionPerformed

    private void jPanel5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel5MouseClicked
       application myapp = new application();
        myapp.setVisible(true);
          this.dispose();
    }//GEN-LAST:event_jPanel5MouseClicked

    private void jPanel6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel6MouseClicked
        adopters.surrenderList list = new adopters.surrenderList();
        list.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jPanel6MouseClicked

    private void jPanel9MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel9MouseClicked
                                      
    String guideMessage = "<html><body style='width: 300px; padding: 10px; font-family: \"Times New Roman\", Times, serif;'>"
               + "<h2 style='color: #9966FF; text-align: center;'>Adoption Guide</h2>"
               + "<hr>"
               + "<p style='font-size: 14px;'><b>How to Adopt:</b></p>"
               + "<p style='font-size: 13px; line-height: 1.5;'>"
               + "1. <b>Browse Dogs:</b> Go to the <i>Browse Dogs</i> page and find a furry friend you like.<br><br>"
               + "2. <b>Submit Interest:</b> Click the 'Adopt'to send your application to our shelter staff.<br><br>"
               + "3. <b>Track Status:</b> Check the <i>My Application</i> page to see if your request is Pending or Approved.<br><br>"
               + "4. <b>Visit Us:</b> Once pre-approved, we will contact you for a short interview and a chance to meet the dog in person."
               + "</p>"
               + "<hr>"
               + "<p style='font-size: 11px; color: #555; text-align: center;'><i>Start your adoption journey today!</i></p>"
               + "</body></html>";

    javax.swing.JOptionPane.showMessageDialog(this, 
            guideMessage, 
            "Quick Guide", 
            javax.swing.JOptionPane.PLAIN_MESSAGE);

    }//GEN-LAST:event_jPanel9MouseClicked

    private void jPanel10MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel10MouseClicked
    // Paghimo og nindot nga HTML formatting nga naay Times New Roman font
String message = "<html><body style='width: 250px; padding: 5px; font-family: \"Times New Roman\", Times, serif;'>"
               + "<h2 style='color: #9966FF;'>Support Our Shelter</h2>"
               + "<hr>"
               + "<p style='font-size: 14px;'>"
               + "<b>GCash:</b> 09302723380<br>"
               + "<b>Name:</b> Dog Shelter Adoption Inc.<br><br>"
               + "<i style='color: #555;'>Your kindness provides a second chance for every dog in our care!</i>"
               + "</p>"
               + "</body></html>";

// I-display ang popup
javax.swing.JOptionPane.showMessageDialog(this, 
        message, 
        "Donate", 
        javax.swing.JOptionPane.PLAIN_MESSAGE);
    }//GEN-LAST:event_jPanel10MouseClicked

    private void jPanel11MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel11MouseClicked
                                    
    String contactMessage = "<html><body style='width: 250px; padding: 10px; font-family: \"Times New Roman\", Times, serif;'>"
               + "<h2 style='color: #9966FF; text-align: center;'>Contact Us</h2>"
               + "<hr>"
               + "<p style='font-size: 13px; line-height: 1.6;'>"
               + "<b>Address:</b><br>123 Shelter Lane, Cebu City<br><br>"
               + "<b>Phone:</b><br>(032) 412-8800<br><br>"
               + "<b>Email:</b><br>support@dogshelteradoption.com<br><br>"
               + "<b>Operating Hours:</b><br>Mon - Sat: 9:00 AM - 5:00 PM"
               + "</p>"
               + "<hr>"
               + "<p style='font-size: 11px; color: #555; text-align: center;'><i>Feel free to reach out for any inquiries!</i></p>"
               + "</body></html>";

    javax.swing.JOptionPane.showMessageDialog(this, 
            contactMessage, 
            "Shelter Information", 
            javax.swing.JOptionPane.PLAIN_MESSAGE);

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
            java.util.logging.Logger.getLogger(adoptersDashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(adoptersDashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(adoptersDashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(adoptersDashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new adoptersDashboard().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdoptFeatured;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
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
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JLabel lblFeaturedBreed;
    private javax.swing.JLabel lblFeaturedName;
    private javax.swing.JLabel lblFeaturedPhoto;
    private javax.swing.JLabel lblavailableDogs;
    private javax.swing.JLabel lblmyapplication;
    private javax.swing.JLabel lblsurrender;
    // End of variables declaration//GEN-END:variables
}
