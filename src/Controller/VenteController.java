/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.Client;
import Model.LignePanier;
import Model.Produit;
import Model.Vente;
import Service.ClientService;
import Service.ProduitServvice;
import Service.VenteService;
import Util.DbConnection;
import View.VenteView;
import static com.sun.java.accessibility.util.AWTEventMonitor.addActionListener;
import java.awt.Color;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author DX
 */
public class VenteController {
    java.sql.Connection con = DbConnection.getConnection();
    private VenteView view;
    private ProduitServvice produitServvice= new ProduitServvice();
    private VenteService service = new VenteService();
    private ClientService clientService = new ClientService();
    private List<LignePanier> panier = new ArrayList<>();
         DefaultTableModel tableModel = new DefaultTableModel(); 
         DefaultTableModel tableModel2 = new DefaultTableModel(); 



    public VenteController(VenteView view, VenteService service) {
        this.view = view;
        this.service = service;
        chargerClients();
        chargerProduits();
        initActions();
        
        tableModel.addColumn("id");
        tableModel.addColumn("Nom");
        tableModel.addColumn("Quantité");
        tableModel.addColumn("Prix");
        tableModel.addColumn("Total");
        
        tableModel2.addColumn("Idvente");
        tableModel2.addColumn("Nom du client");
        tableModel2.addColumn("Nom du produit");
        tableModel2.addColumn("Quantite");
        tableModel2.addColumn("Prix");
        tableModel2.addColumn("Total");

    }

