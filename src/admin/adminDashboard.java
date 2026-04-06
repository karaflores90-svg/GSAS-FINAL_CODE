
package admin;

import admin.userTable;
import admin.manageDogs;      
import admin.adoptersDashboard;
import admin.adoptionDashboard;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.plaf.basic.BasicScrollBarUI;
import main.UserSession;
import main.landingForm;
import javax.swing.ScrollPaneConstants;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.labels.StandardPieSectionLabelGenerator;
import org.jfree.chart.plot.PiePlot;
import org.jfree.data.general.DefaultPieDataset;

public class adminDashboard extends javax.swing.JFrame {
    

 
    public adminDashboard() {
        initComponents();
      jScrollPane1.getVerticalScrollBar().setUI(new ModernScrollBarUI());
    jScrollPane1.getVerticalScrollBar().setUnitIncrement(16);
    jScrollPane1.setBorder(null);
        
        // 2. COLOR MATCHING: I-match sa imong sidebar violet background
        Color violetTheme = new Color(204, 153, 255);
        jScrollPane1.getViewport().setBackground(violetTheme);
        pnlActivityFeed.setBackground(violetTheme); 
        
        // Siguraduhon ang layout
        pnlActivityFeed.setLayout(new javax.swing.BoxLayout(pnlActivityFeed, javax.swing.BoxLayout.Y_AXIS));
        setupSidebar();
        setActive(jLabel3);
        updateDashboardCounts();
        displayRecentActivity();
        displayDogStatusChart();
        setupQuickActions();
         setupStatCards();
  // ---------------------
    
    lblTotalDogsCount.setFont(new java.awt.Font("Times New Roman", 1, 24));
    lbltotaladoptercount.setFont(new java.awt.Font("Times New Roman", 1, 24));
    lblPendingAdoptionCount.setFont(new java.awt.Font("Times New Roman", 1, 24));
    lbltotalaprroveadoptions.setFont(new java.awt.Font("Times New Roman", 1, 24));
    lbltotaladopted.setFont(new java.awt.Font("Times New Roman", 1, 24));
    
    lblTotalDogsCount.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    lbltotaladoptercount.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    lblPendingAdoptionCount.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    lbltotalaprroveadoptions.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    lbltotaladopted.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
}
    class ModernScrollBarUI extends BasicScrollBarUI {
        protected void configureScrollBarParameters() {
            scrollbar.setPreferredSize(new Dimension(8, 8)); // Width of the scrollbar
            scrollbar.setOpaque(false);
        }

