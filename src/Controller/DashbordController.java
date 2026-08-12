/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.Produit;
import Model.StatProduit;
import Model.Vente;
import Model.VenteHistorique;
import Service.VenteService;
import Util.DbConnection;
import View.DashbordView;
import View.MainFrame;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Calendar;
import java.util.List;
import javax.swing.table.DefaultTableModel;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;

/**
 *
 * @author DX
 */
public class DashbordController {
    
    private DashbordView view;
       java.sql.Connection con = DbConnection.getConnection();
       DefaultTableModel tableModel = new DefaultTableModel(); 
       DefaultTableModel ModelBestProduct = new DefaultTableModel(); 
       DefaultTableModel model = new DefaultTableModel(); 
       MainFrame mainFrame ;



    public DashbordController(DashbordView view) {
        this.view = view;
        mainFrame =  new MainFrame();
       TotalProduits();
       AllProduit();
       bestProduct();
       ListOfDeleteProduct();
  
    }

    void AllProduit(){
        
         String sql = "select  p.Nom,c.Nom,l.quantite_disponible,p.Seuil_alerte" +
"                         from produit p join categori c on p.id_categori =c.Id_categorie join lot l on " +
"                        l.id_produit = p.Id_produit where l.quantite_disponible < p.Seuil_alerte";
         
        tableModel.addColumn("produit");
        tableModel.addColumn("Catégorie");
        tableModel.addColumn("Stock");
        tableModel.addColumn("Alerte"); 
        
        view.jTable2.setModel(tableModel);
        
        try {
            
             PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
               tableModel.addRow(new Object[]{
                   rs.getString("Nom"),
                   rs.getString("Nom"),
                   rs.getInt("quantite_disponible"),
                   rs.getInt("Seuil_alerte")
                   
               });
            }
              view.jTable2.setModel(tableModel);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }
    
  
      void bestProduct(){
        
         
        ModelBestProduct.addColumn("produit");
        ModelBestProduct.addColumn("Quantité vendue");
        view.jTable4.setModel(ModelBestProduct);
        
        try {
            String sql = "select p.Nom,sum(vd.quantite)as total_vendu from vente_detail vd join "
                    + "produit p on vd.id_produit= p.Id_produit group by p.Nom order by total_vendu desc LIMIT 10";
         
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
               ModelBestProduct.addRow(new Object[]{
                   rs.getString("Nom"),
                   rs.getInt("total_vendu"),
                   
               });
            }
              view.jTable4.setModel(ModelBestProduct);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }
    
    
    
   void TotalProduits(){
          String sql  = "select count(*) as total_produits from produit";
          String sql1 = "select count(id_client) as total_clients from client";
          
          String sql2 = "select count(Id_vente) as total_ventes from vente";
          String sql3 = "select SUM(total) as CA from vente";
          
          String sql4 = "select count(*) as nbre from vente where Date(date_vente) = CURDATE()";
         
          String sql5 = "select count( Distinct id_client) as ClientV from vente,vente_detail where vente.id_vente= vente_detail.id_vente"; 
          String sql6 = "select count(*)as NBREPD from produit,lot where lot.id_produit=produit.`Id_produit` and +"
                  + "produit.`Seuil_alerte` > lot.quantite_disponible";


        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                view.jLabel8.setText(Integer.toString(rs.getInt("total_produits")) + " Produits");
            }
            
             PreparedStatement ps1 = con.prepareStatement(sql1);
             ResultSet rs1 = ps1.executeQuery();
             
                while(rs1.next()){
                view.jLabel28.setText(Integer.toString(rs1.getInt("total_clients")) +" Clients");
            }
                
             PreparedStatement ps2 = con.prepareStatement(sql2);
             ResultSet rs2 = ps2.executeQuery();
             
                while(rs2.next()){
                view.jLabel33.setText(Integer.toString(rs2.getInt("total_ventes")) +" Ventes");
            }
                
             PreparedStatement ps3 = con.prepareStatement(sql3);
             ResultSet rs3 = ps3.executeQuery();
             
                while(rs3.next()){
                view.jLabel10.setText(Integer.toString(rs3.getInt("CA"))+ " FCFA");
            }
                
             PreparedStatement ps4 = con.prepareStatement(sql4);
             ResultSet rs4 = ps4.executeQuery();
             
                while(rs4.next()){
                view.jLabel14.setText(Integer.toString(rs4.getInt("nbre"))+ " Produits");
            }
                
            PreparedStatement ps6 = con.prepareStatement(sql6);
            ResultSet rs6 = ps6.executeQuery();
             
                while(rs6.next()){
                view.jLabel12.setText(Integer.toString(rs6.getInt("NBREPD"))+ " Produits");
            }
                
               
                PreparedStatement ps5 = con.prepareStatement(sql5);
            ResultSet rs5 = ps5.executeQuery();
             
                while(rs5.next()){
                view.jLabel17.setText(Integer.toString(rs5.getInt("ClientV"))+ " Clients");
            }
              
        }
             catch (Exception e) {
            e.printStackTrace();
        }
   }
   
   
   void ListOfDeleteProduct(){
       
         model.addColumn("ID");
         model.addColumn("Nom");
         model.addColumn("Description");
         model.addColumn("Prix");
         model.addColumn("Seuil");
         model.addColumn("Photo");
         model.addColumn("Categorie");
         
         
        view.jTable1.setModel(model);
        
        
          String sql = "select * from produit where Statut=?";
          Produit p = new Produit();

        try {
            
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, "Inactif");
            
            ResultSet rs = pst.executeQuery();
            
            while(rs.next()){
                model.addRow(new Object[]{
                rs.getInt("Id_produit"),
                rs.getString("Nom"),
                rs.getDouble("Prix_vente"),
                rs.getInt("Seuil_alerte"),
                rs.getString("Photo"),
                rs.getInt("id_categori"),
                rs.getString("description")
                
                });
            }
            view.jTable1.setModel(model);
            System.err.println("methode getAll called " + con.getCatalog());
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
   }

 
  
    

}
