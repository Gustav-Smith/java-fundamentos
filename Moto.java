// Classe filha — herda tudo do Veiculo e adiciona o que é específico
public class Moto extends Veiculo {

    private boolean empinando;

    public Moto(String marca) {
        super(marca); // chama o construtor do pai
    }

    public void acelerar(int quantidade) {
        if (!ligado) {
            System.out.println("Ligue primeiro!");
            return;
        }
        velocidadeAtual += quantidade;
        System.out.println(marca + " acelerando: " + velocidadeAtual + " km/h");
    }

    public void empinar() {
        if (velocidadeAtual > 40) {
            empinando = true;
            System.out.println(marca + " empinando! 🏍️");
        } else {
            System.out.println("Precisa de mais velocidade para empinar!");
        }
    }
}