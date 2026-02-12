package model;

import java.io.Serializable;
import java.util.Calendar;

public class Produto implements Serializable {
    private static final long serialVersionUID = 1L;
	private String nome;
	private String origem;
	private double custoProducao;
	private double precoVenda;
	private Calendar dataHorario;
	
	public Produto (String nome, String origem, double custoProducao, double precoVenda, Calendar dataHorario) {
		this.nome = nome;
		this.origem = origem;
		this.custoProducao = custoProducao;
		this.precoVenda = calcularPrecoVenda();
		this.dataHorario = dataHorario;
	}
	
	public Produto(String nome2, String origem2, double custoProducao2) {
	
	}

	public String getNome() {
		return nome;
	}
	
	public String getOrigem() {
		return origem;
	}
	
	public double getCustoProducao() {
		return custoProducao;
	}
	
	public double getPrecoVenda() {
		return precoVenda;
	}
	
	public Calendar getDataHorario() {
		return dataHorario;
	}
	
	private double calcularPrecoVenda() {
        if (origem.equals("animal")) {
            return custoProducao * 1.2;
        }
        return custoProducao;
    }
	
}
