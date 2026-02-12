package view;

import java.io.Serializable;
import java.util.Scanner;

import model.Produto;

public class ProdutoView implements Serializable {
	private static final long serialVersionUID = 1L;
	private transient Scanner scanner;
	    
	    public ProdutoView() {
	        scanner = new Scanner(System.in);
	    }
	    
	    public String obterNome() {
	        System.out.print("Nome do produto: ");
	        return scanner.nextLine();
	    }
	    
	    public String obterOrigem() {
	        System.out.print("Origem (vegetal/animal): ");
	        return scanner.nextLine();
	    }
	    
	    public double obterCustoProducao() {
	    	double custo = 0;
	        while (true) {
	            try {
	                System.out.print("Custo de produção: ");
	                custo = Double.parseDouble(scanner.nextLine().replace(",", ".")); // Aceita ',' e '.'
	                if (custo < 0) {
	                    System.out.println("O custo de produção não pode ser negativo. Tente novamente.");
	                    continue;
	                }
	                break;
	            } catch (NumberFormatException e) {
	                System.out.println("Entrada inválida! Digite um número válido.");
	            }
	        }
	        return custo;
	    }
	    
	    public void exibirInformacoes(Produto produto) {
	        System.out.println("\nInformações do Produto:");
	        System.out.println("Produto: " + produto.getNome());
	        System.out.println("Origem: " + produto.getOrigem().substring(0, 1).toUpperCase() + produto.getOrigem().substring(1));
	        System.out.printf("Custo de Produção: R$%\n", produto.getCustoProducao());
	        System.out.printf("Preço de Venda: R$ %\n", produto.getPrecoVenda());
	    }
	    
	    public void fecharScanner() {
	        scanner.close();
	    }
}
