/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;

import DAO.implement.CategorieDAO;
import Model.Categorie;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author DX
 */
public class CategorieService {
     private CategorieDAO categorieDAO = new CategorieDAO();

    public void ajouterCategorie(String nom) {

        if (nom == null || nom.trim().isEmpty()) {
            throw new IllegalArgumentException("Nom catégorie obligatoire");
        }

        Categorie c = new Categorie();
        c.setNomCaString(nom);

        categorieDAO.ajouter(c);
       
    }

    public void modifierCategorie(int id, String nom) {

        Categorie c = new Categorie(id, nom);
        categorieDAO.modifier(c);
    }

    public void supprimerCategorie(int id) {
        categorieDAO.supprimer(id);
    }

    public ArrayList<Categorie> getAllCategories() {
        return categorieDAO.getAll();
    }

    public Categorie getCategorieById(int id) {
        return categorieDAO.getById(id);
    }
}
