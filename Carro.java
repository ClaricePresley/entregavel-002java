public class Carro {

    String modelo;
    int ano;
    String cor;

    public Carro(String modelo, int ano, String cor) {
        this.modelo = modelo;
        this.ano = ano;
        this.cor = cor;
    }

    public void exibirDados() {
        System.out.println("Modelo: " + this.modelo + " | Ano: " + this.ano + " | Cor: " + this.cor);
    }
}
