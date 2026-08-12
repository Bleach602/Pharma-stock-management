/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.util.Date;

/**
 *
 * @author DX
 */
public class VenteHistorique {
     private int idVente;
    private Date dateVente;
    private String nomClient;
    private double total;

    public VenteHistorique() {}

    public VenteHistorique(int idVente, Date dateVente, String nomClient, double total) {
        this.idVente = idVente;
        this.dateVente = dateVente;
        this.nomClient = nomClient;
        this.total = total;
    }

    public int getIdVente() { return idVente; }
    public void setIdVente(int idVente) { this.idVente = idVente; }

    public Date getDateVente() { return dateVente; }
    public void setDateVente(Date dateVente) { this.dateVente = dateVente; }

    public String getNomClient() { return nomClient; }
    public void setNomClient(String nomClient) { this.nomClient = nomClient; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }
}
