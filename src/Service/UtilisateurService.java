/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;

import DAO.implement.UtilisateurDAO;
import Model.Produit;
import Model.Utilisateur;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author DX
 */
public class UtilisateurService {
      private UtilisateurDAO dao = new UtilisateurDAO();

    public void ajouter(Utilisateur u) {
        dao.ajouter(u);
    }

    public void modifier(Utilisateur u) {
        dao.modifier(u);
    }

    public void supprimer(int id) {
        dao.supprimer(id);
    }

        public List<Utilisateur> getAll() {
        return dao.getAll();
    }

    public Utilisateur login(String username, String password) {
        return dao.login(username, password);
    }
    
       public ArrayList<Utilisateur>SeracBYName(String name){
        return dao.searchName(name);
    }
    
}
