/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO.implement;

import Model.StockDTO;
import Util.DbConnection;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;

/**
 *
 * @author DX
 */
public class StockDAO {
    
       java.sql.Connection con = DbConnection.getConnection();

      public ArrayList<StockDTO> getStockGlobal() throws SQLException {

        ArrayList<StockDTO> liste = new ArrayList<>();

        String sql = """
            SELECT p.Id_produit,
                   p.Nom,
                   c.Nom AS categorie,
                   COALESCE(SUM(l.quantite_disponible),0) AS quantite_totale,
                   COUNT(l.Id_lot) AS nombre_lots,
                   MIN(l.date_expiration) AS prochaine_expiration
            FROM produit p
            LEFT JOIN categori c ON p.id_categori = c.Id_categorie
            LEFT JOIN lot l ON p.Id_produit = l.id_produit where p.Statut=?
            GROUP BY p.id_produit, p.nom, c.nom
        """;
      
        PreparedStatement ps = con.prepareStatement(sql);
       ps.setString(1, "Actif");
        ResultSet rs = ps.executeQuery();
          System.out.println("requete exécitéé");

        while (rs.next()) {
            
                      System.out.println("produit trouvé" + rs.getString("Nom"));

            
            StockDTO stock = new StockDTO(
                    rs.getInt("Id_produit"),
                    rs.getString("Nom"),
                    rs.getString("categorie"),
                    rs.getInt("quantite_totale"),
                    rs.getInt("nombre_lots"),
                    rs.getDate("prochaine_expiration") != null
                            ? rs.getDate("prochaine_expiration").toLocalDate()
                            : null
            );

            liste.add(stock);
        }

        return liste;
    }
}
