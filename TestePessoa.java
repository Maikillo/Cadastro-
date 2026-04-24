import java.util.Scanner;

public class TestePessoa {

	public static void main(String[] args) {
		
		Scanner exibir = new Scanner(System.in);
		
		 System.out.println("+-----------------+-------+--------------+");
	     System.out.println("|   Nome      |  Idade      |  CPF       |");
	     System.out.println("+-----------------+-------+--------------+\n\n");
		
		System.out.println("|   Digite os dados da primeira pessoa   |");
		System.out.println("+-----------------+-------+--------------+");
		System.out.print("|   Nome: ");
		String nome1 = exibir.nextLine();
		System.out.println("+-----------------+-------+--------------+");
		System.out.print("|   Idade: ");
		int idade1 = exibir.nextInt();
		System.out.println("+-----------------+-------+--------------+");
		System.out.print("|   Cpf: ");
		int cpf1 = exibir.nextInt();
		exibir.nextLine();
		
		System.out.println("\n\n+-----------------+-------+--------------+");
		Pessoa pessoa1 = new Pessoa(nome1, idade1 , cpf1);
		pessoa1.exibirPessoa();
		System.out.println("+-----------------+-------+--------------+\n\n");
		
		Pessoa pessoa2 = new Pessoa();

		System.out.println("|   Digite os dados da primeira pessoa   |");
		System.out.println("+-----------------+-------+--------------+");
		System.out.print("|   Nome: ");
		String nome2 = exibir.nextLine();
		
		System.out.println("+-----------------+-------+--------------+");
		System.out.print("|   Idade: ");
		int idade2 = exibir.nextInt();
		
		System.out.println("+-----------------+-------+--------------+");
		System.out.print("|   Cpf: ");
		int cpf2 = exibir.nextInt();
		
		System.out.println("\n\n+-----------------+-------+--------------+");
		pessoa2.alterarPessoa(nome2, idade2 , cpf2);
		pessoa2.exibirPessoa();
		System.out.println("+-----------------+-------+--------------+");
		
		exibir.close();
		}
}
