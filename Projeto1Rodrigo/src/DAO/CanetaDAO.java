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

import java.util.List;
import projeto1rodrigo.Caneta;

public interface CanetaDAO {
    public int inserir(Caneta caneta);
    public int editar(Caneta caneta);
    public int apagar(int id);
    public List<Caneta> listar();
    public Caneta listar(int id);
}
