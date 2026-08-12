/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO.implement;

import Model.LignePanier;
import Model.Produit;
import Model.StatProduit;
import Model.Vente;
import Model.VenteDetailHistorique;
import Model.VenteHistorique;
import Util.DbConnection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import  java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author DX
 */
public class VenteDAO {
    
         java.sql.Connection con = DbConnection.getConnection();


    public int insertVente(int idClient, double total) throws SQLException {

        String sql = "INSERT INTO vente(id_client, total) VALUES (?, ?)";
                PreparedStatement ps = con.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS);

        ps.setInt(1, idClient);
        ps.setDouble(2, total);
        ps.executeUpdate();
         
        ResultSet rs = ps.getGeneratedKeys();
        if (rs.next()) {
            return rs.getInt(1);
        }
        return 0;
    }
    
    //id_vente, id_client,p.Nom,vd_quantite,vd_prix_unitaire,v_total
    
    public void insertDetail(int idVente, LignePanier ligne) throws SQLException {

        String sql = "INSERT INTO vente_detail(id_vente, id_produit, quantite, prix_unitaire) VALUES (?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, idVente);
        ps.setInt(2, ligne.getIdProduit());
        ps.setInt(3, ligne.getQuantite());
        ps.setDouble(4, ligne.getPrixUnitaire());
        ps.executeUpdate();
    }
    
    
    
 
    
        public ArrayList<Vente> findAll() {

        ArrayList<Vente> ventes = new ArrayList<>();

    String sql = """
               select v.id_vente,c.nom as Client,p.Nom as Produits,vd.quantite,vd.prix_unitaire,(vd.prix_unitaire * vd.quantite)
               as Montant from vente v join client c on v.id_client=c.id_client 
               join vente_detail vd on v.id_vente = vd.id_vente
               join produit p on vd.id_produit= p.`Id_produit` order by v.id_vente desc
                 """;
        try {
            
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            
            while(rs.next()){
               Vente vente = new Vente(
                    rs.getInt("Id_vente"),
                    rs.getString("Client"),
                    rs.getString("Produits"),
                    rs.getInt("quantite"),
                    rs.getDouble("Prix_unitaire"),
                    rs.getDouble("Montant")
               
               );
                
               ventes.add(vente);
            }
               System.err.println("methode getAll called " + con.getCatalog());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    
     return ventes;
    }
    


    public List<VenteDetailHistorique> getDetailsVente(int idVente) {

    List<VenteDetailHistorique> liste = new ArrayList<>();

    String sql = """
        SELECT p.Nom AS nom_produit,
               vd.quantite,
               vd.prix_unitaire,
               (vd.quantite * vd.prix_unitaire) AS sous_total
        FROM vente_detail vd
        JOIN produit p ON vd.id_produit = p.Id_produit
        WHERE vd.id_vente = ?
    """;

    try (
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, idVente);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            VenteDetailHistorique vdh = new VenteDetailHistorique();
            vdh.setNomProduit(rs.getString("nom_produit"));
            vdh.setQuantite(rs.getInt("quantite"));
            vdh.setPrixUnitaire(rs.getDouble("prix_unitaire"));
            vdh.setSousTotal(rs.getDouble("sous_total"));

            liste.add(vdh);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return liste;
    } 
    

    
    
    
    
    public List<StatProduit> getStatProduitGlobal() {

    List<StatProduit> liste = new ArrayList<>();

    String sql = """
        SELECT p.Nom, SUM(vd.quantite * vd.prix_unitaire) AS total
        FROM vente_detail vd
        JOIN produit p ON vd.id_produit = p.Id_produit
        GROUP BY p.Nom
    """;

    try (
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            liste.add(new StatProduit(
                    rs.getString("Nom"),
                    rs.getDouble("total")
            ));
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return liste;
}

public List<StatProduit> getStatProduitParMois(int mois, int annee) {

    List<StatProduit> liste = new ArrayList<>();

    String sql = """
        SELECT p.Nom, SUM(vd.quantite * vd.prix_unitaire) AS total
        FROM vente_detail vd
        JOIN produit p ON vd.id_produit = p.Id_produit
        JOIN vente v ON vd.id_vente = v.id_vente
        WHERE MONTH(v.date_vente) = ? AND YEAR(v.date_vente) = ?
        GROUP BY p.Nom
    """;

    try (
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, mois);
        ps.setInt(2, annee);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            liste.add(new StatProduit(
                    rs.getString("Nom"),
                    rs.getDouble("total")
            ));
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return liste;
}
    
    
    
    
    


public List<VenteHistorique> getHistoriqueVentes() {

    List<VenteHistorique> liste = new ArrayList<>();

    String sql = """
        SELECT v.id_vente, v.date_vente, c.nom AS nom_client, v.total
        FROM vente v
        JOIN client c ON v.id_client = c.id_client
        ORDER BY v.date_vente DESC
    """;

    try (
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            VenteHistorique vh = new VenteHistorique();
            vh.setIdVente(rs.getInt("id_vente"));
            vh.setDateVente(rs.getTimestamp("date_vente"));
            vh.setNomClient(rs.getString("nom_client"));
            vh.setTotal(rs.getDouble("total"));

            liste.add(vh);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return liste;
}
    
}
