/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package View;

import Util.DbConnection;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.date.MonthConstants;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.general.DefaultPieDataset;
import org.jfree.data.time.Day;
import org.jfree.data.time.TimeSeries;
import org.jfree.data.time.TimeSeriesCollection;

/**
 *
 * @author DX
 */ 
public class Statistique extends javax.swing.JDialog {

   
    public Statistique(java.awt.Window parenWindow) {
         super(parenWindow, "MainFrame", ModalityType.APPLICATION_MODAL);
        initComponents();
         Diagramme8en_Barre();
         DiagrammeenLigne();
         DiagrammeCiculaire();
       barreClient();
         barreProduitFaible();
          setLocationRelativeTo(parenWindow);
    }
    
    
    void histograme(){
                TimeSeries series = new TimeSeries("ventes");
                
                series.add(new Day(1,MonthConstants.JANUARY,2023),100);
                series.add(new Day(2,MonthConstants.JANUARY,2023),100);
                series.add(new Day(3,MonthConstants.JANUARY,2023),100);
                series.add(new Day(4,MonthConstants.JANUARY,2023),100);
                series.add(new Day(5,MonthConstants.JANUARY,2023),100);
                    
               
        
                TimeSeriesCollection dataset = new TimeSeriesCollection();
                dataset.addSeries(series);
                
                JFreeChart chart =  ChartFactory.createTimeSeriesChart("ventes journalières", "Date", "Vente", dataset);
                  ChartPanel chartPanels = new ChartPanel(chart);
                 chartPanels.setPreferredSize(new Dimension(300,300));
                 jPanel4.setLayout(new BorderLayout());
                 jPanel4.add(chartPanels,BorderLayout.CENTER);
    }
    
    
    
    void barreClient(){
             DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        try {

            Connection con = DbConnection.getConnection();

            String sql =" select client.nom, count(vente.id_vente) as totalAchats from client join vente on "
                    + "client.id_client= vente.id_client group by client.id_client,client.nom order by totalAchats desc ";
                        
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                
                dataset.addValue(rs.getInt("totalAchats"),"Achats",rs.getString("nom"));
                System.err.println("jai recu les données");
               
            }
                    JFreeChart chart = ChartFactory.createBarChart("Clients les plus actifs", "Clients", "Nombre d'achats",  dataset);
                 ChartPanel chartPanel = new ChartPanel(chart);
                 chartPanel.setPreferredSize(new Dimension(300,300));
                 jPanel5.setLayout(new BorderLayout());
                 jPanel5.add(chartPanel,BorderLayout.CENTER);
//                 jPanel1.revalidate();
//                 jPanel1.repaint();

                  
        } 
        
        catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    
    void barreProduitFaible(){
              DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        try {

            Connection con = DbConnection.getConnection();

                String sql =
                    "select  p.Nom,l.quantite_disponible,p.Seuil_alerte" +
"                         from produit p join categori c on p.id_categori =c.Id_categorie join lot l on " +
"                        l.id_produit = p.Id_produit where l.quantite_disponible < p.Seuil_alerte";

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                
                dataset.addValue(rs.getInt("quantite_disponible")," Quantité", rs.getString("Nom"));
                System.err.println("jai recu les données");
               
            }
                    JFreeChart chart = ChartFactory.createBarChart("Produits en stock faible", "Produit", "Quantite",  dataset);
                 ChartPanel chartPanel = new ChartPanel(chart);
                 chartPanel.setPreferredSize(new Dimension(300,300));
                 jPanel3.setLayout(new BorderLayout());
                 jPanel3.add(chartPanel,BorderLayout.CENTER);
//                 jPanel1.revalidate();
//                 jPanel1.repaint();

                  
        } 
        
        catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    void DiagrammeCiculaire(){
          DefaultPieDataset dataset =new DefaultPieDataset();

        
         try {
           
     Connection con = DbConnection.getConnection();

               String sql =
                    "SELECT c.Nom, SUM(vd.quantite) AS total " +
                    "FROM vente_detail vd " +
                    "JOIN produit p ON vd.id_produit=p.Id_produit " +
                    "JOIN categori c ON p.id_categori=c.Id_categorie " +
                    "GROUP BY c.Nom ";

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

              while (rs.next()) {
                
                dataset.setValue(rs.getString("Nom"), rs.getInt("total"));
               
            }

        JFreeChart chart = ChartFactory.createPieChart("Répartitions des ventes par catégorie", dataset, true, true,false);
        

        
          ChartPanel chartPanel = new ChartPanel(chart);
                 chartPanel.setPreferredSize(new Dimension(300,300));
                 jPanel4.setLayout(new BorderLayout());
                 jPanel4.add(chartPanel,BorderLayout.CENTER);
                 
                 
                
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    void DiagrammeenLigne(){
        DefaultCategoryDataset dataset =new DefaultCategoryDataset();
        
         try {
             Connection con = DbConnection.getConnection();

            String sql =
                    "select DATE(date_vente) jour, sum(total) as Montant_total from vente "
                    + "group by DATE(date_vente)";

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                
                dataset.addValue(rs.getDouble("Montant_total")," Ventes", rs.getString("jour"));
                System.err.println("jai recu les données");
               
            }
             
            dataset.addValue(200, "Ventes", "Juin");

        
        JFreeChart chart = ChartFactory.createLineChart("Evolution des Ventes", "Date", "Montant", dataset);
          ChartPanel chartPanel = new ChartPanel(chart);
                 chartPanel.setPreferredSize(new Dimension(300,300));
                 jPanel2.setLayout(new BorderLayout());
                 jPanel2.add(chartPanel,BorderLayout.CENTER);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

   void Diagramme8en_Barre(){
         DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        try {

            Connection con = DbConnection.getConnection();

            String sql =
                    "SELECT c.Nom, SUM(vd.quantite) AS total " +
                    "FROM vente_detail vd " +
                    "JOIN produit p ON vd.id_produit=p.Id_produit " +
                    "JOIN categori c ON p.id_categori=c.Id_categorie " +
                    "GROUP BY c.Nom order by total desc Limit 5";

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                
                dataset.addValue(rs.getInt("total")," Quantité", rs.getString("Nom"));
                System.err.println("jai recu les données");
               
            }
                    JFreeChart chart = ChartFactory.createBarChart("Produits les plus vendus", "Produit", "Quantite",  dataset);
                 ChartPanel chartPanel = new ChartPanel(chart);
                 chartPanel.setPreferredSize(new Dimension(300,300));
                 jPanel1.setLayout(new BorderLayout());
                 jPanel1.add(chartPanel,BorderLayout.CENTER);
//                 jPanel1.revalidate();
//                 jPanel1.repaint();

                  
        } 
        
        catch (Exception e) {
            e.printStackTrace();
        }
   }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();

        setTitle("Statistiques  des ventes");
        setAutoRequestFocus(false);

        jTabbedPane1.setBackground(new java.awt.Color(255, 255, 255));
        jTabbedPane1.setTabLayoutPolicy(javax.swing.JTabbedPane.SCROLL_TAB_LAYOUT);
        jTabbedPane1.setTabPlacement(javax.swing.JTabbedPane.LEFT);
        jTabbedPane1.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 978, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 619, Short.MAX_VALUE)
        );

        jTabbedPane1.addTab("Produits les plus vendus", jPanel1);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 978, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 619, Short.MAX_VALUE)
        );

        jTabbedPane1.addTab("Evolution ventes", jPanel2);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 978, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 619, Short.MAX_VALUE)
        );

        jTabbedPane1.addTab("Produit faible", jPanel3);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 978, Short.MAX_VALUE)
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 619, Short.MAX_VALUE)
        );

        jTabbedPane1.addTab("Catgéorie", jPanel4);

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 978, Short.MAX_VALUE)
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 619, Short.MAX_VALUE)
        );

        jTabbedPane1.addTab("Clients les plus actifs", jPanel5);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane1)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(1, 1, 1)
                .addComponent(jTabbedPane1)
                .addContainerGap())
        );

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
            java.util.logging.Logger.getLogger(Statistique.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Statistique.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Statistique.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Statistique.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                //  new Statistique().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JTabbedPane jTabbedPane1;
    // End of variables declaration//GEN-END:variables
}
