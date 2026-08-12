/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;

import DAO.implement.StockDAO;
import Model.StockDTO;
import java.util.ArrayList;
import java.sql.SQLException;

/**
 *
 * @author DX
 */
public class StockService {
        private StockDAO dao = new StockDAO();

    public ArrayList<StockDTO> getStock() throws SQLException {
        return dao.getStockGlobal();
    }
}
