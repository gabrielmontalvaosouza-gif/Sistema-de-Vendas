package view;

import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Scanner;
import model.Cliente;
import model.Produto;
import model.VendaVegetal;

public class VendaVegetalView implements Serializable {
    private static final long serialVersionUID = 1L;
    private Scanner scanner = new Scanner(System.in);
    private SimpleDateFormat formatoData = new SimpleDateFormat("yyyy-MM-dd HH:mm");

    // solicitação dos dados de uma venda vegetal
    public VendaVegetal solicitarVendaVegetal(Cliente cliente, Produto produto) {
        double preco = solicitarPrecoProduto();
        Calendar dataHorario = solicitarDataHoraVenda();

        // instancia a venda 
        VendaVegetal vendaVegetal = new VendaVegetal(cliente, preco, dataHorario, produto);

        // exibição da venda
        exibirVenda(vendaVegetal);

        return vendaVegetal;
    }

    // exibição dos dados da venda
    public void exibirVenda(VendaVegetal vendaVegetal) {
        System.out.println("\n--- Venda de Vegetal Registrada ---");
        System.out.println("Cliente: " + vendaVegetal.getCliente().getNome());
        System.out.println("Produto: " + vendaVegetal.getProduto().getNome());
        System.out.println("Preço Original: R$ " + vendaVegetal.getPreco());
        System.out.println("Preço Final (sem acréscimos): R$ " + vendaVegetal.calcularValorFinal());
        System.out.println("Data da Venda: " + formatoData.format(vendaVegetal.getDataHorario().getTime()));
    }

    // solicitação do preço do produto
    private double solicitarPrecoProduto() {
        double preco = -1;
        while (preco <= 0) {
            System.out.print("Preço do Vegetal (deve ser maior que zero): ");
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
                // formatação da data pra calendar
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
