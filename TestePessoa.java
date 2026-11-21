import java.util.Scanner;

public class TestePessoa {
    public static void main(String[] args) {
        try (Scanner entrada = new Scanner(System.in)) {
            for (int i = 1; i <= 2; i++) {
                System.out.println("Dados da pessoa " + i + " (use dados fictícios):");
                while (true) {
                    try {
                        System.out.print("Nome: "); if (!entrada.hasNextLine()) return;
                        String nome = entrada.nextLine();
                        System.out.print("Idade: "); if (!entrada.hasNextLine()) return;
                        int idade = Integer.parseInt(entrada.nextLine());
                        System.out.print("CPF (11 dígitos): "); if (!entrada.hasNextLine()) return;
                        String cpf = entrada.nextLine().replaceAll("[.\\-\\s]", "");
                        new Pessoa(nome, idade, cpf).exibirPessoa();
                        break;
                    } catch (IllegalArgumentException e) { System.out.println("Dados inválidos: " + e.getMessage()); }
                }
            }
        }
    }
}

