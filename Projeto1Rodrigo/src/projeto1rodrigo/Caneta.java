/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package projeto1rodrigo;

/**
 *
 * @author Rodrigo de Sousa Lisboa Santos
 */
public class Caneta {
    private int codigo;
    private Modelo modelo;
    private String cor;
    private String sn;
    private float ponta;
    private int carga;

    private boolean tampada;

    @Override
    public String toString() {
        return "Caneta{" + "codigo=" + codigo + ", modelo=" + modelo + ", cor=" + cor + ", sn=" + sn + ", ponta=" + ponta + ", carga=" + carga + ", tampada=" + tampada + '}';
    }
    
    public Modelo getModelo() {
        return modelo;
    }

    public void setModelo(Modelo modelo) {
        this.modelo = modelo;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public String getSn() {
        return sn;
    }

    public void setSn(String sn) {
        this.sn = sn;
    }

    public float getPonta() {
        return ponta;
    }

    public void setPonta(float ponta) {
        this.ponta = ponta;
    }

    public int getCarga() {
        return carga;
    }

    public void setCarga(int carga) {
        
            if (carga > 100){
                this.carga = 100;
            }
            if (carga < 0){
                this.carga = 0;
            }else {
        this.carga = carga;
            }
    }

    public boolean isTampada() {
        return tampada;
    }

    public void setTampada(boolean tampada) {
        this.tampada = tampada;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }



}
