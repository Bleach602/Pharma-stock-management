/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author DX
 */
public class LignePanier {
    private int idProduit;
    private String nomProduit;
    private int quantite;
    private double prixUnitaire;

    public LignePanier(int idProduit, String nomProduit, int quantite, double prixUnitaire) {
        this.idProduit = idProduit;
        this.nomProduit = nomProduit;
        this.quantite = quantite;
        this.prixUnitaire = prixUnitaire;
    }

    public int getIdProduit() { return idProduit; }
    public String getNomProduit() { return nomProduit; }
    public int getQuantite() { return quantite; }
    public double getPrixUnitaire() { return prixUnitaire; }

    public double getTotal() {
        return quantite * prixUnitaire;
    }
}
