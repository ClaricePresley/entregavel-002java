public class Pessoa {

    String nome;
    int idade;
    String cidade;

    public Pessoa(String nome, int idade, String cidade) {
        this.nome = nome;
        this.idade = idade;
        this.cidade = cidade;
    }

    public void exibirDados() {
        System.out.println("Nome: " + this.nome + " | Idade: " + this.idade + " | Cidade: " + this.cidade);
    }
}
