package Service;

import Controller.ProduitController;
import DAO.ProduitDAO;
import DAO.implement.ProduitDAOImpl;
import Model.Produit;
import View.Produit_view;
import java.util.ArrayList;
import javax.swing.JOptionPane;


public class ProduitServvice {
    
    private  ProduitDAO produitDAO = new ProduitDAOImpl();
    private Produit_view pv = new Produit_view();
    
    public void ajouterProduit(Produit p){
      
        if(p.getNom() == null || p.getNom().isEmpty()){
            throw new RuntimeException("Nom obligatoire");
            
        }
        
         if(p.getPrixVente() <= 0){
             throw new RuntimeException("Prix invalide");
        }
         produitDAO.Save(p);
    }
    
    public void modifierProduit(Produit p){
      
        if(p.getIpProduit() ==0 ){
              throw new RuntimeException("produit invalide");
        }
        
        produitDAO.Update(p);
    }
    
    public void supprimerProduit(int id){
        produitDAO.delete(id);
    }
    
    public ArrayList<Produit> getAllProduits(){
        return produitDAO.findAll();
    }
    
     public Produit getProduitById(int id){
       
         return produitDAO.findbyId(id);
    }
     
        public ArrayList<Produit>SeracBYName(String name){
        return produitDAO.searchName(name);
    }
    
    
    
}
