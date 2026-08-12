/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.swing;

import Util.DbConnection;
import View.Stock_view;
import java.awt.Color;
import java.awt.Component;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;


public class StockTableRenderer extends DefaultTableCellRenderer {
    
       java.sql.Connection con = DbConnection.getConnection();
       Stock_view view = new Stock_view();
       
    
        @Override
    public Component getTableCellRendererComponent(JTable table,
                                                   Object value,
                                                   boolean isSelected,
                                                   boolean hasFocus,
                                                   int row,
                                                   int column) {

        Component c = super.getTableCellRendererComponent(
                table, value, isSelected, hasFocus, row, column);

        int quantite = (int) table.getValueAt(row, 3); // colonne Qté Totale
        Object dateObj = table.getValueAt(row, 5); // colonne date expiration

        c.setForeground(Color.BLACK);
        c.setBackground(Color.WHITE);

        String sql = "Select Seuil_alerte from produit";
        int Cred = 0,cyellow = 0,Cgreen = 0;
          
        
        
        if (dateObj != null) {

//            LocalDate dateExp = LocalDate.parse(dateObj.toString());
//            LocalDate today = LocalDate.now();
//
//            if (dateExp.isBefore(today)) {
//                c.setBackground(Color.RED);
//                c.setForeground(Color.WHITE);
//            }
//            else if (dateExp.isBefore(today.plusDays(30))) {
//                c.setBackground(Color.YELLOW);
//            }
              try {
                 PreparedStatement ps = con.prepareStatement(sql);
                  ResultSet rs = ps.executeQuery();
                  while(rs.next()) {                      
                      int seuil = rs.getInt("Seuil_alerte");
                      
                      if (quantite < seuil) {
               
                c.setBackground(Color.RED);
            }
                      else if(quantite == seuil){
                           c.setBackground(Color.ORANGE);
                      }
              else {
                c.setBackground(Color.GREEN);
            }
                      ps.close();
                      rs.close();
                  }
                 
             
            } 
              
              catch (Exception e) {
            }
              
           
        }

        if (isSelected) {
            c.setBackground(table.getSelectionBackground());
            c.setForeground(table.getSelectionForeground());
        }
        
         

        return c;
        
         
    }
}
