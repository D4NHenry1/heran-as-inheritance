package veiculos;

public class Main {
    public static void main(String[] args) {

        Carro carro = new Carro("Toyota", "Corolla", 2022, 4);
        Moto moto = new Moto("Honda", "CG 160", 2021, true);
        Caminhao caminhao = new Caminhao("Volvo", "FH", 2020, 25.5);

        carro.acelerar(60);
        carro.frear(20);

        moto.acelerar(80);

        caminhao.acelerar(50);
        caminhao.frear(10);

        System.out.println("--- CARRO ---");
        carro.exibirDados();

        System.out.println(" --- MOTO ---");
        moto.exibirDados();

        System.out.println(" --- CAMINHÃO --- ");
        caminhao.exibirDados();
    }
}