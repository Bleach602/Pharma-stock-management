/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO.implement;

import Util.DbConnection;
import Model.Lot;
import Model.Produit;
import View.Lot_view;
import static java.lang.String.valueOf;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;

/**
 *
 * @author DX
 */
public class LotDAO {
     java.sql.Connection con = DbConnection.getConnection();
     
     public void ajouter(Lot lot) {

        String sql = "INSERT INTO lot(id_produit,quantite_disponible,prix_achat,date_expiration) VALUES"
                + "(?,?,?,?)";
  
        
        try {
            
           PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, lot.getIdProduit());
            ps.setInt(2, lot.getQuantite());
            ps.setDouble(3, lot.getPrixAchat());
            ps.setDate(4,java.sql.Date.valueOf(lot.getDateExpiration()));

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int getStockTotalByProduit(int idProduit) {

        int total = 0;

        String sql = "SELECT SUM(quantite_disponible) FROM lot WHERE Id_produit=?";

        try 
             {
                     PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idProduit);
           ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                total = rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return total;
    }
    
    
        // ==============================
    // UPDATE
    // ==============================
    public void update(Lot lot) {

        String sql = "UPDATE `lot` SET `id_produit`=?,`quantite_disponible`=?,"
                    + "`prix_achat`=?,`date_expiration`=? WHERE `Id_lot`=?";

        try ( PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, lot.getIdProduit());
            ps.setInt(2, lot.getQuantite());
            ps.setDouble(3, lot.getPrixAchat());
            ps.setDate(4, java.sql.Date.valueOf(lot.getDateExpiration()));
            ps.setInt(5, lot.getIdLot());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

      
    }
    
        // ==============================
    // DELETE
    // ==============================
    public void delete(int idLot) {

        String sql = "DELETE FROM lot WHERE Id_lot=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idLot);
           ps.executeUpdate() ;

        } catch (SQLException e) {
            e.printStackTrace();
        }

  
    }
    
     // ==============================
    // GET LOTS PAR PRODUIT
    // ==============================
    public ArrayList<Lot> getByProduit(int idProduit) {

        ArrayList<Lot> liste = new ArrayList<>();

       String sql = "select l.Id_lot,l.id_produit,l.quantite_disponible,"
               + "l.prix_achat,l.date_expiration from lot l join produit p on "
               + "l.id_produit = p.Id_produit where l.id_produit=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idProduit);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Lot lot = new Lot();
                lot.setIdLot(rs.getInt("Id_lot"));
//                lot.setIdProduit(rs.getInt("idProduit"));
                lot.setQuantite(rs.getInt("quantite_disponible"));
                lot.setPrixAchat(rs.getDouble("prix_achat"));
                lot.setDateExpiration(rs.getDate("date_expiration").toLocalDate());
                
                Produit p = new Produit();
                p.setIpProduit(rs.getInt("Id_produit"));
              //  p.setNom(rs.getString("Nom"));

                lot.setProduit(p);
                liste.add(lot);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return liste;
    }
    
    
    
       // ==============================
    // RECHERCHER LOT PAR NOM PRODUIT
    // ==============================
    public ArrayList<Lot> rechercherParNomProduit(String nom) {

        ArrayList<Lot> liste = new ArrayList<>();

     String sql = "select l.Id_lot,l.id_produit,l.quantite_disponible,"
               + "l.prix_achat,l.date_expiration from lot l join produit p on "
               + "l.id_produit = p.Id_produit where p.Nom like? and  p.Statut=?" ;

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nom + "%");
            ps.setString(2,"Actif");


            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Produit produit = new Produit();
                produit.setIpProduit(rs.getInt("Id_produit"));
                

               
                Lot lot = new Lot();
                lot.setIdLot(rs.getInt("Id_lot"));
                lot.setProduit(produit);
                lot.setQuantite(rs.getInt("quantite_disponible"));
                lot.setPrixAchat(rs.getDouble("prix_achat"));
                lot.setDateExpiration(rs.getDate("date_expiration").toLocalDate());
               
                lot.setProduit(produit);
                liste.add(lot);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return liste;
    }
    
    
      public ArrayList<Lot> getAllLot() {
          ArrayList<Lot>  liste  = new ArrayList<>();
//  String sql = "SELECT * FROM lot,produit where Statut=? ";
      

       String sql = "select l.Id_lot,l.id_produit,l.quantite_disponible,"
               + "l.prix_achat,l.date_expiration from lot l join produit p on "
               + "l.id_produit = p.Id_produit where p.Statut=?" ;
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "Actif");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                       
                Lot lot = new Lot(
                        rs.getInt("Id_lot"),
                        rs.getInt("id_Produit"),
                        rs.getInt("quantite_disponible"),
                        rs.getDouble("prix_achat"),
                        rs.getDate("date_expiration").toLocalDate()
                
                );

                liste.add(lot);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println(e.getMessage());
        }

        return liste;
    }
}

