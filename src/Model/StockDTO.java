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
public class StockDTO {
      private int idProduit;
    private String nomProduit;
    private String categorie;
    private int quantiteTotale;
    private int nombreLots;
    private LocalDate prochaineExpiration;

    public StockDTO(int idProduit, String nomProduit, String categorie,
                    int quantiteTotale, int nombreLots,
                    LocalDate prochaineExpiration) {

        this.idProduit = idProduit;
        this.nomProduit = nomProduit;
        this.categorie = categorie;
        this.quantiteTotale = quantiteTotale;
        this.nombreLots = nombreLots;
        this.prochaineExpiration = prochaineExpiration;
    }

    public int getIdProduit() { return idProduit; }
    public String getNomProduit() { return nomProduit; }
    public String getCategorie() { return categorie; }
    public int getQuantiteTotale() { return quantiteTotale; }
    public int getNombreLots() { return nombreLots; }
    public LocalDate getProchaineExpiration() { return prochaineExpiration; }
}
