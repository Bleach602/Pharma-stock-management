/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Service.HistoriqueApprovisionnementService;
import View.HistoriqueApprovisionnement_view;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author DX
 */
public class HistoriqueApprovisionnementController {
     private HistoriqueApprovisionnement_view view;
    private HistoriqueApprovisionnementService service;
         DefaultTableModel tableModel = new DefaultTableModel(); 


    public HistoriqueApprovisionnementController(HistoriqueApprovisionnement_view view,
                                                 HistoriqueApprovisionnementService service) {
        this.view = view;
        this.service = service;

        view.getjButton1().addActionListener(e -> chargerHistorique());
        
        
        tableModel.addColumn("Id_lot");
        tableModel.addColumn("Produit");
        tableModel.addColumn("Quantite");
        tableModel.addColumn("Date Aprovisionnement");
        tableModel.addColumn("Date expiration");
    }

    public void chargerHistorique() {
        tableModel.setRowCount(0); // vide la JTable
        for (Object[] row : service.getAllHistorique()) {
           tableModel.addRow(row);
        }
        view.getjTable1().setModel(tableModel);
    }
}
