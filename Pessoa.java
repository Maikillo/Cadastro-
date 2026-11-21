public class Pessoa {
    private String nome;
    private int idade;
    private String cpf;

    public Pessoa() { this.nome = ""; this.cpf = ""; }
    public Pessoa(String nome, int idade, String cpf) { alterarPessoa(nome, idade, cpf); }

    public void alterarPessoa(String nome, int idade, String cpf) {
        if (nome == null || nome.trim().isEmpty()) throw new IllegalArgumentException("Informe o nome.");
        if (idade < 0 || idade > 130) throw new IllegalArgumentException("Idade deve estar entre 0 e 130.");
        if (cpf == null || !cpf.matches("\\d{11}")) throw new IllegalArgumentException("CPF deve conter 11 dígitos.");
        this.nome = nome.trim(); this.idade = idade; this.cpf = cpf;
    }
    public String getCpf() { return cpf; }
    public void exibirPessoa() { System.out.printf("|%-20s | %3d | %11s |%n", nome, idade, cpf); }
}

