public class Main {
    public static void main(String[] args) {

        Moto moto = new Moto("Honda CB500");
        moto.ligar();
        moto.acelerar(30);
        moto.empinar();
        moto.acelerar(20);
        moto.empinar();
        moto.exibirStatus();

        System.out.println();

        Caminhao caminhao = new Caminhao("Volvo FH", 30);
        caminhao.ligar();
        caminhao.carregar(15);
        caminhao.acelerar(100);
        caminhao.exibirStatus();
    }
}
