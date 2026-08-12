/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.time.LocalDate;

/**
 *
 * @author DX
 */
public class Lot {
    
    private int idLot;
    private int idProduit;
    private int quantite;
    private double prixAchat;
    private LocalDate dateExpiration;
    private Produit produit;

    public Produit getProduit() {
        return produit;
    }

    public void setProduit(Produit produit) {
        this.produit = produit;
    }

    public Lot(int idLot, int idProduit, int quantite, double prixAchat, LocalDate dateExpiration) {
        this.idLot = idLot;
        this.idProduit = idProduit;
        this.quantite = quantite;
        this.prixAchat = prixAchat;
        this.dateExpiration = dateExpiration;
    }

    public Lot() {
    }

    public Lot(int idProduit, int quantite, double prixAchat, LocalDate dateExpiration) {
        this.idProduit = idProduit;
        this.quantite = quantite;
        this.prixAchat = prixAchat;
        this.dateExpiration = dateExpiration;
    }

    public int getIdLot() {
        return idLot;
    }

    public void setIdLot(int idLot) {
        this.idLot = idLot;
    }

    public int getIdProduit() {
        return idProduit;
    }

    public void setIdProduit(int idProduit) {
        this.idProduit = idProduit;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    public double getPrixAchat() {
        return prixAchat;
    }

    public void setPrixAchat(double prixAchat) {
        this.prixAchat = prixAchat;
    }

    public LocalDate getDateExpiration() {
        return dateExpiration;
    }

    public void setDateExpiration(LocalDate dateExpiration) {
        this.dateExpiration = dateExpiration;
    }
    
    
    
}
