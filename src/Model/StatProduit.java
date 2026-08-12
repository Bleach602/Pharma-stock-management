/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author DX
 */
public class StatProduit {
       private String nomProduit;
    private double total;

    public StatProduit(String nomProduit, double total) {
        this.nomProduit = nomProduit;
        this.total = total;
    }

    public String getNomProduit() {
        return nomProduit;
    }

    public double getTotal() {
        return total;
    }
}
