/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;

import DAO.implement.VenteDAO;
import Model.LignePanier;
import Model.StatProduit;
import Model.StockDTO;
import Model.Vente;
import Model.VenteDetailHistorique;
import Model.VenteHistorique;
import Util.DbConnection;
import com.sun.jdi.connect.spi.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author DX
 */
public class VenteService {
   
    private VenteDAO venteDAO = new VenteDAO();
    java.sql.Connection con = DbConnection.getConnection();



    public void effectuerVente(int idClient, List<LignePanier> panier) throws Exception {

        con.setAutoCommit(false);

        try {

            double totalGeneral = 0;
            for (LignePanier l : panier) {
                totalGeneral += l.getTotal();
            }

            int idVente = venteDAO.insertVente(idClient, totalGeneral);

            for (LignePanier ligne : panier) {

                // FIFO
                String sqlLot = "SELECT * FROM lot WHERE id_produit = ? AND quantite_disponible > 0 ORDER BY date_entre ASC";
              PreparedStatement ps = con.prepareStatement(sqlLot);
                ps.setInt(1, ligne.getIdProduit());
                ResultSet rsLot = ps.executeQuery();

                int qteRestante = ligne.getQuantite();

                while (rsLot.next() && qteRestante > 0) {

                    int idLot = rsLot.getInt("Id_lot");
                    int qteLot = rsLot.getInt("quantite_disponible");

                    int deduction = Math.min(qteLot, qteRestante);

                    String update = "UPDATE lot SET quantite_disponible = quantite_disponible - ? WHERE Id_lot = ?";
                    PreparedStatement psUpdate = con.prepareStatement(update);
                    psUpdate.setInt(1, deduction);
                    psUpdate.setInt(2, idLot);
                    psUpdate.executeUpdate();

                    qteRestante -= deduction;
                }

                venteDAO.insertDetail(idVente, ligne);
            }

            con.commit();

        } catch (Exception e) {
            con.rollback();
            throw e;
        }
    }
    
    public List<VenteHistorique> getHistorique() {
    return venteDAO.getHistoriqueVentes();
}
    
    public List<VenteDetailHistorique> getDetails(int idVente) {
    return venteDAO.getDetailsVente(idVente);
}
    
    public List<StatProduit> getStatGlobal() {
    return venteDAO.getStatProduitGlobal();
}

public List<StatProduit> getStatParMois(int mois, int annee) {
    return venteDAO.getStatProduitParMois(mois, annee);
}

 public ArrayList<Vente> getAllvente() throws SQLException {
        return venteDAO.findAll();
    }
}
