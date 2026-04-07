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
public class CertificateFrame extends javax.swing.JFrame {

    /**
     * Creates new form CertificateFrame
     */
    public CertificateFrame() {
        initComponents();
        this.setLocationRelativeTo(null);
    this.setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

   this.addKeyListener(new java.awt.event.KeyAdapter() {
    @Override
    public void keyPressed(java.awt.event.KeyEvent evt) {
        // Ctrl + P para sa Preview una, unya Print
        if (evt.isControlDown() && evt.getKeyCode() == java.awt.event.KeyEvent.VK_P) {
            showPrintPreview(); 
        }
    }
});
    
    // Siguraduha nga ang frame "focusable" para mo-work ang shortcut
    this.setFocusable(true);

    }

  public void printCertificate() {
    javax.swing.JPanel printArea = jPanel1; // Siguraduha nga mao ni ang main panel wrapper

    java.awt.print.PrinterJob job = java.awt.print.PrinterJob.getPrinterJob();
    job.setJobName("Adoption Certificate - " + lbl_dogname.getText());

    job.setPrintable(new java.awt.print.Printable() {
        @Override
        public int print(java.awt.Graphics pg, java.awt.print.PageFormat pf, int pageNum) {
            if (pageNum > 0) return java.awt.print.Printable.NO_SUCH_PAGE;

            java.awt.Graphics2D g2 = (java.awt.Graphics2D) pg;
            
            // I-adjust ang graphics sa Printable area sa papel
            g2.translate(pf.getImageableX(), pf.getImageableY());
            
            // I-calculate ang scaling para mo-fit ang certificate sa papel (Landscape)
            double scale = Math.min(pf.getImageableWidth() / printArea.getWidth(), 
                                    pf.getImageableHeight() / printArea.getHeight());
            g2.scale(scale, scale);

            // Mao ni ang pinaka-importante: printAll ang gamiton
            printArea.printAll(g2); 
            
            return java.awt.print.Printable.PAGE_EXISTS;
        }
    });

    // I-set ang attributes para Landscape kay horizontal imong design
    javax.print.attribute.PrintRequestAttributeSet attributes = new javax.print.attribute.HashPrintRequestAttributeSet();
    attributes.add(javax.print.attribute.standard.OrientationRequested.LANDSCAPE);

    if (job.printDialog(attributes)) { 
        try {
            job.print(attributes);
        } catch (java.awt.print.PrinterException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error printing: " + e.getMessage());
        }
    }

}
  public void showPrintPreview() {
    // 1. Paghimo og image gikan sa imong jPanel1
    java.awt.image.BufferedImage image = new java.awt.image.BufferedImage(
        jPanel1.getWidth(), jPanel1.getHeight(), java.awt.image.BufferedImage.TYPE_INT_RGB
    );
    java.awt.Graphics2D g = image.createGraphics();
    jPanel1.printAll(g); // Importante: printAll gihapon ang gamiton
    g.dispose();

    // 2. I-display ang image sa usa ka JOptionPane
    javax.swing.JLabel imageLabel = new javax.swing.JLabel(new javax.swing.ImageIcon(
        image.getScaledInstance((int)(jPanel1.getWidth()*0.7), (int)(jPanel1.getHeight()*0.7), java.awt.Image.SCALE_SMOOTH)
    ));
    
    int result = javax.swing.JOptionPane.showConfirmDialog(
        this, 
        new javax.swing.JScrollPane(imageLabel), 
        "Print Preview (70% Scale)", 
        javax.swing.JOptionPane.OK_CANCEL_OPTION, 
        javax.swing.JOptionPane.PLAIN_MESSAGE
    );

    // 3. Kon mo-OK ang user sa preview, i-deretso og print
    if (result == javax.swing.JOptionPane.OK_OPTION) {
        printCertificate();
    }
}
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        lbl_adopter = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        lbl_dogname = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel23 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        jLabel31 = new javax.swing.JLabel();
        jLabel32 = new javax.swing.JLabel();
        jLabel33 = new javax.swing.JLabel();
        jLabel34 = new javax.swing.JLabel();
        jLabel35 = new javax.swing.JLabel();
        jLabel36 = new javax.swing.JLabel();
        jLabel37 = new javax.swing.JLabel();
        lbl_date = new javax.swing.JLabel();
        jLabel39 = new javax.swing.JLabel();
        jLabel40 = new javax.swing.JLabel();
        jLabel41 = new javax.swing.JLabel();
        jLabel42 = new javax.swing.JLabel();
        jLabel44 = new javax.swing.JLabel();
        jLabel43 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowActivated(java.awt.event.WindowEvent evt) {
                formWindowActivated(evt);
            }
        });
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw3.png"))); // NOI18N
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 0, 20, 30));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw3.png"))); // NOI18N
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 0, 20, 30));

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw3.png"))); // NOI18N
        jPanel2.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, 20, 30));

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw3.png"))); // NOI18N
        jPanel2.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 0, 20, 30));

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw3.png"))); // NOI18N
        jPanel2.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 20, 20, 30));

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw3.png"))); // NOI18N
        jPanel2.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 0, 20, 30));

        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw3.png"))); // NOI18N
        jPanel2.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 20, 20, 30));

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw3.png"))); // NOI18N
        jPanel2.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 0, 20, 30));

        jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw3.png"))); // NOI18N
        jPanel2.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 20, 20, 30));

        jLabel13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw3.png"))); // NOI18N
        jPanel2.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 0, 20, 30));

        jLabel14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw3.png"))); // NOI18N
        jPanel2.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 20, 20, 30));

        jLabel15.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw3.png"))); // NOI18N
        jPanel2.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 0, 20, 30));

        jLabel16.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw3.png"))); // NOI18N
        jPanel2.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 20, 20, 30));

        jLabel17.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw3.png"))); // NOI18N
        jPanel2.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 20, 20, 30));

        jLabel18.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw3.png"))); // NOI18N
        jPanel2.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 20, 20, 30));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 450, 710, 50));

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw3.png"))); // NOI18N
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 0, 20, 30));

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw3.png"))); // NOI18N
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 20, 20, 30));

        jLabel1.setFont(new java.awt.Font("Times New Roman", 3, 36)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Certificate of Adoption");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 50, 710, 80));

        jLabel19.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw3.png"))); // NOI18N
        jPanel1.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 20, 20, 30));

        jLabel20.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jLabel20.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel20.setText("THIS IS TO CERTIFY THAT");
        jPanel1.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 110, 710, 80));

        lbl_adopter.setFont(new java.awt.Font("Times New Roman", 2, 18)); // NOI18N
        lbl_adopter.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_adopter.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        jPanel1.add(lbl_adopter, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 170, 250, 40));

        jLabel21.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jLabel21.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel21.setText("HAS OFFICIALLY ADOPTED");
        jPanel1.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 220, 710, 50));

        lbl_dogname.setFont(new java.awt.Font("Times New Roman", 2, 18)); // NOI18N
        lbl_dogname.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_dogname.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        jPanel1.add(lbl_dogname, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 280, 250, 40));

        jLabel22.setFont(new java.awt.Font("Times New Roman", 2, 18)); // NOI18N
        jLabel22.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel22.setText("PROMISING A LIFETIME OF LOVE, HAPPINESS, AND EXTRA TREATS");
        jPanel1.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 330, 710, 60));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0), 3));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel23.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw3.png"))); // NOI18N
        jPanel3.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 0, 20, 30));

        jLabel24.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw3.png"))); // NOI18N
        jPanel3.add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 0, 20, 30));

        jLabel25.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw3.png"))); // NOI18N
        jPanel3.add(jLabel25, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, 20, 30));

        jLabel26.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw3.png"))); // NOI18N
        jPanel3.add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 0, 20, 30));

        jLabel27.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw3.png"))); // NOI18N
        jPanel3.add(jLabel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 20, 20, 30));

        jLabel28.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw3.png"))); // NOI18N
        jPanel3.add(jLabel28, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 0, 20, 30));

        jLabel29.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw3.png"))); // NOI18N
        jPanel3.add(jLabel29, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 20, 20, 30));

        jLabel30.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw3.png"))); // NOI18N
        jPanel3.add(jLabel30, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 0, 20, 30));

        jLabel31.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw3.png"))); // NOI18N
        jPanel3.add(jLabel31, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 20, 20, 30));

        jLabel32.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw3.png"))); // NOI18N
        jPanel3.add(jLabel32, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 0, 20, 30));

        jLabel33.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw3.png"))); // NOI18N
        jPanel3.add(jLabel33, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 20, 20, 30));

        jLabel34.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw3.png"))); // NOI18N
        jPanel3.add(jLabel34, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 0, 20, 30));

        jLabel35.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw3.png"))); // NOI18N
        jPanel3.add(jLabel35, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 20, 20, 30));

        jLabel36.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw3.png"))); // NOI18N
        jPanel3.add(jLabel36, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 20, 20, 30));

        jLabel37.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw3.png"))); // NOI18N
        jPanel3.add(jLabel37, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 20, 20, 30));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 710, 50));

        lbl_date.setFont(new java.awt.Font("Times New Roman", 2, 18)); // NOI18N
        lbl_date.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_date.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        jPanel1.add(lbl_date, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 380, 250, 30));

        jLabel39.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel39.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw-print1.png"))); // NOI18N
        jPanel1.add(jLabel39, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 370, 710, 80));

        jLabel40.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        jPanel1.add(jLabel40, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 390, 250, 20));

        jLabel41.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel41.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel41.setText("Signature");
        jPanel1.add(jLabel41, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 410, 250, 30));

        jLabel42.setFont(new java.awt.Font("Times New Roman", 0, 14)); // NOI18N
        jLabel42.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel42.setText("Date");
        jPanel1.add(jLabel42, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 410, 250, 30));

        jLabel44.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel44.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/paw4.png"))); // NOI18N
        jPanel1.add(jLabel44, new org.netbeans.lib.awtextra.AbsoluteConstraints(-20, 60, 270, 320));

        jLabel43.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel43.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/dg.png"))); // NOI18N
        jPanel1.add(jLabel43, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 120, 230, 220));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 710, 500));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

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
            java.util.logging.Logger.getLogger(CertificateFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(CertificateFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(CertificateFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(CertificateFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new CertificateFrame().setVisible(true);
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
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel41;
    private javax.swing.JLabel jLabel42;
    private javax.swing.JLabel jLabel43;
    private javax.swing.JLabel jLabel44;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    public javax.swing.JLabel lbl_adopter;
    public javax.swing.JLabel lbl_date;
    public javax.swing.JLabel lbl_dogname;
    // End of variables declaration//GEN-END:variables
}
