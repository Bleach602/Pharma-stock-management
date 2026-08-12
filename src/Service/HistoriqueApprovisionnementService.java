/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;

import DAO.implement.HistoriqueApprovisionnementDAO;
import java.util.List;

/**
 *
 * @author DX
 */
public class HistoriqueApprovisionnementService {
       private HistoriqueApprovisionnementDAO dao;

    public HistoriqueApprovisionnementService(HistoriqueApprovisionnementDAO dao) {
        this.dao = dao;
    }

    public List<Object[]> getAllHistorique() {
        return dao.getAllHistorique();
    }
}
