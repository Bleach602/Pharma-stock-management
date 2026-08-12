/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Util;

import java.sql.DriverManager;

/**
 *
 * @author DX
 */
public class DbConnection {
      private static java.sql.Connection connection;
    
    static{
        try{
            
            Class.forName("com.mysql.cj.jdbc.Driver");
             connection =  DriverManager.getConnection("jdbc:mysql://localhost:3306/db_pharmacie","root","");

        }
        catch(Exception e){
            e.printStackTrace();
        }
    
    }
    
    public static java.sql.Connection getConnection(){
        
        return connection;
    }
}