        protected void paintThumb(Graphics g, JComponent c, Rectangle thumbBounds) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(153, 102, 255)); // Your Theme Purple
            g2.fillRoundRect(thumbBounds.x, thumbBounds.y, thumbBounds.width, thumbBounds.height, 10, 10);
            g2.dispose();
        }

        @Override
        protected void paintTrack(Graphics g, JComponent c, Rectangle trackBounds) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setColor(new Color(245, 245, 245)); // Light background track
            g2.fillRect(trackBounds.x, trackBounds.y, trackBounds.width, trackBounds.height);
            g2.dispose();
        }

        protected JButton createDecreaseButton(int orientation) { return createZeroButton(); }
        @Override
        protected JButton createIncreaseButton(int orientation) { return createZeroButton(); }

        private JButton createZeroButton() {
            JButton button = new JButton();
            button.setPreferredSize(new Dimension(0, 0));
            return button;
        }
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
    resetSidebar(); // I-set tanan labels sa setOpaque(false)
    
    // I-highlight ang label nga gi-click
    label.setOpaque(true);
    label.setBackground(java.awt.Color.WHITE);
    
    // Siguraduhon nga ang text color klaro (pananglitan itom)
    label.setForeground(java.awt.Color.BLACK); 
    
    label.repaint();
}
 
 private void setupQuickActions() {
    // 1. ADD DOG (jPanel12)
    jPanel12.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    jPanel12.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            new manageDogs().setVisible(true); // Ablihan ang Manage Dogs
            adminDashboard.this.dispose();    // I-close ang kani nga Dashboard
        }
        public void mouseEntered(java.awt.event.MouseEvent evt) { jPanel12.setBackground(new Color(204, 153, 255)); }
        public void mouseExited(java.awt.event.MouseEvent evt) { jPanel12.setBackground(new Color(245, 245, 245)); }
    });

    // 2. ADD USERS (jPanel13)
    jPanel13.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    jPanel13.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            new userTable().setVisible(true);
            adminDashboard.this.dispose(); 
        }
        public void mouseEntered(java.awt.event.MouseEvent evt) { jPanel13.setBackground(new Color(204, 153, 255)); }
        public void mouseExited(java.awt.event.MouseEvent evt) { jPanel13.setBackground(new Color(245, 245, 245)); }
    });

    // 3. APPROVE ADOPTION (jPanel14)
    jPanel14.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    jPanel14.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            new adoptionDashboard().setVisible(true);
            adminDashboard.this.dispose();
        }
        public void mouseEntered(java.awt.event.MouseEvent evt) { jPanel14.setBackground(new Color(204, 153, 255)); }
        public void mouseExited(java.awt.event.MouseEvent evt) { jPanel14.setBackground(new Color(245, 245, 245)); }
    });

    // 4. GENERATE REPORTS (Link to reports.java)
    jPanel15.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    jPanel15.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            // Mo-abli sa reports.java window
            reports rpt = new reports(); 
            rpt.setVisible(true);
            
            // Mo-close sa adminDashboard
            adminDashboard.this.dispose(); 
        }
        
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) { 
            jPanel15.setBackground(new Color(204, 153, 255)); // Hover effect
        }
        
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) { 
            jPanel15.setBackground(new Color(245, 245, 245)); // Balik sa puti
        }
    });
    }

