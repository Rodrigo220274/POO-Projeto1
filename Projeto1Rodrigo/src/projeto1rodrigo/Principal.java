/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package projeto1rodrigo;

import Conexão.conection_mysql;
import DAO.*;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author Rodrigo de Sousa Lisboa Santos
 */
public class Principal {
    /**
     * @param args the command line arguments
     */
    
    static ArrayList<Caneta> canetas = new ArrayList<>();
    static ModeloDAO modeloDAO = DAOFactory.criarModeloDAO();
    static CanetaDAO canetaDAO = DAOFactory.criarCanetaDAO();
    
    public static void main(String[] args) throws SQLException, ClassNotFoundException {
        Scanner s= new Scanner(System.in);
        
        if (conection_mysql.getConexao()!=null)
        {
            System.out.println("Conectado com sucesso!");
        } else {
            System.out.println("Erro na conexão...");
        }
        System.out.println("Cadastro de Canetas: ");
        while(true){
            System.out.println("Informe o modelo(Digite SAIR para encerrar): ");
            String modelo = s.next();
            if (modelo.equalsIgnoreCase("Sair")){
                imprimir();
                System.out.println("Encerrando o programa...");
                break;
            }
            System.out.println("Informe a cor: ");
            String cor = s.next();
            System.out.println("Informe a ponta: ");
            float ponta = s.nextFloat();
            System.out.println("Informe a carga: ");
            int carga = s.nextInt();
            System.out.println("Informe se tampada sim ou não: ");
            String opcao = s.next();
            boolean tampada;
            tampada = opcao.equalsIgnoreCase("sim");
            
            
            
            Modelo m = new Modelo();
            m.setDescricao(modelo);
            int linha = modeloDAO.inserir(m);
            if (linha > 0) {
                System.out.println("Modelo Inserido com Sucesso!");
            } else {
                System.out.println("Erro ao inserir Modelo");
            }
            
            List<Modelo> modelos = modeloDAO.listar();
            Modelo ultimoModelo = modelos.get(modelos.size() - 1);
            
            Caneta caneta1 = new Caneta();
            caneta1.setModelo(ultimoModelo);
            caneta1.setCor(cor);
            caneta1.setPonta(ponta);
            caneta1.setCarga(carga);
            caneta1.setTampada(tampada);
            linha = canetaDAO.inserir(caneta1);        
            if (linha > 0) {
                System.out.println("Caneta Inserida com Sucesso!");
            } else {
                System.out.println("Erro ao inserir Caneta");
            }        
            System.out.println(caneta1);
        }
    }

    private static void imprimir() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
}