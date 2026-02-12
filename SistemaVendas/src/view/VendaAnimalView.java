package view;

import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Scanner;
import model.Cliente;
import model.Produto;
import model.VendaAnimal;

public class VendaAnimalView implements Serializable {
    private static final long serialVersionUID = 1L;
    private Scanner scanner = new Scanner(System.in);

    // solicitação dos dados
    public VendaAnimal solicitarVendaAnimal(Cliente cliente, Produto produto) {
        double preco = solicitarPrecoProduto();
        Calendar dataHorario = solicitarDataHoraVenda();

        // instância da venda
        VendaAnimal vendaAnimal = new VendaAnimal(cliente, preco, dataHorario, produto);

        // exibição da venda
        exibirVenda(vendaAnimal);

        return vendaAnimal;
    }

    // exibição dos dados de uma venda animal
    public void exibirVenda(VendaAnimal vendaAnimal) {
        System.out.println("\n--- Venda de Animal Registrada ---");
        System.out.println("Cliente: " + vendaAnimal.getCliente().getNome());
        System.out.println("Produto: " + vendaAnimal.getProduto().getNome());
        System.out.println("Preço Original: R$ " + vendaAnimal.getPreco());
        System.out.println("Preço Final (com 20% de acréscimo): R$ " + vendaAnimal.calcularValorFinal());
        System.out.println("Data da Venda: " + vendaAnimal.getDataHorario().getTime());
    }

    // solicitação do preço de origem animal
    private double solicitarPrecoProduto() {
        double preco = -1;
        while (preco <= 0) {
            System.out.print("Preço do Animal (deve ser maior que zero): ");
            if (scanner.hasNextDouble()) {
                preco = scanner.nextDouble();
            } else {
                System.out.println("Preço inválido. Por favor, insira um número.");
                scanner.next();
            }
        }
        scanner.nextLine();
        return preco;
    }

    // solicitação de data e hora
    private Calendar solicitarDataHoraVenda() {
        Calendar dataHorario = Calendar.getInstance();
        while (true) {
            try {
                System.out.println("Data e Hora da Venda (YYYY-MM-DD HH:MM): ");
                String dataHora = scanner.nextLine();
                // formatação da data para calendar
                SimpleDateFormat formatoData = new SimpleDateFormat("yyyy-MM-dd HH:mm");
                Date dataConvertida = formatoData.parse(dataHora);
                dataHorario.setTime(dataConvertida);
                break;
            } catch (ParseException e) {
                System.out.println("Formato inválido! Tente novamente (YYYY-MM-DD HH:MM).");
            }
        }
        return dataHorario;
    }
}
