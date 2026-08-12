/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.VenteDetailHistorique;
import Model.VenteHistorique;
import Service.VenteService;
import View.VenteDetailView;
import View.VenteHistoriqueView;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author DX
 */
public class histirique_vente {
     private VenteHistoriqueView view = new VenteHistoriqueView();
     private VenteService service = new VenteService();

    public histirique_vente(VenteHistoriqueView view) {
        this.view = view;
        this.service = new VenteService();
        init();
        chargerTable();
    }

    private void init() {

        view.getBtnActualiser().addActionListener(e -> chargerTable());
        
        view.getjButton2().addActionListener((e) -> {
           
            
            int row = view.getjTable1().getSelectedRow();
            
            if(row ==-1)JOptionPane.showMessageDialog(null, "veuillez selectionner une vente dans le tableau !");
            
            int idVente = (int) view.getjTable1()
                    .getValueAt(row, 0);
            System.out.println("ligne clique");
            
            
            ArrayList<VenteDetailHistorique> details = (ArrayList<VenteDetailHistorique>) service.getDetails(idVente);
              VenteDetailView detailView = new VenteDetailView(null, true);
        
         DefaultTableModel model =
        (DefaultTableModel) detailView.getjTable1().getModel();
        model.setRowCount(0);
        
        for (VenteDetailHistorique d : details) {
           model.addRow(new Object[]{
                d.getNomProduit(),
                d.getQuantite(),
                d.getPrixUnitaire(),
                d.getSousTotal()
        });
       }
        detailView.getjTable1().setModel(model);
   
        detailView.jLabel2.setText(view.getjTable1().getValueAt(row, 2).toString());
        detailView.jLabel3.setText(view.getjTable1().getValueAt(row, 1).toString());
        
       detailView.setVisible(true);
   
           
        
        });
    }

    private void chargerTable() {

        DefaultTableModel model = (DefaultTableModel) view.getjTable1().getModel();
        model.setRowCount(0);

        for (VenteHistorique vh : service.getHistorique()) {

            model.addRow(new Object[]{
                    vh.getIdVente(),
                    vh.getDateVente(),
                    vh.getNomClient(),
                    vh.getTotal()
            });
        }
    }
    
    
}
