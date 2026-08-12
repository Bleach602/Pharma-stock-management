/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.util.Date;

/**
 *  rs.getString("Id_vente"),
                    rs.getString("Client"),
                    rs.getString("Nom"),
                    rs.getInt("quantite"),
                    rs.getDouble("Prix_unitaire"),
                    rs.getDouble("Montant")
 *
 * @author DX
 */
public class Vente {
    private int idVente;
    private Date dateVente;
    private double montantTotal;
    private int idClient;
    
    //********** exception 
    private String client;
    private String nom;
    private int quantite;
    private double prix;
    private double montant;
    //************fin rxception

    public String getIdclient() {
        return client;
    }

    public Vente(int idVente, String Client, String nom, int quantite, double prix, double montant) {
        this.idVente = idVente;
        this.client = Client;
        this.nom = nom;
        this.quantite = quantite;
        this.prix = prix;
        this.montant = montant;
    }

    public void setclient(String idclient) {
        this.client = idclient;
    }

    public String getClient() {
        return client;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public double getMontant() {
        return montant;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }

    public Vente() {}

    public Vente(int idVente, Date dateVente, double montantTotal, int idClient) {
        this.idVente = idVente;
        this.dateVente = dateVente;
        this.montantTotal = montantTotal;
        this.idClient = idClient;
    }

    public int getIdVente() {
        return idVente;
    }

    public void setIdVente(int idVente) {
        this.idVente = idVente;
    }

    public Date getDateVente() {
        return dateVente;
    }

    public void setDateVente(Date dateVente) {
        this.dateVente = dateVente;
    }

    public double getMontantTotal() {
        return montantTotal;
    }

    public void setMontantTotal(double montantTotal) {
        this.montantTotal = montantTotal;
    }

    public int getIdClient() {
        return idClient;
    }

    public void setIdClient(int idClient) {
        this.idClient = idClient;
    }

  
}
