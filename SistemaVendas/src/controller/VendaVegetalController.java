package controller;

import java.io.Serializable;

import model.Cliente;
import model.Produto;
import model.VendaVegetal;
import view.VendaView;

public class VendaVegetalController implements Serializable {
    private static final long serialVersionUID = 1L;
    private VendaView view;

    public VendaVegetalController(VendaView view) {
        this.view = view;
    }
    
    // criação de uma venda do tipo vegetal
    public void cadastrarVendaVegetal(Cliente cliente, Produto produto) {
        VendaVegetal vendaVegetal = new VendaVegetal(cliente, produto.getPrecoVenda(), produto.getDataHorario(), produto);
        view.exibirVenda(vendaVegetal);
    }
}