private void updateDashboardCounts() {
    config.config conf = new config.config(); 
    try {
        // 1. TOTAL DOGS (Combined: Active Dogs + Surrendered Dogs)
        // Gigamit nato ang subquery para i-sum ang count gikan sa duha ka tables
        String totalDogsQuery = "SELECT (SELECT COUNT(*) FROM tbl_Dogs) + (SELECT COUNT(*) FROM tbl_surrender) AS total";
        java.sql.ResultSet rsTotal = conf.getRecords(totalDogsQuery);
        if (rsTotal.next()) {
            int grandTotal = rsTotal.getInt("total");
            lblTotalDogsCount.setText(String.valueOf(grandTotal));
        }

        // 2. TOTAL SURRENDERED ONLY (Para sa specific label kung naa)
        java.sql.ResultSet rsSurrender = conf.getRecords("SELECT COUNT(*) AS total FROM tbl_surrender");
        if (rsSurrender.next()) {
            int surrenderCount = rsSurrender.getInt("total");
            // lblSurrenderCount.setText(String.valueOf(surrenderCount)); // I-uncomment kung naa kay label para ani
            System.out.println("Surrendered Dogs: " + surrenderCount);
        }

        // 3. TOTAL ADOPTERS
        java.sql.ResultSet rsAdopters = conf.getRecords(
            "SELECT COUNT(*) AS total FROM tbl_account WHERE role='Foster Parent' AND status='Active'"
        );
        if (rsAdopters.next()) {
            lbltotaladoptercount.setText(String.valueOf(rsAdopters.getInt("total")));
        }

        // 4. PENDING ADOPTIONS
        java.sql.ResultSet rsPending = conf.getRecords(
            "SELECT COUNT(*) AS total FROM tbl_applications WHERE status='Pending'"
        );
        if (rsPending.next()) {
            lblPendingAdoptionCount.setText(String.valueOf(rsPending.getInt("total")));
        }

        // 5. APPROVED ADOPTIONS
        java.sql.ResultSet rsApproved = conf.getRecords(
            "SELECT COUNT(*) AS total FROM tbl_applications WHERE status='Approved'"
        );
        if (rsApproved.next()) {
            lbltotalaprroveadoptions.setText(String.valueOf(rsApproved.getInt("total")));
        }

        // 6. TOTAL ADOPTED
        java.sql.ResultSet rsAdopted = conf.getRecords(
            "SELECT COUNT(*) AS total FROM tbl_Dogs WHERE status='Adopted'"
        );
        if (rsAdopted.next()) {
            lbltotaladopted.setText(String.valueOf(rsAdopted.getInt("total")));
        }

    } catch (Exception e) {
        javax.swing.JOptionPane.showMessageDialog(this, "Error fetching counts: " + e.getMessage());
        e.printStackTrace();
    }
}
private javax.swing.JPanel createActivityRow(String message, String timeAgo, String iconPath) {
    javax.swing.JPanel row = new javax.swing.JPanel();
    row.setLayout(new java.awt.BorderLayout(15, 0)); 
    row.setBackground(java.awt.Color.WHITE);
    row.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 15, 10, 15));
    row.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, 50)); 
    
    // --- HOVER EFFECT LOGIC ---
    row.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            row.setBackground(new java.awt.Color(240, 230, 255)); // Light Purple Hover
            row.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            row.setBackground(java.awt.Color.WHITE); // Balik sa Puti
        }
    });

    // 1. Icon / Picture
    javax.swing.JLabel lblIcon = new javax.swing.JLabel();
    try {
        java.net.URL imgURL = getClass().getResource(iconPath);
        if (imgURL != null) {
            javax.swing.ImageIcon originalIcon = new javax.swing.ImageIcon(imgURL);
            java.awt.Image scaledImg = originalIcon.getImage().getScaledInstance(30, 30, java.awt.Image.SCALE_SMOOTH);
            lblIcon.setIcon(new javax.swing.ImageIcon(scaledImg));
        } else {
            lblIcon.setText("🐾"); 
        }
    } catch (Exception e) {
        lblIcon.setText("🐾"); 
    }

    // 2. Message
    javax.swing.JLabel lblMessage = new javax.swing.JLabel(message);
    lblMessage.setFont(new java.awt.Font("Times New Roman", java.awt.Font.PLAIN, 14));

    // 3. Time Ago
    javax.swing.JLabel lblTime = new javax.swing.JLabel(timeAgo);
    lblTime.setForeground(new java.awt.Color(150, 150, 150));
    lblTime.setFont(new java.awt.Font("Times New Roman", java.awt.Font.PLAIN, 12));

    row.add(lblIcon, java.awt.BorderLayout.WEST);
    row.add(lblMessage, java.awt.BorderLayout.CENTER);
    row.add(lblTime, java.awt.BorderLayout.EAST);

    // Bottom border para naay separation ang matag row
    row.setBorder(javax.swing.BorderFactory.createCompoundBorder(
        javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(245, 245, 245)),
        javax.swing.BorderFactory.createEmptyBorder(10, 15, 10, 15)
    ));

    return row;
}
private void displayRecentActivity() {
    pnlActivityFeed.removeAll(); // Limpyohan ang panel sa dili pa i-add ang bag-o
    config.config conf = new config.config();

    // SQL Query: Gi-wrap nato sa subquery (SELECT * FROM (...)) 
    // para ang ORDER BY mo-apply sa tanang gi-combine nga records.
    String query = 
        "SELECT * FROM (" +
        "  SELECT 'adoption' as type, d.name as dog_name, acc.full_name as user_name, a.status as info, a.application_date as activity_date " +
        "  FROM tbl_applications a " +
        "  JOIN tbl_Dogs d ON a.dog_id = d.dog_id " +
        "  JOIN tbl_account acc ON a.adopter_id = acc.u_id " +
        "  UNION ALL " +
        "  SELECT 'new_dog' as type, name as dog_name, 'System' as user_name, " +
        "  CASE WHEN status = 'Surrendered' THEN 'Surrendered to shelter' ELSE 'New dog added' END as info, " +
        "  date_added as activity_date " +
        "  FROM tbl_Dogs" +
        ") AS combined_data " +
        "ORDER BY datetime(activity_date) DESC LIMIT 10"; // DESC para mag-una ang pinaka-bag-o

    try {
        java.sql.ResultSet rs = conf.getRecords(query);
        while (rs.next()) {
            String type = rs.getString("type");
            String dogName = rs.getString("dog_name");
            String userName = rs.getString("user_name");
            String info = rs.getString("info");
            String rawDate = rs.getString("activity_date");

            String relativeTime = getRelativeTime(rawDate); 
            String message;
            String iconPath;

            if (type.equals("adoption")) {
                message = dogName + " application " + info.toLowerCase() + " by " + userName;
                // Icon logic
                if (info.equalsIgnoreCase("Approved")) iconPath = "/images/verify.png";
                else if (info.equalsIgnoreCase("Rejected")) iconPath = "/images/x-button.png";
                else iconPath = "/images/time.png";
            } else {
                message = (info.contains("Surrendered")) 
                          ? "Dog " + dogName + " was surrendered" 
                          : "New dog " + dogName + " added";
                iconPath = "/images/plus1.png"; 
            }

            pnlActivityFeed.add(createActivityRow(message, relativeTime, iconPath));
        }
    } catch (Exception e) {
        System.out.println("Activity Feed Error: " + e.getMessage());
    }

    pnlActivityFeed.revalidate();
    pnlActivityFeed.repaint();
}

