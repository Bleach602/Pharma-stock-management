/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;
import Model.Produit;
import java.util.ArrayList;
/**
 *
 * @author DX
 */
public interface ProduitDAO {
    
    
    public abstract void Save(Produit p);
    public abstract void Update(Produit p);
    public abstract void delete(int id);
    Produit findbyId(int id);
    public abstract ArrayList<Produit>findAll();
    public ArrayList <Produit> searchName(String keyword);
    
    
}
