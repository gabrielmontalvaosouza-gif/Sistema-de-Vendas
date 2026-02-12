package model;

import java.util.Calendar;

public class VendaVegetal extends Venda {
	private static final long serialVersionUID = -8434602915525692499L;

	public VendaVegetal(Cliente cliente, double preco, Calendar dataHorario, Produto produto) {
		super(cliente, preco, dataHorario, produto);
	}

	@Override
	public double calcularValorFinal() {
		return getPreco();
	}
}
