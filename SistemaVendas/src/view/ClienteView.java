package view;

import java.io.Serializable;
import java.util.Scanner;
import model.Cliente;

public class ClienteView implements Serializable {
    private static final long serialVersionUID = 1L;
		private Scanner scanner = new Scanner (System.in);
		
		public Cliente solicitarDadosCliente() {
			System.out.println("Nome: ");
			String nome = scanner.nextLine();
			
			System.out.println("Telefone: ");
			String telefone = scanner.nextLine();
			
			System.out.println("CPF: ");
			String cpf = scanner.nextLine();
			
			return new Cliente (nome, telefone, cpf);
		}
		
		public void exibirCliente (Cliente cliente) {
			System.out.println("\n--- Cliente Cadastrado ---");
			System.out.println("Nome: " + cliente.getNome());
			System.out.println("Telefone: " + cliente.getTelefone());
			System.out.println("CPF: " + cliente.getCpf());
		}
	}