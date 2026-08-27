public class Main {

    public static void main(String[] args) {

        System.out.println("===== EXERCÍCIO 1 - PESSOA =====");

        Pessoa pessoa1 = new Pessoa("Clarice", 21, "São Luís");
        Pessoa pessoa2 = new Pessoa("Bruno", 35, "Teresina");
        Pessoa pessoa3 = new Pessoa("Tatiana", 22, "Fortaleza");

        pessoa1.exibirDados();
        pessoa2.exibirDados();
        pessoa3.exibirDados();

        if (pessoa1.idade >= pessoa2.idade && pessoa1.idade >= pessoa3.idade) {
            System.out.println("A pessoa mais velha é: " + pessoa1.nome + " (" + pessoa1.idade + " anos)");
        } else if (pessoa2.idade >= pessoa1.idade && pessoa2.idade >= pessoa3.idade) {
            System.out.println("A pessoa mais velha é: " + pessoa2.nome + " (" + pessoa2.idade + " anos)");
        } else {
            System.out.println("A pessoa mais velha é: " + pessoa3.nome + " (" + pessoa3.idade + " anos)");
        }

        System.out.println();
        System.out.println("===== EXERCÍCIO 2 - CARRO =====");

        Carro carro1 = new Carro("Civic", 2020, "Prata");
        Carro carro2 = new Carro("Onix", 2022, "Branco");

        carro1.ano = 2023;

        System.out.println("Dados após a alteração:");
        carro1.exibirDados();
        carro2.exibirDados();

    }
}
