/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;


public class Produit {
    
    private int ipProduit;
    private String nom;
    private String description;
    private double prixVente;
    private int seuilAlerte;
    private String photo;
    private int idCategori;

    public int getIpProduit() {
        return ipProduit;
    }

    public void setIpProduit(int ipProduit) {
        this.ipProduit = ipProduit;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrixVente() {
        return prixVente;
    }

    public void setPrixVente(double prixVente) {
        this.prixVente = prixVente;
    }

    public int getSeuilAlerte() {
        return seuilAlerte;
    }

    public void setSeuilAlerte(int seuilAlerte) {
        this.seuilAlerte = seuilAlerte;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public int getIdCategori() {
        return idCategori;
    }

    public void setIdCategori(int idCategori) {
        this.idCategori = idCategori;
    }
    
    public String toString(){
        return  nom;
    }

    public Produit(int ipProduit, String nom, String description, double prixVente, int seuilAlerte, String photo, int idCategori) {
        this.ipProduit = ipProduit;
        this.nom = nom;
        this.description = description;
        this.prixVente = prixVente;
        this.seuilAlerte = seuilAlerte;
        this.photo = photo;
        this.idCategori = idCategori;
    }

    public Produit(String nom, String description, double prixVente, int seuilAlerte, String photo, int idCategori) {
        this.nom = nom;
        this.description = description;
        this.prixVente = prixVente;
        this.seuilAlerte = seuilAlerte;
        this.photo = photo;
        this.idCategori = idCategori;
    }

    public Produit() {
    }
    
    
    
}
