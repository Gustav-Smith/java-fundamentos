// Outra classe filha — mesma herança, comportamento diferente
public class Caminhao extends Veiculo {

    private int cargaAtual;
    private int capacidadeMaxima;

    public Caminhao(String marca, int capacidadeMaxima) {
        super(marca);
        this.capacidadeMaxima = capacidadeMaxima;
    }

    public void acelerar(int quantidade) {
        if (!ligado) {
            System.out.println("Ligue primeiro!");
            return;
        }
        int limite = cargaAtual > 0 ? 80 : 120; // carregado vai mais devagar
        velocidadeAtual = Math.min(velocidadeAtual + quantidade, limite);
        System.out.println(marca + " acelerando: " + velocidadeAtual + " km/h (limite: " + limite + ")");
    }

    public void carregar(int toneladas) {
        if (cargaAtual + toneladas > capacidadeMaxima) {
            System.out.println("Carga excede o limite de " + capacidadeMaxima + "t!");
            return;
        }
        cargaAtual += toneladas;
        System.out.println("Carregado: " + cargaAtual + "t / " + capacidadeMaxima + "t");
    }
}