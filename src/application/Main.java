// identificação do pacote
package application;

import java.time.LocalDateTime;
import java.util.Scanner;
import java.util.UUID;

import entities.Cliente;

/*
 * declaracao da classe como publica
 */
public class Main {

	public static void main(String[] args) {

		System.out.println("\n Sistema para Cadastro de clientes/;\n"); 
		
		var scanner = new Scanner(System.in);
		
		var cliente = new Cliente();
		
		cliente.id  = UUID.randomUUID();
		
		System.out.print("Informe o CPF: ");
		cliente.cpf = scanner.nextLine();
		
		System.out.print("Informe o nome: ");
		cliente.nome = scanner.nextLine();
		
		System.out.print("Informe o email: ");
		cliente.email = scanner.nextLine();
		
		System.out.print("Informe o telefone: ");
		cliente.telefone = scanner.nextLine();
		
		cliente.dataHoraCadastro = LocalDateTime.now();
		
		cliente.imprimirDados();
		
		System.out.print("\nDeseja salvar em arquivo? (S/N): ");
		var opcao = scanner.nextLine();
		
		if(opcao.equalsIgnoreCase("S")) {
			cliente.salvarEmArquivo();
		}
			
		else {
			System.out.println("\nNenhum dado foi salvo.");
		}
		
		scanner.close();

	}

}
