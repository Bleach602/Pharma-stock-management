/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO.implement;

import Model.Client;
import Util.DbConnection;
import com.sun.jdi.connect.spi.Connection;
import java.awt.List;
import java.util.ArrayList;
import java.sql.*;

/**
 *
 * @author DX
 */
public class ClientDAO {
      java.sql.Connection con = DbConnection.getConnection();
      
       public void ajouter(Client c) throws SQLException {
        String sql = "INSERT INTO client(nom, telephone, adresse, email) VALUES(?,?,?,?)";
        
      
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, c.getNom());
        ps.setString(2, c.getTelephone());
        ps.setString(3, c.getAdresse());
        ps.setString(4, c.getEmail());
        ps.executeUpdate();
        
    }

    public void modifier(Client c) throws SQLException {
        String sql = "UPDATE client SET nom=?, telephone=?, adresse=?, email=? WHERE id_client=?";
       
        
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, c.getNom());
        ps.setString(2, c.getTelephone());
        ps.setString(3, c.getAdresse());
        ps.setString(4, c.getEmail());
        ps.setInt(5, c.getIdClient());
        ps.executeUpdate();
    }

    public void supprimer(int id) throws SQLException {
        String sql = "DELETE FROM client WHERE id_client=?";
      
        
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
    }

    public ArrayList<Client> getAll() throws SQLException {
        
        ArrayList<Client> liste = new ArrayList<>();
        String sql = "SELECT * FROM client";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Client c = new Client(
                rs.getInt("id_client"),
                rs.getString("nom"),
                rs.getString("telephone"),
                rs.getString("adresse"),
                rs.getString("email")
            );
            liste.add(c);
        }
        return liste;
    }

    public ArrayList<Client> rechercher(String nom) throws SQLException {
        
        ArrayList<Client> liste = new ArrayList<>();
        String sql = "SELECT * FROM client WHERE nom LIKE? OR telephone LIKE ?";
      
        PreparedStatement ps = con.prepareStatement(sql);
          ps.setString(1, "%"+nom +"%");
          ps.setString(2, "%"+nom +"%");
//        ps.setString(1, nom + "%");
//        ps.setString(2, nom + "%");

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Client c = new Client(
                rs.getInt("id_client"),
                rs.getString("nom"),
                rs.getString("telephone"),
                rs.getString("adresse"),
                rs.getString("email")
            );
            liste.add(c);
        }
        return liste;
    }
}
