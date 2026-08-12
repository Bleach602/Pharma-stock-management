/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author DX
 */
public class Categorie {
    private int idCategorie;
    private String nomCaString;

    public int getIdCategorie() {
        return idCategorie;
    }

    public void setIdCategorie(int idCategorie) {
        this.idCategorie = idCategorie;
    }

    public String getNomCaString() {
        return nomCaString;
    }

    public void setNomCaString(String nomCaString) {
        this.nomCaString = nomCaString;
    }

    public Categorie(int idCategorie, String nomCaString) {
        this.idCategorie = idCategorie;
        this.nomCaString = nomCaString;
    }
      public Categorie( String nomCaString) {
        this.nomCaString = nomCaString;
    }
      public Categorie(){}
      
      public String toString(){
          return nomCaString;
      }
}
