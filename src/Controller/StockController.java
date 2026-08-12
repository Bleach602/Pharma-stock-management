/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.StockDTO;
import Service.StockService;
import View.Stock_view;
import com.swing.StockTableRenderer;
import java.time.LocalDate;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import java.sql.SQLException;
import java.util.concurrent.Executors;
import javax.swing.table.DefaultTableModel;


public class StockController {
       private Stock_view view;
    private StockService service;
        DefaultTableModel tableModel  = new DefaultTableModel();

    


    public StockController(Stock_view view) {
        this.view = view;
        this.service = new StockService();
       
        
        tableModel.addColumn("Id");
        tableModel.addColumn("Produit");
        tableModel.addColumn("Categorie");
        tableModel.addColumn("Quantitée");
        tableModel.addColumn("Nbre Lots");
        tableModel.addColumn("Prochaine");
        tableModel.addColumn("Alerte");

        view.getjButton1().addActionListener(e -> {
            chargerStock();
            view.getjTable1().setDefaultRenderer(Object.class, new  StockTableRenderer());
        });
        System.out.println("clikkk  okkkkk");

    }

    private void chargerStock() {
       tableModel.setRowCount(0);
      
        try {

            ArrayList<StockDTO> liste = service.getStock();
            System.out.println("nbrede ligne avnat ajout" + view.getjTable1().getRowCount());
            for (StockDTO s : liste) {

                String alerte = "";

                if (s.getQuantiteTotale() < 5) {
                    alerte = "⚠ Stock faible";
                }

//                if (s.getProchaineExpiration() != null &&
//                        s.getProchaineExpiration().isBefore(LocalDate.now().plusDays(30))) {
//                    alerte = "⚠ Expire bientôt";
//                }

                tableModel.addRow(new Object[]{
                        s.getIdProduit(),
                        s.getNomProduit(),
                        s.getCategorie(),
                        s.getQuantiteTotale(),
                        s.getNombreLots(),
                        s.getProchaineExpiration(),
                        alerte
                });
            }
             view.getjTable1().setModel(tableModel);
             System.out.println("nbrede ligne apères ajout" + view.getjTable1().getRowCount());



        } catch (SQLException e) {
            JOptionPane.showMessageDialog(view, "Erreur chargement stock !");
            e.printStackTrace();
            e.getErrorCode();
            e.getMessage();
        }
    }
}
