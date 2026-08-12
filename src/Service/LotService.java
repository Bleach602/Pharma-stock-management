/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;

import DAO.implement.LotDAO;
import Model.Categorie;
import Model.Lot;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author DX
 */
public class LotService {
      private LotDAO lotDAO = new LotDAO();

    public void ajouterLot(Lot lot) {

        if (lot.getQuantite() <= 0)
            throw new IllegalArgumentException("Quantité invalide");

        lotDAO.ajouter(lot);
        JOptionPane.showMessageDialog(null, "Ajout ok!");
    }

    public int getStockTotal(int idProduit) {
        return lotDAO.getStockTotalByProduit(idProduit);
    }
    
    public void modifierLot(Lot lot) {
    lotDAO.update(lot);
}

public void supprimerLot(int idLot) {
    lotDAO.delete(idLot);
}

public ArrayList<Lot> getLotsByProduit(int idproduit){
    return lotDAO.getByProduit(idproduit);
}

public ArrayList<Lot> rechercherLotParNomProduit(String nom){
    return lotDAO.rechercherParNomProduit(nom);
}

 public ArrayList<Lot> getAllLot() {
        return lotDAO.getAllLot();
    }

}
