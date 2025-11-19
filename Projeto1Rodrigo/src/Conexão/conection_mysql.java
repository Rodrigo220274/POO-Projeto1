/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Conexão;

/**
 *
 * @author Rodrigo de Sousa Lisboa Santos
 */

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class conection_mysql {
    
    private static final String USUARIO = "root";
    private static final String SENHA = "123456";
    private static final String URL_BANCO = "jdbc:mysql://localhost:3306/papelaria";
    
    public static Connection getConexao() throws SQLException, ClassNotFoundException {
        //Faz com que a classe seja carregada pela JVM
        Class.forName("com.mysql.jdbc.Driver");

        return DriverManager.getConnection(URL_BANCO, USUARIO, SENHA);
    }
    
}