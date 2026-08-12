/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.Client;
import Model.Produit;
import Service.ClientService;
import View.Client_view;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author DX
 */
public class ClientController {
    private Client_view view;
    private ClientService service;
    private int selectedId = -1;
     DefaultTableModel tableModel = new DefaultTableModel(); 

    public ClientController(Client_view view) {
        this.view = view;
        this.service = new ClientService();
        viderFormulaire();
        initController();
       
        
        tableModel.addColumn("Id");
        tableModel.addColumn("Nom du client");
        tableModel.addColumn("Contact");
        tableModel.addColumn("Adresse");
        tableModel.addColumn("Email");    

    }

    private void initController() {

        view.getjButton12().addActionListener(e -> ajouter());
        view.getjButton8().addActionListener(e -> modifier());
        view.getjButton9().addActionListener(e -> supprimer());
        view.getjButton10().addActionListener(e -> chargerClients());

        view.getjTable1().getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                remplirFormulaire();
            }
        });
        
            view.getjTextField4().getDocument().addDocumentListener(new DocumentListener(){
           @Override
           public void insertUpdate(DocumentEvent e) {
               try {
                   serachbyName();
               } catch (SQLException ex) {
                   Logger.getLogger(ClientController.class.getName()).log(Level.SEVERE, null, ex);
               }
           }

           @Override
           public void removeUpdate(DocumentEvent e) {
               try {
                   serachbyName();
               } catch (SQLException ex) {
                   Logger.getLogger(ClientController.class.getName()).log(Level.SEVERE, null, ex);
               }
 }

           @Override
           public void changedUpdate(DocumentEvent e) {
               try {
                   serachbyName();
               } catch (SQLException ex) {
                   Logger.getLogger(ClientController.class.getName()).log(Level.SEVERE, null, ex);
               }
           }
           
       });
    }

    // ================= CHARGER TABLE =================
    private void chargerClients() {
          tableModel.setRowCount(0);
        try {
          
            ArrayList<Client> liste = service.getAll();

            for (Client c : liste) {
                tableModel.addRow(new Object[]{
                        c.getIdClient(),
                        c.getNom(),
                        c.getTelephone(),
                        c.getAdresse(),
                        c.getEmail()
                });
            }
               view.getjTable1().setModel(tableModel);

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(view, "Erreur chargement !");
            ex.printStackTrace();
        }
    }

    // ================= AJOUTER =================
    private void ajouter() {
        
       
        
        try {
            Client c = new Client(
                    view.getjTextField5().getText(),
                    view.getjTextField1().getText(),
                    view.getjTextField2().getText(),
                    view.getjTextField3().getText()
            );
            
            if(view.getjTextField5().getText().isEmpty() &&   view.getjTextField1().getText().isEmpty()){
                 JOptionPane.showMessageDialog(view, "Erreur d'insertion, veuillez verifier si tout les champs sont bien remplis !");
            }

            else{
                service.ajouter(c);
            JOptionPane.showMessageDialog(view, "Client ajouté !");
            viderFormulaire();
            chargerClients();
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(view, "Erreur d'insertion, veuillez verifier si tout les champs sont remplis !");
        }
    }

    // ================= MODIFIER =================
    private void modifier() {
        if (selectedId == -1) return;

        if (selectedId == -1) {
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
            Client c = new Client(
                    selectedId,
                    view.getjTextField5().getText(),
                    view.getjTextField1().getText(),
                    view.getjTextField2().getText(),
                    view.getjTextField3().getText()
            );

            service.modifier(c);
            JOptionPane.showMessageDialog(view, "Client modifié !");
            viderFormulaire();
            chargerClients();

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(view, "Erreur modification !");
        
        }}
    }

    // ================= SUPPRIMER =================
    private void supprimer() {
        if (selectedId == -1) return;

         if (selectedId == -1) {
            JOptionPane.showMessageDialog(view, "Sélectionnez un produit");
            
        }
     
       else{
        int confirm = JOptionPane.showConfirmDialog(
                view,
                "Confirmer la Suppression ?",
                "Confirmation",
                JOptionPane.YES_NO_OPTION
        );
        
        try {
            service.supprimer(selectedId);
            JOptionPane.showMessageDialog(view, "Le Client" + view.getjTextField5().getText() + "vient d'être supprimé !");
            viderFormulaire();
            chargerClients();

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(view, "Erreur de suppression !");
        }
         }
    }

    // ================= REMPLIR FORMULAIRE =================
    private void remplirFormulaire() {
        int row = view.getjTable1().getSelectedRow();
        if (row < 0) return;

        selectedId = (int) view.getjTable1().getValueAt(row, 0);

        
        view.getjTextField5().setText(view.getjTable1().getValueAt(row, 1).toString());
        view.getjTextField1().setText(view.getjTable1().getValueAt(row, 2).toString());
        view.getjTextField2().setText(view.getjTable1().getValueAt(row, 3).toString());
        view.getjTextField3().setText(view.getjTable1().getValueAt(row, 4).toString());
    }

    void serachbyName () throws SQLException{
          tableModel.setRowCount(0);
       String motCle = view.getjTextField4().getText();
       ArrayList<Client> clients;
       
       if(motCle.isEmpty()){
           clients = service.getAll();
          
       }
       
       else{
            clients = service.rechercher(motCle);
          
       }
         for (Client client : clients) {


           tableModel.addRow(new Object[]{
                
                client.getIdClient(),
                client.getNom(),
                client.getTelephone(),
                client.getAdresse(),
                client.getEmail()
         });
                   }
          view.getjTable1().setModel(tableModel);
          
    }
    
    
    
    // ================= VIDER =================
    private void viderFormulaire() {
        selectedId = -1;
        view.getjTextField5().setText("");
        view.getjTextField1().setText("");
        view.getjTextField2().setText("");
        view.getjTextField3().setText("");
    }
}
