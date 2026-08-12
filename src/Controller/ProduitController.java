/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.Categorie;
import Model.Client;
import Model.Produit;
import Service.CategorieService;
import Service.ProduitServvice;
import Util.DbConnection;
import View.Produit_view;
import java.sql.PreparedStatement;
import java.awt.Image;
import java.sql.ResultSet;
import java.util.ArrayList;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.event.ListSelectionEvent;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author DX
 */
public final class ProduitController {
    
    
     Produit_view view;
     CategorieService categorieService; 
     ProduitServvice service;
     DefaultTableModel model = new DefaultTableModel(); 

    public ProduitController(Produit_view view) {
       
        this.categorieService = new CategorieService();
        this.view = view;
        this.service = new ProduitServvice();
        chargerCategori();
        initController();
        
        
         model.addColumn("ID");
         model.addColumn("Nom");
         model.addColumn("Description");
         model.addColumn("Prix");
         model.addColumn("Seuil");
         model.addColumn("Photo");
         model.addColumn("Categorie");
        
    }

    private void initController() {
        
       view.getjButton12().addActionListener(e ->ajouterProduit());
       view.getjButton10().addActionListener(e ->chargerListe());
       view.getjButton8().addActionListener(e -> modifierProduit());
       view.getjButton9().addActionListener(e ->supprimerProduit());
       view.getjTextField4().getDocument().addDocumentListener(new DocumentListener(){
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

        view.getjTable1()
                .getSelectionModel()
                .addListSelectionListener(this::selectionnerProduit);
        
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
        
    }

    private void chargerListe() {
     
       model.setRowCount(0);
        ArrayList<Produit> produits = service.getAllProduits();
 
        for (Produit p : produits) {
            
            model.addRow(new Object[]{
                    p.getIpProduit(),
                    p.getNom(),
                    p.getDescription(),
                    p.getPrixVente(),
                    p.getSeuilAlerte(),
                    p.getPhoto(),
                    p.getIdCategori()
                    
            });
        }
        view.getjTable1().setModel(model);
//         
System.out.println("NBRE DE PRODUITS" + produits.size());
        

        
    }

    private void ajouterProduit() {
       
     try {
           Produit produit = new Produit(
                  
                 
                    view.getjTextField1().getText(),
                     view.getjTextArea1().getText(),
                     Double.parseDouble(view.jTextField2.getText()),
                    Integer.parseInt(view.jTextField3.getText()),
                    view.jLabel7.getText(), 
                    (int) view.getjComboBox2().getSelectedItem());

            if( view.getjTextField1().getText().isEmpty()  &&  Double.parseDouble(view.jTextField2.getText())<1 ){
                JOptionPane.showMessageDialog(view, "Veuillez remplir tout les champs !!");
            
            }
           
            service.ajouterProduit(produit);
            JOptionPane.showMessageDialog(view, "Produit ajouté");
            view.nettoyerForm();
            chargerListe();

        } catch (Exception ex) {
           System.out.println(ex.getMessage());
        }
      
    }

    private void modifierProduit() {

        if (view.getjTable1().getSelectedRow() == -1) {
            JOptionPane.showMessageDialog(view, "Sélectionnez un produit");
            
        }
        else{

        try {


                 Produit produit = new Produit(
                  
                    Integer.parseInt( view.jLabel9.getText()),
                    view.getjTextField1().getText(),
                    view.getjTextArea1().getText(),
                    Double.parseDouble(view.jTextField2.getText()),
                    Integer.parseInt(view.jTextField3.getText()),
                    view.jLabel7.getText(),
                    (int) view.getjComboBox2().getSelectedItem()
                 
                 );
                 
                service.modifierProduit(produit);

                 JOptionPane.showMessageDialog(view, "Produit modifié");
                  chargerListe();

           
            view.nettoyerForm();
         

        } catch (Exception ex) {
//        JOptionPane.showMessageDialog(view, ex.getMessage());
////                     System.out.println(ex.getStackTrace());
                    

        }
        }
    }

    private void supprimerProduit() {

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

        if (confirm == JOptionPane.YES_OPTION) {

            service.supprimerProduit((int) view.getjTable1().getValueAt(id, 0));

            JOptionPane.showMessageDialog(view, "Produit supprimé");
            chargerListe();

           
            view.nettoyerForm();
          
        }
    }
    
    }


   public void rechercher(){
         model.setRowCount(0);
       String motCle = view.getjTextField4().getText();
       ArrayList<Produit> produits;
       
       if(motCle.isEmpty()){
           produits = service.getAllProduits();
          
       }
       
       else{
           produits = service.SeracBYName(motCle);
          
       }
         for (Produit p : produits) {


           model.addRow(new Object[]{
                
                    p.getIpProduit(),
                    p.getNom(),
                    p.getDescription(),
                    p.getPrixVente(),
                    p.getSeuilAlerte(),
                    p.getPhoto(),
                    p.getIdCategori()
         });
                   }
          view.getjTable1().setModel(model);
        
       }
       
   
    public void chargerCategori(){
           view.getjComboBox1().removeAllItems();
           view.getjComboBox2().removeAllItems();
        ArrayList<Categorie> categories = categorieService.getAllCategories();
        
        for (Categorie c : categories) {
            view.getjComboBox1().addItem(c.getNomCaString());
            view.getjComboBox2().addItem(c.getIdCategorie());
        }
    }
    
    
    private void selectionnerProduit(ListSelectionEvent elEvent) {

            int row = view.getjTable1().getSelectedRow();
            
            
            try {
            
                
                 if (row != -1) {
                
           
              int  selectedId = (int) view.getjTable1().getValueAt(row, 0);

                Produit p = service.getProduitById(selectedId);
                view.jLabel9.setText(String.valueOf(p.getIpProduit()));
                view.jTextField1.setText(p.getNom());
                view.jTextArea1.setText(p.getDescription());
                view.jTextField2.setText(String.valueOf(p.getPrixVente()));
                view.jTextField3.setText(String.valueOf(p.getSeuilAlerte()));
                view.jLabel7.setText(p.getPhoto());

                if (p.getPhoto() != null) {

                    ImageIcon icon = new ImageIcon(
                            new ImageIcon(p.getPhoto())
                                    .getImage()
                                    .getScaledInstance(600,200, Image.SCALE_SMOOTH)
                    );

                    view.getjLabel1().setIcon(icon);
                }
                
                    int idCategor = (int) view.getjTable1().getValueAt(row, 6);
                    int index = -1;
                     for (int i = 0; i < view.getjComboBox2().getItemCount(); i++) {
                         if(view.getjComboBox2().getItemAt(i) == idCategor){
                             index=i;
                             break;
                         }
                     }
                     
                     if(index !=-1){
                       view.getjComboBox2().setSelectedIndex(index);
                       view.getjComboBox1().setSelectedItem(index);

                     }
                }
                
                
        } catch (Exception exception) {
           // exception.printStackTrace();
                System.out.println("nullllllllllllllllllllllllllllllllllllllllllllllll");
        }
              
              
            }
        }
    
    
    
    

