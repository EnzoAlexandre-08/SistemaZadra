/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bean;

import java.util.Date;

/**
 *
 * @author u08059751107
 */
public class ElzCompras {

    /**
     * @return the elzValor
     */
    public Double getElzValor() {
        return elzValor;
    }

    /**
     * @param elzValor the elzValor to set
     */
    public void setElzValor(Double elzValor) {
        this.elzValor = elzValor;
    }

    /**
     * @return the elzPreco
     */
    public Double getElzPreco() {
        return elzPreco;
    }

    /**
     * @param elzPreco the elzPreco to set
     */
    public void setElzPreco(Double elzPreco) {
        this.elzPreco = elzPreco;
    }

       private int elzIdCompras;
    private int elzIdFornecedor;
    private Double elzPreco;
    private Double elzValor;
    private String elzForma;
    private Date elzDataCompra;
    private String elzStatusC;
    private String elzDescricao;
    
    
    /**
     * @return the elzIdCompras
     */
    public int getElzIdCompras() {
        return elzIdCompras;
    }

    /**
     * @param elzIdCompras the elzIdCompras to set
     */
    public void setElzIdCompras(int elzIdCompras) {
        this.elzIdCompras = elzIdCompras;
    }

    /**
     * @return the elzIdFornecedor
     */
    public int getElzIdFornecedor() {
        return elzIdFornecedor;
    }

    /**
     * @param elzIdFornecedor the elzIdFornecedor to set
     */
    public void setElzIdFornecedor(int elzIdFornecedor) {
        this.elzIdFornecedor = elzIdFornecedor;
    }

    /**
     * @return the elzPreco
     */


    /**
     * @return the elzForma
     */
    public String getElzForma() {
        return elzForma;
    }

    /**
     * @param elzForma the elzForma to set
     */
    public void setElzForma(String elzForma) {
        this.elzForma = elzForma;
    }

    /**
     * @return the elzDataCompra
     */
    public Date getElzDataCompra() {
        return elzDataCompra;
    }

    /**
     * @param elzDataCompra the elzDataCompra to set
     */
    public void setElzDataCompra(Date elzDataCompra) {
        this.elzDataCompra = elzDataCompra;
    }

    /**
     * @return the elzStatusC
     */
    public String getElzStatusC() {
        return elzStatusC;
    }

    /**
     * @param elzStatusC the elzStatusC to set
     */
    public void setElzStatusC(String elzStatusC) {
        this.elzStatusC = elzStatusC;
    }

    /**
     * @return the elzDescricao
     */
    public String getElzDescricao() {
        return elzDescricao;
    }

    /**
     * @param elzDescricao the elzDescricao to set
     */
    public void setElzDescricao(String elzDescricao) {
        this.elzDescricao = elzDescricao;
    }
}
