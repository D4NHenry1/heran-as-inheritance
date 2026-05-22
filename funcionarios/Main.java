package funcionarios;

public class Main {
    public static void main(String[] args) {

        Gerente gerente = new Gerente("Carlos", "111.111.111-11", 8000, 2500);

        Desenvolvedor dev = new Desenvolvedor(
                "Ana",
                "222.222.222-22",
                6000,
                "Java"
        );

        Estagiario estagiario = new Estagiario(
                "Pedro",
                "333.333.333-33",
                120,
                15
        );

        System.out.println("--- GERENTE ---");
        gerente.exibirDados();

        System.out.println("--- DESENVOLVEDOR ---");
        dev.exibirDados();

        System.out.println("--- ESTAGIÁRIO ---");
        estagiario.exibirDados();
    }
}