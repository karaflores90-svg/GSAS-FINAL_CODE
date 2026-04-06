/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package staff;

/**
 *
 * @author elinapajo
 */
public class ReportsFrame extends javax.swing.JFrame {

    /**
     * Creates new form ReportsFrame
     */
    public ReportsFrame() {
        initComponents();
        this.setLocationRelativeTo(null); // I-center sa screen
    this.setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

    // I-set ang frame nga focusable para mo-work ang KeyListener
    this.setFocusable(true);
    this.requestFocusInWindow();

    // SHORTCUT: Ctrl + P para mo-print
    this.addKeyListener(new java.awt.event.KeyAdapter() {
        @Override
        public void keyPressed(java.awt.event.KeyEvent evt) {
            if (evt.isControlDown() && evt.getKeyCode() == java.awt.event.KeyEvent.VK_P) {
                printSurrenderReceipt();
            }
        }
    });

    }

  public void printSurrenderReceipt() {
    // Kinahanglan nato i-print ang tibuok frame contents
    // I-target nato ang main content pane
    java.awt.Container printArea = this.getContentPane();

    java.awt.print.PrinterJob job = java.awt.print.PrinterJob.getPrinterJob();
    job.setJobName("Surrender Receipt - ID: " + lbl_id.getText());

    job.setPrintable(new java.awt.print.Printable() {
       @Override
public int print(java.awt.Graphics pg, java.awt.print.PageFormat pf, int pageNum) {
    if (pageNum > 0) return java.awt.print.Printable.NO_SUCH_PAGE;

    java.awt.Graphics2D g2 = (java.awt.Graphics2D) pg;
    g2.translate(pf.getImageableX(), pf.getImageableY());

    // --- I-ADD KINI NGA MGA LINYA ---
    g2.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_ON);
    g2.setRenderingHint(java.awt.RenderingHints.KEY_TEXT_ANTIALIASING, java.awt.RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
    g2.setRenderingHint(java.awt.RenderingHints.KEY_FRACTIONALMETRICS, java.awt.RenderingHints.VALUE_FRACTIONALMETRICS_ON);
    // --------------------------------

    double scale = Math.min(pf.getImageableWidth() / printArea.getWidth(), 
                            pf.getImageableHeight() / printArea.getHeight());
    g2.scale(scale, scale);

    printArea.printAll(g2); 
    return java.awt.print.Printable.PAGE_EXISTS;

        }
    });

    // Mogamit og standard attributes
    javax.print.attribute.PrintRequestAttributeSet attributes = new javax.print.attribute.HashPrintRequestAttributeSet();
    
    if (job.printDialog(attributes)) {
        try {
            job.print(attributes);
        } catch (java.awt.print.PrinterException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Print Error: " + e.getMessage());
        }
    }
}
  public void showPreview() {
    // Mokuha og screenshot sa imong frame
    java.awt.image.BufferedImage image = new java.awt.image.BufferedImage(
        this.getWidth(), this.getHeight(), java.awt.image.BufferedImage.TYPE_INT_RGB
    );
    java.awt.Graphics2D g = image.createGraphics();
    this.getContentPane().printAll(g);
    g.dispose();

    // I-pakita sa dialog
    javax.swing.JOptionPane.showMessageDialog(this, new javax.swing.JLabel(new javax.swing.ImageIcon(
        image.getScaledInstance((int)(this.getWidth()*0.6), (int)(this.getHeight()*0.6), java.awt.Image.SCALE_SMOOTH)
    )), "Receipt Preview", javax.swing.JOptionPane.PLAIN_MESSAGE);
}
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLable7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        lbl_id = new javax.swing.JLabel();
        lbl_owner = new javax.swing.JLabel();
        lbl_dog = new javax.swing.JLabel();
        lbl_breed = new javax.swing.JLabel();
        lbl_date = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(400, 600));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(204, 153, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 153, 255), 9));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/logo.png"))); // NOI18N
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(-220, -40, 280, 140));

        jLabel7.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel7.setText("OFFICIAL SURRENDER ACKNOWLEDGMENT");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 0, 330, 70));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 390, 70));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel4.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jLabel4.setText("Transaction ID:");
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 40, 140, 40));

        jLabel5.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jLabel5.setText("Foster Parent:");
        jPanel2.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 110, 110, 30));

        jLable7.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jLable7.setText("Dog Name:");
        jPanel2.add(jLable7, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 170, 100, 30));

        jLabel8.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jLabel8.setText("Breed:");
        jPanel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 230, 70, 30));

        jLabel9.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jLabel9.setText("Date Surrendered: ");
        jPanel2.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 280, 150, 60));

        jLabel1.setFont(new java.awt.Font("Times New Roman", 2, 18)); // NOI18N
        jLabel1.setText("Thank you for supporting our shelter!");
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 370, 370, 40));

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("______________________________");
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 440, 230, 20));

        jLabel3.setFont(new java.awt.Font("Times New Roman", 2, 18)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("Staff Signature");
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 460, 180, 30));

        lbl_id.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        lbl_id.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jPanel2.add(lbl_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 40, 190, 40));

        lbl_owner.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        lbl_owner.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jPanel2.add(lbl_owner, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 110, 190, 40));

        lbl_dog.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        lbl_dog.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jPanel2.add(lbl_dog, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 170, 200, 40));

        lbl_breed.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        lbl_breed.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jPanel2.add(lbl_breed, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 230, 190, 40));

        lbl_date.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        lbl_date.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jPanel2.add(lbl_date, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 290, 190, 40));

        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw-print (1).png"))); // NOI18N
        jPanel2.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 30, 60, 70));

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/sitting-dog.png"))); // NOI18N
        jPanel2.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 190, 80, 60));

        jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw-print.png"))); // NOI18N
        jPanel2.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 370, 60, 40));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 630, 530));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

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
            java.util.logging.Logger.getLogger(ReportsFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ReportsFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ReportsFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ReportsFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ReportsFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JLabel jLable7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    public javax.swing.JLabel lbl_breed;
    public javax.swing.JLabel lbl_date;
    public javax.swing.JLabel lbl_dog;
    public javax.swing.JLabel lbl_id;
    public javax.swing.JLabel lbl_owner;
    // End of variables declaration//GEN-END:variables
}
