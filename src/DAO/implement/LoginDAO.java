/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO.implement;

import Model.Utilisateur;
import Util.DbConnection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author DX
 */
public class LoginDAO {
java.sql.Connection con = DbConnection.getConnection();


    public Utilisateur login(String username, String password) {

    Utilisateur user = null;

    String sql = "SELECT * FROM user WHERE Name_user=? AND Password_user=?";

    try (
      PreparedStatement ps = con.prepareStatement(sql);) {

        ps.setString(1, username);
        ps.setString(2, password);

       ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            user = new Utilisateur();
            user.setId(rs.getInt("Id_user"));
            user.setNom(rs.getString("Name_user"));
            user.setRole(rs.getString("Role"));
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return user;
}
}
