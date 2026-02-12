package util;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ArquivoUtil {

    // carregamento dos dados no arquivo
    public static <T> List<T> carregarDados(String nomeArquivo) {
        List<T> dados = null;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nomeArquivo))) {
            dados = (List<T>) ois.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("Arquivo não encontrado: " + nomeArquivo);
            dados = new ArrayList<>(); // mostra uma lista vazia se não achar o arquivo
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Erro ao carregar dados: " + e.getMessage());
            dados = new ArrayList<>(); // mostra uma lista vazia se der erro
        }
        return dados;
    }

    // salva os dados no arquivo
    public static <T> void salvarDados(List<T> dados, String nomeArquivo) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nomeArquivo))) {
            oos.writeObject(dados);
        } catch (IOException e) {
            System.out.println("Erro ao salvar dados: " + e.getMessage());
        }
    }
}
