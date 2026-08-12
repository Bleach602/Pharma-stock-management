/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO.implement;

import Model.Categorie;
import Util.DbConnection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;



public class CategorieDAO {
   java.sql.Connection con = DbConnection.getConnection();
    
      public void ajouter(Categorie c) {

        String sql = "INSERT INTO categori(Nom) VALUES (?)";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, c.getNomCaString());
            ps.executeUpdate();
        }
             catch (Exception e) {
            e.printStackTrace();
        }
       
    }
             
//
    public void modifier(Categorie c) {

        String sql = "UPDATE categori SET Nom=? WHERE Id_categorie=?";

        try {
             PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, c.getNomCaString());
            ps.setInt(2, c.getIdCategorie());
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
//
    public void supprimer(int id) {

        String sql = "DELETE FROM categori WHERE Id_categorie=?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
//
    public ArrayList<Categorie> getAll() {

        ArrayList<Categorie> liste = new ArrayList<>();

        String sql = "SELECT * FROM categori order by Id_categorie asc";

        try {
                  PreparedStatement ps = con.prepareStatement(sql);
                  ResultSet rs = ps.executeQuery();
                
            while (rs.next()) {

                Categorie c = new Categorie();
                c.setIdCategorie(rs.getInt("Id_categorie"));
                c.setNomCaString(rs.getString("Nom"));

                liste.add(c);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return liste;
    }
//
    public Categorie getById(int id) {

        Categorie c = null;

        String sql = "SELECT * FROM categorie WHERE Id_categorie=?";

        try (
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                c = new Categorie(
                        rs.getInt("Id_categorie"),
                        rs.getString("Nom")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return c;
    }
}
