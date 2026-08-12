/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

/**
 *
 * @author DX
 */
import Model.Categorie;
import Model.Lot;
import Model.Produit;
import Model.Utilisateur;
import Service.LotService;
import Service.ProduitServvice;
import Util.DbConnection;
import View.Lot_view;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
public class LotController {
    
    
    private Lot_view view;
    private LotService lotService;
    private ProduitServvice produitService;
    DefaultTableModel tableModel = new DefaultTableModel(); 
            java.sql.Connection con = DbConnection.getConnection();


    public LotController(Lot_view view) {

        this.view = view;
        this.lotService = new LotService();
        this.produitService = new ProduitServvice();
        chargerProduits();
        nettoyer();
        initController();
    
                   
       
         tableModel.addColumn("ID");
         tableModel.addColumn("Id_produit");
         tableModel.addColumn("Quantité");
         tableModel.addColumn("Prix d'achat");
         tableModel.addColumn("Date d'expiration");
        view.getjTable1().setModel(tableModel);
        
       
    }

     
   public static String convertirDateMySQL(String dateUser) {

        // remplacer tous les séparateurs par /
        dateUser = dateUser.replace("-", "/")
                           .replace(" ", "/");

        DateTimeFormatter inputFormat =
                DateTimeFormatter.ofPattern("dd/MM/yyyy");

        LocalDate date =
                LocalDate.parse(dateUser, inputFormat);

        DateTimeFormatter mysqlFormat =
                DateTimeFormatter.ofPattern("yyyy-MM-dd");

        return date.format(mysqlFormat);
    }
    // ================= INIT =================

    private void initController() {

        view.getjButton12().addActionListener(e -> ajouterLot());
        view.getjButton8().addActionListener(e -> update());
        view.getjButton9().addActionListener(e -> supprimerLot());
        view.getjButton10().addActionListener(e -> {
            
           chargerLots();
        });
        
        
           view.getjComboBox1().addActionListener((e) -> {
        
            int index = view.getjComboBox1().getSelectedIndex();
            
            if(index != -1){
                int idCat = view.getjComboBox2().getItemAt(index);
                view.getjComboBox2().setSelectedIndex(index);
                System.out.println("id sélectionner " + idCat);
            }
            
        });
           
            view.getjComboBox2().addActionListener((e) -> {
        
            int index = view.getjComboBox2().getSelectedIndex();
            
            if(index != -1){
                Integer idCat = view.getjComboBox2().getItemAt(index);
                view.getjComboBox1().setSelectedIndex(index);
                                view.getjComboBox1().setSelectedItem(index);

                System.out.println("id sélectionner " + idCat);
            }
            
        });


//        view.getjComboBox1().addActionListener(e -> {
//            Produit p = (Produit) view.getjComboBox1().getSelectedItem();
//            if (p != null) {
//                chargerLots(p.getIpProduit());
//            }
//        });



   view.getjTextField4().getDocument().addDocumentListener(new DocumentListener(){
           @Override
           public void insertUpdate(DocumentEvent e) {
               SerachByname();
           }

           @Override
           public void removeUpdate(DocumentEvent e) {
             SerachByname();         }

           @Override
           public void changedUpdate(DocumentEvent e) {
               SerachByname();
           }
           
       });


        view.getjTable1().getSelectionModel()
                .addListSelectionListener(e -> remplirFormulaire());
    }
    
  
   
   
   void update(){
       int idLot = Integer.parseInt(view.getjLabel5().getText());
          if (idLot== -1) {
            JOptionPane.showMessageDialog(view, "Sélectionnez un produit");
            
        }
     
       else{
        int confirm = JOptionPane.showConfirmDialog(
                view,
                "Confirmer la Modification ?",
                "Confirmation",
                JOptionPane.YES_NO_OPTION
        );
           try {
           
                 if (confirm == JOptionPane.YES_OPTION) {
           
            String sql = "UPDATE `lot` SET `id_produit`=?,`quantite_disponible`=?,"
                    + "`prix_achat`=?,`date_expiration`=? WHERE `Id_lot`=?";
           
               PreparedStatement ps = con.prepareStatement(sql);
               
            ps.setInt(1, (int) view.getjComboBox2().getSelectedItem());
            ps.setInt(2,Integer.parseInt(view.getjTextField1().getText()));
            ps.setDouble(3,Double.parseDouble(view.getjTextField2().getText()));
            ps.setDate(4, java.sql.Date.valueOf(view.getjTextField3().getText()));
            ps.setInt(5, idLot);
            
            ps.executeUpdate();
            nettoyer();
           
          } 
           }
           catch (Exception e) {
               e.printStackTrace();
          }
    }}

    // ================= CHARGER PRODUITS =================

    private void chargerProduits(){

        view.getjComboBox1().removeAllItems();
        view.getjComboBox2().removeAllItems();

        
        ArrayList<Produit> produits = produitService.getAllProduits();

        for (Produit p : produits) {
            view.getjComboBox1().addItem(p.getNom());
            view.getjComboBox2().addItem(p.getIpProduit());
        }
    }

    // ================= AJOUTER =================

