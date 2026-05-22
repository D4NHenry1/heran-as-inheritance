package contasBancarias;

public class Main {
    public static void main(String[] args) {

        ContaCorrente cc = new ContaCorrente(
                "João",
                "12345-6",
                1000,
                25
        );

        ContaPoupanca cp = new ContaPoupanca(
                "Maria",
                "98765-4",
                2000,
                1.5
        );

        ContaSalario cs = new ContaSalario(
                "Carlos",
                "45678-9",
                500,
                "Empresa XYZ"
        );

        cc.depositar(500);
        cc.descontarTaxa();

        cp.aplicarRendimento();

        cs.receberSalario(3000);
        cs.sacar(1000);

        System.out.println(" --- CONTA CORRENTE ---");
        cc.exibirDados();

        System.out.println(" --- CONTA POUPANÇA ---");
        cp.exibirDados();

        System.out.println(" --- CONTA SALÁRIO ---");
        cs.exibirDados();
    }
}