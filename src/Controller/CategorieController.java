/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.Categorie;
import Service.CategorieService;
import View.CategorieView;
import View.Categorie_view;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author DX
 */
public class CategorieController {
    private Categorie_view view;
    private CategorieService service;
    DefaultTableModel tableModel = new DefaultTableModel(); 


    public CategorieController(Categorie_view view) {
        this.view = view;
        this.service = new CategorieService();
        
          tableModel.addColumn("ID");
         tableModel.addColumn("Nom");
        initController();
        //chargerTable();
    }

    private void initController() {

        view.getjButton12().addActionListener(e -> ajouter());
        view.getjButton8().addActionListener(e -> modifier());
        view.getjButton9().addActionListener(e -> supprimer());
        view .getjButton10().addActionListener(e -> chargerTable());
        view.getjTable1().getSelectionModel()
                .addListSelectionListener(e -> remplirFormulaire());
    }

    private void ajouter() {
        service.ajouterCategorie(view.getjTextField2().getText());
         JOptionPane.showMessageDialog(view, "ok");
        nettoyer();
        
    }

    private void modifier() {

        int id = Integer.parseInt(view.getjTextField1().getText());
        service.modifierCategorie(id, view.getjTextField2().getText());
                 JOptionPane.showMessageDialog(view, "ok");

        nettoyer();
    }

    private void supprimer() {

        int id = Integer.parseInt(view.getjTextField1().getText());
        service.supprimerCategorie(id);
       JOptionPane.showMessageDialog(view, "ok");

        nettoyer();
    }

    private void chargerTable() {

        tableModel.setRowCount(0);

        ArrayList<Categorie> categories = service.getAllCategories();
       
          tableModel.setRowCount(0);
          
        for (Categorie c : categories) {

            tableModel.addRow(new Object[]{
                    c.getIdCategorie(),
                    c.getNomCaString()
            });
        }
        view.getjTable1().setModel(tableModel);
       
    }

    private void remplirFormulaire() {

        int row = view.getjTable1().getSelectedRow();

        if (row == -1) return;

        view.getjTextField1().setText(
                tableModel.getValueAt(row, 0).toString());

        view.getjTextField2().setText(
                tableModel.getValueAt(row, 1).toString());
    }

    private void nettoyer() {
        view.getjTextField1().setText("");
        view.getjTextField2().setText("");
    }
}

