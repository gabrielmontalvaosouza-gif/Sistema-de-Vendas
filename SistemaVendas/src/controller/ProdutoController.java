package controller;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

import model.Produto;

public class ProdutoController implements Serializable {
    private static final long serialVersionUID = 1L;
    public Produto criarProduto(String nome, String origem, double custoProducao) {
        return new Produto(nome, origem, custoProducao);
    }

    public void exibirInformacoes(Produto produto) {
        System.out.println("Produto: " + produto.getNome());
        System.out.println("Origem: " + produto.getOrigem().substring(0, 1).toUpperCase() + produto.getOrigem().substring(1));
        System.out.printf("Custo de Produção: R$ %.2f\n", produto.getCustoProducao());
        System.out.printf("Preço de Venda: R$ %.2f\n", produto.getPrecoVenda());
    }
    
    public void salvarProduto(Produto produto, String caminhoArquivo) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(caminhoArquivo))) {
            out.writeObject(produto);
            System.out.println("Produto salvo com sucesso.");
        } catch (IOException e) {
            System.err.println("Erro ao salvar o produto: " + e.getMessage());
        }
    }
    
    public Produto carregarProduto(String caminhoArquivo) {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(caminhoArquivo))) {
            return (Produto) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erro ao carregar o produto: " + e.getMessage());
            return null;
        }
    }
}
