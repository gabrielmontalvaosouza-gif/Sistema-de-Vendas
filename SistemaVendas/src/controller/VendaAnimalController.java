package controller;

import java.io.Serializable;

import model.Cliente;
import model.Produto;
import model.VendaAnimal;
import view.VendaView;

public class VendaAnimalController implements Serializable {
    private static final long serialVersionUID = 1L;
    private VendaView view;

    public VendaAnimalController(VendaView view) {
        this.view = view;
    }

    // criação de uma venda do tipo animal
    public void cadastrarVendaAnimal(Cliente cliente, Produto produto) {
        VendaAnimal vendaAnimal = new VendaAnimal(cliente, produto.getPrecoVenda(), produto.getDataHorario(), produto);
        view.exibirVenda(vendaAnimal);
    }
}
