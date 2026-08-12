/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO.implement;

import Util.DbConnection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.sql.SQLException;

/**
 *
 * @author DX
 */
public class HistoriqueApprovisionnementDAO {
     java.sql.Connection con = DbConnection.getConnection();


    public ArrayList<Object[]> getAllHistorique() {
        ArrayList<Object[]> liste = new ArrayList<>();
        String sql = "SELECT l.Id_lot, p.Nom AS produit, l.quantite_disponible as quantite, l.date_entre, l.date_expiration " +
                     "FROM lot l JOIN produit p ON l.Id_produit = p.Id_produit " +
                     "ORDER BY l.date_entre DESC";

        try (  PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();) {

            while (rs.next()) {
                Object[] row = new Object[]{
                        rs.getInt("Id_lot"),
                        rs.getString("produit"),
                        rs.getInt("quantite"),
                        rs.getDate("date_entre"),
                        rs.getDate("date_expiration")
                };
                liste.add(row);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return liste;
    }
}
