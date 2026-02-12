package model;

import java.io.Serializable;
import java.util.Calendar;

public abstract class Venda implements Serializable {
    private static final long serialVersionUID = 1L;
    private Cliente cliente;
    private double preco;
    private Calendar dataHorario;
    private Produto produto;

    public Venda(Cliente cliente, double preco, Calendar dataHorario, Produto produto) {
        this.cliente = cliente;
        this.preco = preco;
        this.dataHorario = dataHorario;
        this.produto = produto;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public Calendar getDataHorario() {
        return dataHorario;
    }

    public void setDataHorario(Calendar dataHorario) {
        this.dataHorario = dataHorario;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public abstract double calcularValorFinal();

}
