package controller;

import java.io.Serializable;

import model.Cliente;
import view.ClienteView;

public class ClienteController implements Serializable {
    private static final long serialVersionUID = 1L;
	private ClienteView view;
	
	public ClienteController(ClienteView view) {
		this.view = view;
	}
	
	public void cadastrarCliente() {
		Cliente cliente =
		view.solicitarDadosCliente();
		view.exibirCliente(cliente);
	}
}
