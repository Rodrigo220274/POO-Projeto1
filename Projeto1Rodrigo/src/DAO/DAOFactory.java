/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package DAO;

/**
 *
 * @author aluno
 */

public class DAOFactory {
       public static CanetaDAO criarCanetaDAO() {
        return new CanetaDAOJDBC();
    } 
       
       public static ModeloDAO criarModeloDAO() {
        return new ModeloDAOJDBC();
    } 
}
