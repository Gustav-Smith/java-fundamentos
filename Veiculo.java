// Classe pai — comportamento comum a todos os veículos
public class Veiculo {

    protected String marca;
    protected int velocidadeAtual;
    protected boolean ligado;

    public Veiculo(String marca) {
        this.marca = marca;
    }

    public void ligar() {
        ligado = true;
        System.out.println(marca + " ligado!");
    }

    public void frear() {
        velocidadeAtual = 0;
        System.out.println(marca + " parado.");
    }

    public void exibirStatus() {
        System.out.println(marca + " | Velocidade: " + velocidadeAtual + " km/h | Ligado: " + ligado);
    }
}