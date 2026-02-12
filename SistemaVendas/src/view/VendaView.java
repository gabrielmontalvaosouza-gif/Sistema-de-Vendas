package view;

import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Scanner;
import model.Cliente;
import model.Produto;
import model.Venda;
import model.VendaAnimal;
import model.VendaVegetal;

public class VendaView implements Serializable {
    private static final long serialVersionUID = 1L;
    private Scanner scanner = new Scanner(System.in);
    private SimpleDateFormat formatoData = new SimpleDateFormat("yyyy-MM-dd HH:mm");

   public Venda solicitarDadosVenda(Cliente cliente, Produto produto) {
        System.out.println("Preço do Produto: ");
        double preco = scanner.nextDouble();
        scanner.nextLine();

        Calendar dataHorario = Calendar.getInstance();
        while (true) {
            try {
                System.out.println("Data e Hora da Venda (YYYY-MM-DD HH:MM): ");
                String dataHora = scanner.nextLine();
                Date dataConvertida = formatoData.parse(dataHora);
                dataHorario.setTime(dataConvertida);
                break;
            } catch (ParseException e) {
                System.out.println("Formato inválido! Tente novamente (YYYY-MM-DD HH:MM).");
            }
        }

        System.out.println("O produto é um animal? (S/N)");
        String tipo = scanner.nextLine();

        if (tipo.equalsIgnoreCase("S")) {
            return new VendaAnimal(cliente, preco, dataHorario, produto);
        } else {
            return new VendaVegetal(cliente, preco, dataHorario, produto);
        }
    }

    public void exibirVenda(Venda venda) {
        System.out.println("\n--- Venda Registrada ---");
        System.out.println("Cliente: " + venda.getCliente().getNome());
        System.out.println("Produto: " + venda.getProduto().getNome());
        System.out.println("Preço Original: R$ " + venda.getPreco());
        System.out.println("Preço Final: R$ " + venda.calcularValorFinal());
        System.out.println("Data da Venda: " + formatoData.format(venda.getDataHorario().getTime()));
    }
}
