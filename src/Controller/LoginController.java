/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import View.MainFrame;
import Model.Utilisateur;
import Service.UtilisateurService;
import Util.DbConnection;
import View.Facture;
import View.Login;
import java.awt.Color;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;


public class LoginController {
    
    Login login ;
  
    UtilisateurService service;
    
    public  LoginController(Login login){
        this.login = login;
                login = new Login();
        this.service = new UtilisateurService();
        
        
       initController();

      setPasswordTonew();
    }
    
     private void seConnecter() {

        String username = login.getTxtUsername().getText();
        String password = String.valueOf(login.getTxtPassword().getPassword());

        Utilisateur user = service.login(username, password);
           Facture facture = new Facture(null);

        if (user == null) {
            JOptionPane.showMessageDialog(login,
                    "Nom d'utilisateur ou mot de passe incorrect");
            return;
        }

        JOptionPane.showMessageDialog(login,
                "Connexion réussie");

        ouvrirInterfaceSelonRole(user);
        facture.jTextField4.setText(login.getTxtUsername().getText());
    }
    
      private void initController() {

        login.getBtnLogin().addActionListener(e -> seConnecter());
    }

    
   void ouvrirInterfaceSelonRole(Utilisateur user){
       
    MainFrame main = new MainFrame();
 

    if (user.getRole().equals("ADMIN")) {

        main.getGetMenuDashboard().setEnabled(true);
        main.getGetMenuUtilisateur().setEnabled(true);
       

    } else {

        main.getGetMenuDashboard().setEnabled(false);
        main.getGetMenuUtilisateur().setEnabled(false);
        

    }

    main.setVisible(true);
    
    login.hide();// fermer login
   }
    
   
     
   
    void setPasswordTonew(){
        java.sql.Connection con = DbConnection.getConnection();
         
        String pass = login.getjTextField1().getText();
        String confirmPass= login.getjPasswordField1().getText();
        String email= login.getjTextField5().getText();
                String mail= login.jLabel15.getText();

        
       login.getjButton1().addActionListener((ae) -> {
           
           
    try  {
        PreparedStatement ps = con.prepareStatement("update user set Password_user='"+pass+"' where Emial_user='"+mail+"'");
   
       
        if(ps.executeUpdate() != 0){
              JOptionPane.showMessageDialog(login, "votre mot de passe vient d'être modifier ", "Succes", JOptionPane.INFORMATION_MESSAGE);

        }
        else{
              JOptionPane.showMessageDialog(login, "Modification impossible!! ", "Echec", JOptionPane.ERROR_MESSAGE);

        }
//

        
    } catch (SQLException e) {
        e.printStackTrace();
        
        JOptionPane.showMessageDialog(login, e.getMessage());
    }
           
       });
       
    }
}
