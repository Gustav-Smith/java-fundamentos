public class Carro {
    // private = só essa classe pode acessar diretamento
    private String marca;
    private String cor;
    private int velocidadeAtual;
    private boolean ligado;

    // construtor - define como criar um Carro
    public Carro(String marca, String cor) {
        this.marca = marca;
        this.cor = cor;
        this.velocidadeAtual = 0;
        this.ligado = false;
    }

    // Getters - permite LER os atributos
    public String getMarca() {
        return marca;
    }

    public String getCor() {
        return cor;
    }

    public int getVelocidadeAtual() {
        return velocidadeAtual;
    }

    public boolean isLigado() {
        return ligado;
    }

    // Métodos com regras de negócio
    public void ligar() {
        ligado = true;
        System.out.println(marca + " ligado.");
    }

    public void acelerar(int quantidade) {
        if (!ligado) {
            System.out.println("Ligue o carro primeiro!");
            return;
        }
        if (quantidade <= 0) {
            System.out.println("Quandotidade inválida!");
            return;
        }
        velocidadeAtual += quantidade;
        System.out.println("Velocidade: " + velocidadeAtual + " km/h");
    }

    public void frear() {
        velocidadeAtual = 0;
        System.out.println("Parado.");
    }

    public void exibirStatus() {
        System.out.println("--- Status do " + marca + " ---");
        System.out.println("Cor: " + cor);
        System.out.println("Ligado: " + ligado);
        System.out.println("Velocidade : " + velocidadeAtual + " km/h");
    }

    public static void main(String[] args) {
        // Agora usa o contrutoir --- orbigado a passar marca e cor
        Carro carro1 = new Carro("Toyota", "Vermelho");
        Carro carro2 = new Carro("Honda", "Azul");

        carro1.ligar();
        carro1.acelerar(-10); // testa validação
        carro1.acelerar(60);
        carro1.exibirStatus();

        System.out.println();

        carro2.exibirStatus(); // carro2 nunca foi ligado
    }

}
