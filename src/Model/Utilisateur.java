/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author DX
 */
public class Utilisateur {
        private int id;
    private String nom;
    private String password;
    private String mail;
    private String role;

    public Utilisateur() {}

    public Utilisateur(int id, String nom,
                       String password,
                       String mail,
                       String role) {
        this.id = id;
        this.nom = nom;
        this.mail = mail;
        this.password = password;
        this.role = role;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Utilisateur(String nom, String password, String mail, String role) {
        this.nom = nom;
        this.password = password;
        this.mail = mail;
        this.role = role;
    }

}
