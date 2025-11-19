/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package DAO;

/**
 *
 * @author Rodrigo de Sousa Lisboa Santos
 */

import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.List;
import projeto1rodrigo.Modelo;

public interface ModeloDAO {
    public int inserir(Modelo modelo);
    public int editar(Modelo modelo);
    public int apagar(int codigo) throws ClassNotFoundException, SQLException, SQLIntegrityConstraintViolationException;
    public List<Modelo> listar();
    public Modelo listar(int codigo);
}