    private void ajouterLot() {

        if( Integer.parseInt(view.getjTextField1().getText())<1 && Double.parseDouble(view.getjTextField2().getText())<1){
            JOptionPane.showMessageDialog(view, "Insertion impossible");
        }
        
        
    String date =  convertirDateMySQL(view.getjTextField3().getText());
        try {

            Lot lot = new Lot(
            
            (int) view.getjComboBox2().getSelectedItem(),
            Integer.parseInt(view.getjTextField1().getText()),
            Double.parseDouble(view.getjTextField2().getText()),
            LocalDate.parse(date)
            );
            lotService.ajouterLot(lot);
            chargerLots();
            nettoyer();
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view,
                    "Erreur : " + ex.getMessage());
        }
    }

    // ================= MODIFIER =================

    private void modifierLot() {

        try {

            int idLot = Integer.parseInt(view.getjLabel5().getText());

            Lot lot = new Lot(
                     idLot,
                    (int) view.getjComboBox2().getSelectedItem(),
                    Integer.parseInt(view.getjTextField1().getText()),
                    Double.parseDouble(view.getjTextField2().getText()),
                    LocalDate.parse(view.getjTextField3().getText())
             );

            lotService.modifierLot(lot);
            nettoyer();
            chargerLots();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view,
                    "Erreur : " + ex.getMessage());
        }
    }

    // ================= SUPPRIMER =================

    private void supprimerLot() {

        try 
        {
            
             int id = view.getjTable1().getSelectedRow() ;
        if (id== -1) {
            JOptionPane.showMessageDialog(view, "Sélectionnez un produit");
            
        }
        else{
        int confirm = JOptionPane.showConfirmDialog(
                view,
                "Confirmer la suppression ?",
                "Confirmation",
                JOptionPane.YES_NO_OPTION
        );

            int idLot = Integer.parseInt(view.getjLabel5().getText());

            lotService.supprimerLot(idLot);
            chargerLots();
            nettoyer();

        }
        }
        catch (Exception ex) {
            JOptionPane.showMessageDialog(view,
                    "Erreur : " + ex.getMessage());
        }
    }

    // ================= CHARGER LOTS =================

    private void chargerLots() {
         tableModel.setRowCount(0);
           ArrayList<Lot> lots = lotService.getAllLot();
        try {
            
        for (Lot lot : lots) {

            tableModel.addRow(new Object[]{
                    lot.getIdLot(),
                    lot.getIdProduit(),
                    lot.getQuantite(),
                    lot.getPrixAchat(),
                    lot.getDateExpiration()
                    
            });
        }
        view.getjTable1().setModel(tableModel);

        } 
        catch (Exception e) {
            System.out.println(e.getMessage());
            

        }

    }
    
    
    void SerachByname(){

         
         tableModel.setRowCount(0);
       String  motCle=  view.getjTextField4().getText();
      
        int row = view.getjTable1().getSelectedRow();
        ArrayList<Lot> lots;
//       
       if(motCle.isEmpty()){
        lots = lotService.getAllLot();
              
          }
       
       else if(motCle.equals("")){
        lots = lotService.getAllLot();
              
          }
        
       
       else{

           lots = lotService.rechercherLotParNomProduit(motCle);

            }
       for (Lot lot : lots) {

            tableModel.addRow(new Object[]{
                    lot.getIdLot(),
                    lot.getIdProduit(),
                    lot.getQuantite(),
                    lot.getPrixAchat(),
                    lot.getDateExpiration()
                    
            });
        }    
               view.getjTable1().setModel(tableModel);
    }


    //================= REMPLIR FORMULAIRE =================

    private void remplirFormulaire() {

        int row = view.getjTable1().getSelectedRow();
        
        try {
           //  if (row == -1) JOptionPane.showMessageDialog(view, "Aucune lignes sélectionnée!!");
        
   
             view.getjLabel5().setText(
                tableModel.getValueAt(row, 0).toString());
        
        view.getjComboBox1().setSelectedItem(
                tableModel.getValueAt(row, 1).toString());

        view.getjTextField1().setText(
                tableModel.getValueAt(row, 2).toString());

        view.getjTextField2().setText(
                tableModel.getValueAt(row, 3).toString());

        view.getjTextField3().setText(
                tableModel.getValueAt(row, 4).toString());
        
                int idProduit = (int) view.getjTable1().getValueAt(row, 1);
                    int index = -1;
       for (int i = 0; i < view.getjComboBox2().getItemCount(); i++) {
                         if(view.getjComboBox2().getItemAt(i) == idProduit){
                             index=i;
                             break;
                         }
                     }
                     
                     if(index !=-1){
                         view.getjComboBox2().setSelectedIndex(index);
                         view.getjComboBox1().setSelectedItem(index);
                     }
        
        
        
        } catch (Exception e) {
          //JOptionPane.showConfirmDialog(view, "the function follow form don't run");
        }

       
    }

    // ================= NETTOYER =================

    private void nettoyer() {

        view.getjLabel5().setText("");
        view.getjTextField1().setText("");
        view.getjTextField2().setText("");
        view.getjTextField3().setText("");
      
    }
    
}
