package entities;

import java.io.FileWriter;
import java.time.LocalDateTime;
import java.util.UUID;

public class Cliente {
	public UUID id;
	public String nome;
	public String email;
	public String cpf;
	public String telefone;
	public LocalDateTime dataHoraCadastro;

	public void imprimirDados() {

		System.out.println("\nDados do cliente:");
		System.out.println("\tId: " + id);
		System.out.println("\tNome: " + nome);
		System.out.println("\tEmail: " + email);
		System.out.println("\tCPF: " + cpf);
		System.out.println("\tTelefone: " + telefone);
		System.out.println("\tData e hora: " + dataHoraCadastro);
		

	}
	
	public void salvarEmArquivo() {
		try {
			
			var fileWriter = new FileWriter("clientes.txt", true);
			
			fileWriter.write(id + "\n");
			fileWriter.write(nome + "\n");
			fileWriter.write(email + "\n");
			fileWriter.write(cpf + "\n");
			fileWriter.write(telefone + "\n");
			fileWriter.write(dataHoraCadastro + "\n\n");
			
			fileWriter.close();
			
			System.out.println("\nDados gravados com sucesso!");
			
		}
		catch(Exception e) {
			System.out.println("\nFalha ao gravar!");
			
			
		}
	}

}
