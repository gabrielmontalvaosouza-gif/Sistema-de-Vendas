package model;

import java.util.Calendar;

public class VendaAnimal extends Venda {
	private static final long serialVersionUID = -7625980705675713069L;

	public VendaAnimal(Cliente cliente, double preco, Calendar dataHorario, Produto produto) {
		super(cliente, preco, dataHorario, produto);
	}

	@Override
	public double calcularValorFinal() {
		return getPreco() * 1.2;
	}

}
