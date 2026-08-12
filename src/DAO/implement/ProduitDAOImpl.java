/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO.implement;

import java.sql.*;
import DAO.ProduitDAO;
import Model.Produit;
import Util.DbConnection;
import java.util.ArrayList;

/**
 *
 * @author DX
 */
public class ProduitDAOImpl implements ProduitDAO{
         java.sql.Connection con = DbConnection.getConnection();
          
       
    @Override
    public void Save(Produit p) {

        String sql = "insert into produit(Nom,Prix_vente,Seuil_alerte,Photo,id_categori,description) values(?,?,?,?,?,?)";
        
        try{
            
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, p.getNom());
            ps.setDouble(2, p.getPrixVente());
            ps.setInt(3, p.getSeuilAlerte());
            ps.setString(4, p.getPhoto());
            ps.setInt(5, p.getIdCategori());
            ps.setString(6, p.getDescription());
            
            ps.executeUpdate();

        }
        catch(SQLException e){
            e.printStackTrace();
        }
    }

    @Override
    public void Update(Produit p) {

         String sql = "update produit set Nom=?,Prix_vente=?,Seuil_alerte=?,Photo=?,id_categori=?,description=? where "
                 + "Id_produit=?" ;
        
        try{
            
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, p.getNom());
            ps.setDouble(2, p.getPrixVente());
            ps.setInt(3, p.getSeuilAlerte());
            ps.setString(4, p.getPhoto());
            ps.setInt(5, p.getIdCategori());
            ps.setString(6, p.getDescription());
            ps.setInt(7, p.getIpProduit());

            
            ps.executeUpdate();

        }
        catch(SQLException e){
          //  e.printStackTrace();
            System.out.println("okkkkkkkkkkkkkkkkkkkkkk");
        }


    }

    @Override
    public void delete(int id) {

       //  String sql = "delete from produit where Id_produit=?";
         String sql = "update produit set Statut=? where Id_produit=?";
         
         
        try{
            
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, "Inactif");
            ps.setInt(2, id);
            
            ps.executeUpdate();

        }
        catch(SQLException e){
            e.printStackTrace();
        }

    }

    @Override
    public Produit findbyId(int id) {

        String sql = "select * from produit where Id_produit=? And Statut=?";
        Produit p = new Produit();

        try {
            
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, id);
            pst.setString(2, "Actif");
            
            ResultSet rs = pst.executeQuery();
            
            while(rs.next()){
              
                p.setIpProduit(rs.getInt("Id_produit"));
                p.setNom(rs.getString("Nom"));
                p.setPrixVente(rs.getDouble("Prix_vente"));
                p.setSeuilAlerte(rs.getInt("Seuil_alerte"));
                p.setPhoto(rs.getString("Photo"));
                p.setIdCategori(rs.getInt("id_categori"));
                p.setDescription(rs.getString("description"));
                    System.out.println("produit  trouvé "+ rs.getString("Nom"));
            }
            System.err.println("methode getAll called " + con.getCatalog());
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
            return p;
    }

    @Override
    public ArrayList<Produit> findAll() {

        ArrayList<Produit> produits = new ArrayList<>();
    String sql = "select * from produit where Statut=?";
       

        try {
            
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, "Actif");
            
            ResultSet rs = pst.executeQuery();
            
            while(rs.next()){
               Produit poProduit = new Produit( rs.getInt("Id_produit"), rs.getString("Nom")
                       ,rs.getString("description"),rs.getDouble("Prix_vente"),rs.getInt("Seuil_alerte"),
                       rs.getString("Photo"),rs.getInt("id_categori"));

                produits.add(poProduit);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    
     return produits;
    }

    @Override
    public ArrayList<Produit> searchName(String keyword) {

        String sql = "select * from produit where Nom like? and Statut=?";
        
         ArrayList<Produit> produits = new ArrayList<>();

        try {
            
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, "%"+keyword+"%");
            pst.setString(2, "Actif");
            
            ResultSet rs = pst.executeQuery();
            
            while(rs.next()){
               Produit p = new Produit();
                
               
                Produit poProduit = new Produit( rs.getInt("Id_produit"), rs.getString("Nom")
                       ,rs.getString("description"),rs.getDouble("Prix_vente"),rs.getInt("Seuil_alerte"),
                       rs.getString("Photo"),rs.getInt("id_categori"));
               

                
                produits.add(poProduit);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
            return produits;



    }
    
}
