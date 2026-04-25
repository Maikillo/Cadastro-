
public class Pessoa {
	private String nome;
	private int idade;
	private int cpf;
	
	public Pessoa() {
		this.nome = "";
		this.idade = 0;
		this.cpf = 0;
	}
	
	public Pessoa(String nome, int idade, int cpf) {
		this.nome = nome;
		this.idade = idade;
		this.cpf = cpf;
		
	}
	
	public void alterarPessoa(String nome, int idade, int cpf) {
		this.nome = nome;
		this.idade = idade;
		this.cpf = cpf;
	}
	
	public void exibirPessoa() {
		System.out.printf("|%-15s | %-5d | %-11d |%n", nome, idade, cpf);
    }
}
