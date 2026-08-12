/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.Produit;
import Model.Utilisateur;
import Service.UtilisateurService;
import View.Utilisateurs_view;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author DX
 */
public class UtilisateurController {
       private Utilisateurs_view view = new Utilisateurs_view(); 
    private UtilisateurService service;

    public UtilisateurController(Utilisateurs_view view){
        this.view = view;
        this.service = new UtilisateurService();

       // chargerTable();
        initActions();
    }

    private void chargerTable(){
        remplirjTable(service.getAll());
    }
    
  
    private void initActions(){

        // Ajouter
        view.btnAjouter.addActionListener(e -> {

            Utilisateur u = new Utilisateur();

            u.setNom(view.txtNom.getText());
            u.setPassword(view.txtPassword.getText());
            u.setMail(view.txtEmail.getText());
            u.setRole(view.comboRole.getSelectedItem().toString());
            
            if(view.txtNom.getText().isEmpty() && view.txtPassword.getText().isEmpty() ){
                JOptionPane.showMessageDialog(view, "Ereur d'insertion !!");
                
            }
            else{
                 service.ajouter(u);
            chargerTable();
            view.clean();
            }
           
        });

        // Modifier
        view.getBtnModifier().addActionListener(e -> {

                  int id = view.getTableUtilisateur().getSelectedRow();
                  int val = (int) view.getTableUtilisateur().getValueAt(id, 0);
                  
                    if (id == -1) {
            JOptionPane.showMessageDialog(view, "Sélectionnez un utilisateur dans le tableau");
            return;
        }
  
            Utilisateur u = new Utilisateur();

            u.setId(val);
            u.setNom(view.txtNom.getText());
            u.setPassword(view.txtPassword.getText());
            u.setMail(view.txtEmail.getText());
            u.setRole(view.comboRole.getSelectedItem().toString());

            service.modifier(u);
            chargerTable();            view.clean();

        });

        // Supprimer
        view.getBtnSupprimer().addActionListener(e -> {
        int id = view.getTableUtilisateur().getSelectedRow();
         int val = (int) view.getTableUtilisateur().getValueAt(id, 0);
         
          if (id == -1) {
            JOptionPane.showMessageDialog(view, "Sélectionnez un utilisateurs dans le tableau");
            return;
        }
         
         int confirm = JOptionPane.showConfirmDialog(
                view,
                "Confirmer la suppression ?",
                "Confirmation",
                JOptionPane.YES_NO_OPTION
        );
         
         if (confirm == JOptionPane.YES_OPTION) {
             
            service.supprimer(val);
            chargerTable();
         }
            if(id == -1) return;
          
        });

        // Actualiser
        view.getBtnActualiser().addActionListener(e -> chargerTable());
        
        
        view.getTableUtilisateur().addMouseListener(new MouseAdapter() {
    public void mouseClicked(MouseEvent e){

        int row = view.getTableUtilisateur().getSelectedRow();

         view.jLabel5.setText(
                view.getTableUtilisateur().getValueAt(row,0).toString()
        );
         
        view.getTxtNom().setText(
                view.getTableUtilisateur().getValueAt(row,1).toString()
        );

        view.getTxtPassword().setText(
                view.getTableUtilisateur().getValueAt(row,2).toString()
        );
        
         view.getTxtEmail().setText(
                view.getTableUtilisateur().getValueAt(row,3).toString()
        );

        view.getComboRole().setSelectedItem(
                view.getTableUtilisateur().getValueAt(row,4).toString()
        );
    }
});
        
        
        
        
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
        
        
        
        
    }
    
  public void remplirjTable(List<Utilisateur> liste){
      DefaultTableModel model= (DefaultTableModel)view.getTableUtilisateur().getModel();
      
      model.setRowCount(0);
      
      for (Utilisateur utilisateur : liste) {
          model.addRow(new Object[]{
          utilisateur.getId(),
          utilisateur.getNom(),
          utilisateur.getPassword(),
          utilisateur.getMail(),
          utilisateur.getRole()
          });
      }
  }
  
  
//  
   public void rechercher(){
       DefaultTableModel model= (DefaultTableModel)view.getTableUtilisateur().getModel();
       String motCle = view.getjTextField4().getText();
      model.setRowCount(0);
      
        int row = view.getTableUtilisateur().getSelectedRow();
       ArrayList<Utilisateur> utilisateurs;
       
       if(motCle.isEmpty()){
           utilisateurs = service.SeracBYName(motCle);
       }
       
       else{
           utilisateurs = service.SeracBYName(motCle);
          
       }
         for (Utilisateur utilisateur : utilisateurs) {


           model.addRow(new Object[]{
                
               utilisateur.getId(),
               utilisateur.getNom(),
               utilisateur.getPassword(),
               utilisateur.getMail(),
               utilisateur.getRole()
          
          
         });
                   }
        
       }
}
