/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO.implement;

import Model.Produit;
import Model.Utilisateur;
import Util.DbConnection;
import java.util.List;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 *
 * @author DX
 */
public class UtilisateurDAO {
      java.sql.Connection con = DbConnection.getConnection();


    public void ajouter(Utilisateur u) {

    String sql = "INSERT INTO user(Name_user, Password_user,Emial_user ,Role) VALUES(?,?,?,?)";

    try (
         PreparedStatement ps = con.prepareStatement(sql);) {

        ps.setString(1, u.getNom());
        ps.setString(2, u.getPassword());
        ps.setString(3, u.getMail());
        ps.setString(4, u.getRole());

        ps.executeUpdate();

    } catch (Exception e) {
        e.printStackTrace();
    }
}

public void modifier(Utilisateur u) {

    String sql = "UPDATE user SET Name_user=?,Password_user=?, Emial_user=?, Role=? WHERE Id_user=?";

    try (
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, u.getNom());
        ps.setString(2, u.getPassword());
        ps.setString(3, u.getMail());
        ps.setString(4, u.getRole());
        ps.setInt(5, u.getId());

        ps.executeUpdate();

    } catch (Exception e) {
        e.printStackTrace();
    }
}

public void supprimer(int id) {

    String sql = "DELETE FROM user WHERE Id_user=?";

    try (
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, id);
        ps.executeUpdate();

    } catch (Exception e) {
        e.printStackTrace();
    }
}


public List<Utilisateur> getAll() {

    List<Utilisateur> liste = new ArrayList<>();

    String sql = "SELECT * FROM user";

    try (
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {

            Utilisateur u = new Utilisateur();

            u.setId(rs.getInt("Id_user"));
            u.setNom(rs.getString("Name_user"));
            u.setPassword(rs.getString("password_user"));
            u.setMail(rs.getString("Emial_user"));
            u.setRole(rs.getString("Role"));

            liste.add(u);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return liste;
}


public Utilisateur login(String username, String password) {

    String sql = "SELECT * FROM user WHERE Name_user=? AND password_user=?";

    try (
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, username);
        ps.setString(2, password);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            Utilisateur u = new Utilisateur();

            u.setId(rs.getInt("Id_user"));
            u.setNom(rs.getString("Name_user"));
            u.setPassword(rs.getString("Password_user"));
            u.setMail(rs.getString("Emial_user"));
            u.setRole(rs.getString("Role"));

            return u;
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return null;
}



 public ArrayList<Utilisateur> searchName(String keyword) {

        String sql = "select * from  user where Name_user like?";
        
         ArrayList<Utilisateur> utilisateurs = new ArrayList<>();

        try {
            
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, "%"+keyword+"%");
            
            ResultSet rs = pst.executeQuery();
            
            while(rs.next()){
               Utilisateur utilisateur = new Utilisateur();
            
           utilisateur.setNom(rs.getString("Name_user"));
           utilisateur.setPassword(rs.getString("Password_user"));
           utilisateur.setMail(rs.getString("Emial_user"));
           utilisateur.setRole(rs.getString("Role"));
          
                
                utilisateurs.add(utilisateur);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
            return utilisateurs;



    }



}