    private void initActions() {

        view.getBtnAjouter().addActionListener(e -> ajouterPanier());
        view.getBtnValider().addActionListener(e -> validerVente());
        view.getjButton10().addActionListener(e -> Actualiser());
        
        view.getComboProduit().addActionListener((e) -> {
            
              try {
            String nom = ((Produit) view.getComboProduit().getSelectedItem()).getNom();
            PreparedStatement ps = con.prepareStatement("select quantite_disponible,seuil_alerte from lot,produit where lot.id_produit = produit.Id_produit and produit.Nom=? and produit.Statut=?");
            ps.setString(1,nom);
            ps.setString(2, "Actif");
            ResultSet rs = ps.executeQuery(); 
            
              while(rs.next()){
                int qte_disp = rs.getInt("quantite_disponible");
                int seuil= rs.getInt("seuil_alerte");
                view.jLabel7.setText(Integer.toString(qte_disp));
                
                if (qte_disp <seuil){
                    
                  view.jLabel8.setText("stock bas !!!!");
                  view.jLabel8.setForeground(Color.red);

                }
                
                else{
                   view.jLabel8.setText("stock Moyen !!!!");
                   view.jLabel8.setForeground(Color.blue);

                 
                }
              }
              
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
            
        });
        
        
        
        
        view.getjTable1().getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                remplirFormulaire();
            }
        });
               
         view.jTextField1.getDocument().addDocumentListener(new DocumentListener(){
   
             
           @Override
           public void insertUpdate(DocumentEvent e) {
              rechercher();
           }

           @Override
           public void removeUpdate(DocumentEvent e) {
            rechercher();           }

           @Override
           public void changedUpdate(DocumentEvent e) {
               rechercher();
           }
           
       });
        
    }
    
    private void Actualiser() {
       
         try {
             tableModel2.setRowCount(0);
             
             ArrayList<Vente> ventes = service.getAllvente();
             
             for (Vente v : ventes) {
                 tableModel2.addRow(new Object[]{
                     v.getIdVente(),
                     v.getClient(),
                     v.getNom(),
                     v.getQuantite(),
                     v.getPrix(),
                     v.getMontant()
                         
                 });
             }
             
             view.jTable2.setModel(tableModel2);
             
             System.out.println("NBRE DE vente" + ventes.size());
         } catch (SQLException ex) {
             ex.printStackTrace();
         }

    }

    private void ajouterPanier() {

        int idProduit = ((Produit) view.getComboProduit().getSelectedItem()).getIpProduit();
        String nom = ((Produit) view.getComboProduit().getSelectedItem()).getNom();
        double prix = ((Produit) view.getComboProduit().getSelectedItem()).getPrixVente();
        int qte = Integer.parseInt(view.getTxtQuantite().getText());

           
            int dispo =  Integer.parseInt(view.jLabel7.getText());
            
              if(qte > dispo){
                    JOptionPane.showMessageDialog(view, "Impossible d'éffectuer la vente car"
                            + " le stock actuel de ce produit est "+dispo+"","Alerte",JOptionPane.WARNING_MESSAGE);
                }
                
                else{
                      LignePanier ligne = new LignePanier(idProduit, nom, qte, prix);
        panier.add(ligne);

        
        tableModel.addRow(new Object[]{
                idProduit,
                nom,
                qte,
                prix,
                ligne.getTotal()
        });
        
       
         recalculerTotal();
         JOptionPane.showMessageDialog(view, "Vente enregistrée", "Success", JOptionPane.INFORMATION_MESSAGE);
          view.getjTable1().setModel(tableModel);
        
                }
           
         }
       
        
         //view.getjTable1().setModel(tableModel);
    

    
    private void chargerClients() {

    try {
        List<Client> clients = clientService.getAll();

        view.getComboClient().removeAllItems();

        for (Client c : clients) {
            view.getComboClient().addItem(c);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}

private void chargerProduits() {

    try {
      
        ArrayList<Produit> produits = produitServvice.getAllProduits();

        view.getComboProduit().removeAllItems();

        for (Produit p : produits) {
            view.getComboProduit().addItem(p);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}


void rechercher(){
   
   String keyword  = view.jTextField1.getText();
      String sql = """
               select v.id_vente,c.nom as Client,p.Nom as Produits,vd.quantite,vd.prix_unitaire,(vd.prix_unitaire * vd.quantite)
               as Montant from vente v join client c on v.id_client=c.id_client 
               join vente_detail vd on v.id_vente = vd.id_vente
               join produit p on vd.id_produit= p.`Id_produit` where c.nom  like? or p.Nom like ?  
                 """;
        try {
              tableModel2.setRowCount(0);
            PreparedStatement pst = con.prepareStatement(sql);
            
            pst.setString(1, "%"+keyword+"%");
            pst.setString(2, "%"+keyword+"%");
            ResultSet rs = pst.executeQuery();
            
            while(rs.next()){
                
                 tableModel2.addRow(new Object[]{
                    rs.getInt("Id_vente"),
                    rs.getString("Client"),
                    rs.getString("Produits"),
                    rs.getInt("quantite"),
                    rs.getDouble("Prix_unitaire"),
                    rs.getDouble("Montant")
                 
                 });
   
             
            }
            view.jTable2.setModel(tableModel2);
            
               System.err.println("methode getAll called " + con.getCatalog());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    
    
}





 

    private void recalculerTotal() {

        double total = 0;
        for (LignePanier l : panier) {
            total += l.getTotal();
        }
        view.getLblTotal().setText("Total: " + total);
    }

    private void validerVente() {
                   tableModel.setRowCount(0);

        try {
            int idClient = ((Client) view.getComboClient().getSelectedItem()).getIdClient();
            service.effectuerVente(idClient, panier);

            JOptionPane.showMessageDialog(view, "Vente effectuée", "Success", JOptionPane.INFORMATION_MESSAGE);
           // panier.clear();
            recalculerTotal();
            Actualiser();
           view.jTable2.setModel(tableModel2);


        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur : " + e.getMessage());
        }
    }
    
    
    
    
    
    private void remplirFormulaire() {
        int row = view.getjTable1().getSelectedRow();
        if (row < 0) return;

        view.jLabel4.setText(view.getjTable1().getValueAt(row, 0).toString());
        view.getComboProduit().setSelectedItem(view.getjTable1().getValueAt(row, 1).toString());
        view.getTxtQuantite().setText(view.getjTable1().getValueAt(row, 2).toString());
        view.lblTotal.setText((view.getjTable1().getValueAt(row, 4).toString()));
        
      
    }

  
}