private String getRelativeTime(String dbDate) {
    if (dbDate == null || dbDate.isEmpty()) return "Unknown";
    try {
        // I-adjust ang format depende sa unsa ang hitsura sa imong date sa SQLite
        // Kasagaran: "yyyy-MM-dd HH:mm:ss"
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        java.util.Date past = sdf.parse(dbDate);
        java.util.Date now = new java.util.Date();
        
        long seconds = java.util.concurrent.TimeUnit.MILLISECONDS.toSeconds(now.getTime() - past.getTime());
        long minutes = java.util.concurrent.TimeUnit.MILLISECONDS.toMinutes(now.getTime() - past.getTime());
        long hours   = java.util.concurrent.TimeUnit.MILLISECONDS.toHours(now.getTime() - past.getTime());
        long days    = java.util.concurrent.TimeUnit.MILLISECONDS.toDays(now.getTime() - past.getTime());

        if (seconds < 60) return "Just now";
        else if (minutes < 60) return minutes + " mins ago";
        else if (hours < 24) return hours + " hours ago";
        else if (days == 1) return "Yesterday";
        else return days + " days ago";
        
    } catch (Exception e) {
        return dbDate; // I-balik ang original date kung naay error sa pag-parse
    }
}
private void displayDogStatusChart() {
    DefaultPieDataset dataset = new DefaultPieDataset();
    config.config conf = new config.config();

    try {
        // GI-COMBINE ANG DUHA KA TABLES (tbl_Dogs + tbl_surrender)
        String query = 
            "SELECT status, COUNT(*) as count FROM tbl_Dogs GROUP BY status " +
            "UNION ALL " +
            "SELECT 'Surrendered' as status, COUNT(*) as count FROM tbl_surrender"; 

        java.sql.ResultSet rs = conf.getRecords(query);

        while (rs.next()) {
            // I-add ang data sa dataset (Available, Adopted, Pending, + Surrendered)
            dataset.setValue(rs.getString("status"), rs.getInt("count"));
        }

        JFreeChart chart = ChartFactory.createPieChart("Dog Status Summary", dataset, true, true, false);
        
        // --- STYLING ---
        PiePlot plot = (PiePlot) chart.getPlot();
        plot.setSectionPaint("Available", new Color(102, 178, 255));
        plot.setSectionPaint("Adopted", new Color(153, 102, 255));
        plot.setSectionPaint("Pending", new Color(255, 204, 153));
        plot.setSectionPaint("Surrendered", new Color(255, 153, 153)); // Pinkish Red para sa Surrender
        
        // Pakit-on ang labels nga naay numero {1}
        plot.setLabelGenerator(new StandardPieSectionLabelGenerator("{0}: {1}"));
        plot.setBackgroundPaint(Color.WHITE);
        plot.setOutlineVisible(false);

        ChartPanel chartPanel = new ChartPanel(chart);
        pnlChart.removeAll();
        pnlChart.setLayout(new java.awt.BorderLayout());
        pnlChart.add(chartPanel, java.awt.BorderLayout.CENTER);
        pnlChart.revalidate();
        pnlChart.repaint();
        
    } catch (Exception e) {
        System.out.println("Chart Error: " + e.getMessage());
    }
}

  private void setupStatCards() {
    // 🎨 Color Config base sa imong theme
    Color hoverColor = new Color(220, 200, 255); // Lila / Light Purple
    Color defaultColor = new Color(204, 153, 255); // Original Violet

    // --- 1. TOTAL DOGS (jPanel4) -> Manage Dogs ---
    jPanel4.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    jPanel4.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            new manageDogs().setVisible(true);
            adminDashboard.this.dispose();
        }
        public void mouseEntered(java.awt.event.MouseEvent evt) { jPanel4.setBackground(hoverColor); }
        public void mouseExited(java.awt.event.MouseEvent evt) { jPanel4.setBackground(defaultColor); }
    });

    // --- 2. TOTAL ADOPTERS (jPanel5) -> Adopters Dashboard ---
    jPanel5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    jPanel5.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            new adoptersDashboard().setVisible(true);
            adminDashboard.this.dispose();
        }
        public void mouseEntered(java.awt.event.MouseEvent evt) { jPanel5.setBackground(hoverColor); }
        public void mouseExited(java.awt.event.MouseEvent evt) { jPanel5.setBackground(defaultColor); }
    });

    // --- 3. PENDING ADOPTIONS (jPanel6) -> Adoption Dashboard ---
    jPanel6.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    jPanel6.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            new adoptionDashboard().setVisible(true);
            adminDashboard.this.dispose();
        }
        public void mouseEntered(java.awt.event.MouseEvent evt) { jPanel6.setBackground(hoverColor); }
        public void mouseExited(java.awt.event.MouseEvent evt) { jPanel6.setBackground(defaultColor); }
    });

    // --- 4. APPROVE ADOPTIONS (jPanel7) -> Adoption Dashboard ---
    //
    jPanel7.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    jPanel7.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            // Mo-diretso gihapon sa Adoption Dashboard para ma-manage ang approvals
            new adoptionDashboard().setVisible(true);
            adminDashboard.this.dispose();
        }
        public void mouseEntered(java.awt.event.MouseEvent evt) { jPanel7.setBackground(hoverColor); }
        public void mouseExited(java.awt.event.MouseEvent evt) { jPanel7.setBackground(defaultColor); }
    });

    // --- 5. TOTAL ADOPTED (jPanel8) -> Reports ---
    // Tungod kay "Total Adopted" kini, mas maayo kon moadto kini sa Reports page
    jPanel8.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
    jPanel8.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            new reports().setVisible(true); 
            adminDashboard.this.dispose();
        }
        public void mouseEntered(java.awt.event.MouseEvent evt) { jPanel8.setBackground(hoverColor); }
        public void mouseExited(java.awt.event.MouseEvent evt) { jPanel8.setBackground(defaultColor); }
    });
}
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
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
        lbltotaladoptercount = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        lblPendingAdoptionCount = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jLabel12 = new javax.swing.JLabel();
        lbltotalaprroveadoptions = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jPanel8 = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        lbltotaladopted = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        pnlActivityFeed = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();
        jLabel16 = new javax.swing.JLabel();
        pnlChart = new javax.swing.JPanel();
        jPanel10 = new javax.swing.JPanel();
        jLabel20 = new javax.swing.JLabel();
        jPanel12 = new javax.swing.JPanel();
        jLabel21 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        jPanel13 = new javax.swing.JPanel();
        jLabel22 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        jPanel14 = new javax.swing.JPanel();
        jLabel23 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        jPanel15 = new javax.swing.JPanel();
        jLabel25 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowActivated(java.awt.event.WindowEvent evt) {
                formWindowActivated(evt);
            }
        });
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(204, 153, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/logo.png"))); // NOI18N
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(-170, -20, 310, 100));

        jLabel2.setFont(new java.awt.Font("Times New Roman", 0, 24)); // NOI18N
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("ADMIN DASHBOARD");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 0, 780, 70));

        jPanel3.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 870, 70));

        jPanel2.setBackground(new java.awt.Color(204, 153, 255));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/home-page (1).png"))); // NOI18N
        jLabel3.setText("Dashboard");
        jLabel3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel3MouseClicked(evt);
            }
        });
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 160, 30));

        jLabel4.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw.png"))); // NOI18N
        jLabel4.setText("Manage Dogs");
        jLabel4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel4MouseClicked(evt);
            }
        });
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 110, 160, 30));

        jLabel5.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/love.png"))); // NOI18N
        jLabel5.setText("Adopters");
        jLabel5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel5MouseClicked(evt);
            }
        });
        jPanel2.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, 160, 170, 30));

        jLabel6.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/google-forms.png"))); // NOI18N
        jLabel6.setText("Adoption");
        jLabel6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel6MouseClicked(evt);
            }
        });
        jPanel2.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, 210, 170, 30));

        jLabel7.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/group.png"))); // NOI18N
        jLabel7.setText("Users");
        jLabel7.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel7MouseClicked(evt);
            }
        });
        jPanel2.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, 260, 170, 30));

        jLabel8.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/user (1).png"))); // NOI18N
        jLabel8.setText("Account");
        jLabel8.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel8MouseClicked(evt);
            }
        });
        jPanel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, 360, 170, 30));

        jPanel3.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 160, 390));

        jPanel4.setBackground(new java.awt.Color(204, 153, 255));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel9.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel9.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel9.setText("Total Dogs");
        jPanel4.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 130, 30));
        jPanel4.add(lblTotalDogsCount, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 40, 100, 50));

        jLabel14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw (1).png"))); // NOI18N
        jPanel4.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 50, 60, 40));

        jPanel3.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 80, 130, 90));

        jPanel5.setBackground(new java.awt.Color(204, 153, 255));
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel10.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel10.setText("Total Adopters");
        jPanel5.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 130, 30));
        jPanel5.add(lbltotaladoptercount, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 40, 90, 50));

        jLabel15.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/dog2.png"))); // NOI18N
        jPanel5.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 40, 50, 50));

        jPanel3.add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 80, 130, 90));

        jPanel6.setBackground(new java.awt.Color(204, 153, 255));
        jPanel6.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel11.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel11.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel11.setText("Pending Adoptions");
        jPanel6.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 130, 30));
        jPanel6.add(lblPendingAdoptionCount, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 40, 100, 50));

        jLabel17.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/wall-clock.png"))); // NOI18N
        jPanel6.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 50, 60, 40));

        jPanel3.add(jPanel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 80, 130, 90));

        jPanel7.setBackground(new java.awt.Color(204, 153, 255));
        jPanel7.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel12.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel12.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel12.setText("Approve Adoptions");
        jPanel7.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 130, 30));
        jPanel7.add(lbltotalaprroveadoptions, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 40, 100, 50));

        jLabel18.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/check-circle.png"))); // NOI18N
        jPanel7.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 50, 40, 40));

        jPanel3.add(jPanel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 80, 130, 90));

        jPanel8.setBackground(new java.awt.Color(204, 153, 255));
        jPanel8.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel13.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel13.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel13.setText("Total Adopted");
        jPanel8.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 130, 30));

        jLabel19.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/adoption.png"))); // NOI18N
        jPanel8.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 40, 60, 50));
        jPanel8.add(lbltotaladopted, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 40, 110, 50));

        jPanel3.add(jPanel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 80, 130, 90));

        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        pnlActivityFeed.setLayout(new javax.swing.BoxLayout(pnlActivityFeed, javax.swing.BoxLayout.Y_AXIS));
        jScrollPane1.setViewportView(pnlActivityFeed);

        jPanel3.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 200, 410, 250));

        jPanel9.setBackground(new java.awt.Color(204, 153, 255));
        jPanel9.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel16.setBackground(new java.awt.Color(204, 153, 255));
        jLabel16.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel16.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel16.setText("Recent Activity");
        jPanel9.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 120, 20));

        jPanel3.add(jPanel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 180, 120, 20));

        pnlChart.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel3.add(pnlChart, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 180, 270, 160));

        jPanel10.setBackground(new java.awt.Color(255, 255, 255));
        jPanel10.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel20.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel20.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel20.setText("Quick Actions");
        jPanel10.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 270, 20));

        jPanel12.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel21.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        jLabel21.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel21.setText("Add Dog");
        jPanel12.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 50, 60, 20));

        jLabel27.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel27.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/plus.png"))); // NOI18N
        jPanel12.add(jLabel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 60, 50));

        jPanel10.add(jPanel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 30, 60, 70));

        jPanel13.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel22.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        jLabel22.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel22.setText("Add Users");
        jPanel13.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 50, 60, 20));

        jLabel28.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel28.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/user.png"))); // NOI18N
        jPanel13.add(jLabel28, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 60, 50));

        jPanel10.add(jPanel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 30, 60, 70));

        jPanel14.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel23.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        jLabel23.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel23.setText("Approve");
        jPanel14.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 40, 60, -1));

        jLabel24.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        jLabel24.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel24.setText("Adoption");
        jPanel14.add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 50, 60, 20));

        jLabel29.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel29.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/tick.png"))); // NOI18N
        jPanel14.add(jLabel29, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 60, 40));

        jPanel10.add(jPanel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 30, 60, 70));

        jPanel15.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel25.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        jLabel25.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel25.setText("Generate");
        jPanel15.add(jLabel25, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 40, 60, -1));

        jLabel26.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        jLabel26.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel26.setText("Reports");
        jPanel15.add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 50, 60, 20));

        jLabel30.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel30.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/report.png"))); // NOI18N
        jPanel15.add(jLabel30, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 60, 40));

        jPanel10.add(jPanel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 30, 60, 70));

        jPanel3.add(jPanel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 350, 270, 100));

        getContentPane().add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 870, 460));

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
    manageDogs ad = new manageDogs();
    ad.setVisible(true);
    this.dispose();
    }//GEN-LAST:event_jLabel4MouseClicked

    private void jLabel5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel5MouseClicked
      resetSidebar();
      setActive(jLabel5);
     jLabel5.setOpaque(true);
    jLabel5.setBackground(java.awt.Color.WHITE);
    adoptersDashboard ad = new adoptersDashboard();
    ad.setVisible(true);
    this.dispose();
    }//GEN-LAST:event_jLabel5MouseClicked

    private void jLabel6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel6MouseClicked
    resetSidebar();
    setActive(jLabel6);
    jLabel6.setOpaque(true);
    jLabel6.setBackground(java.awt.Color.WHITE);
      adoptionDashboard ad = new adoptionDashboard();
    ad.setVisible(true);
    this.dispose();
    }//GEN-LAST:event_jLabel6MouseClicked

    private void jLabel7MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel7MouseClicked
        resetSidebar();
        setActive(jLabel7);
        jLabel7.setOpaque(true);
    jLabel7.setBackground(java.awt.Color.WHITE);
     userTable ut = new userTable();
    ut.setVisible(true);
     this.dispose();
    }//GEN-LAST:event_jLabel7MouseClicked

    private void jLabel8MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel8MouseClicked
        resetSidebar();
        setActive(jLabel8);
        jLabel8.setOpaque(true);
    jLabel8.setBackground(java.awt.Color.WHITE);
    
    accounts acc = new accounts();
    acc.setVisible(true);
    this.dispose();

    }//GEN-LAST:event_jLabel8MouseClicked

    private void formWindowActivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowActivated
        if (UserSession.getName() == null || UserSession.getName().isEmpty()) {
        javax.swing.JOptionPane.showMessageDialog(this, "Please log in first");
        new landingForm().setVisible(true);  
        this.dispose();  
        return;  // exit the method, no need for inner if
    }

    // If user is logged in, update counts
    updateDashboardCounts();
    displayRecentActivity();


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
            java.util.logging.Logger.getLogger(adminDashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(adminDashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(adminDashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(adminDashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new adminDashboard().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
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
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel15;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblPendingAdoptionCount;
    private javax.swing.JLabel lblTotalDogsCount;
    private javax.swing.JLabel lbltotaladopted;
    private javax.swing.JLabel lbltotaladoptercount;
    private javax.swing.JLabel lbltotalaprroveadoptions;
    private javax.swing.JPanel pnlActivityFeed;
    private javax.swing.JPanel pnlChart;
    // End of variables declaration//GEN-END:variables
}

