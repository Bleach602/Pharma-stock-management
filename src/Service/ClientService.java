/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;

import DAO.implement.ClientDAO;
import Model.Client;
import java.awt.List;
import java.sql.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author DX
 */
public class ClientService {
       private ClientDAO dao = new ClientDAO();

    public void ajouter(Client c) throws SQLException {
        dao.ajouter(c);
        
    }

    public void modifier(Client c) throws SQLException {
        dao.modifier(c);
                

    }

    public void supprimer(int id) throws SQLException {
        dao.supprimer(id);
               

    }

    public ArrayList<Client> getAll() throws SQLException {
        return dao.getAll();
    }

    public ArrayList<Client> rechercher(String nom) throws SQLException {
        return dao.rechercher(nom);
    }
}
