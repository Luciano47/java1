/**
 * ContaBancaria — conta bancária simples em Java.
 *
 * Permite depositar, sacar e consultar o saldo. Saque maior que o
 * saldo é negado, assim como valores negativos ou zero.
 */
public class ContaBancaria {

    private final String titular;
    private double saldo;

    public ContaBancaria(String titular, double saldoInicial) {
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    public boolean depositar(double valor) {
        if (valor <= 0) {
            System.out.printf("Depósito de R$ %.2f negado: valor inválido.%n", valor);
            return false;
        }
        saldo += valor;
        System.out.printf("Depósito de R$ %.2f realizado. Saldo: R$ %.2f%n", valor, saldo);
        return true;
    }

    public boolean sacar(double valor) {
        if (valor <= 0) {
            System.out.printf("Saque de R$ %.2f negado: valor inválido.%n", valor);
            return false;
        }
        if (valor > saldo) {
            System.out.printf("Saque de R$ %.2f NEGADO: saldo insuficiente (R$ %.2f).%n", valor, saldo);
            return false;
        }
        saldo -= valor;
        System.out.printf("Saque de R$ %.2f realizado. Saldo: R$ %.2f%n", valor, saldo);
        return true;
    }

    public double getSaldo() {
        return saldo;
    }

    public static void main(String[] args) {
        System.out.println("=== Conta Bancária ===");
        ContaBancaria conta = new ContaBancaria("Luciano", 500.00);
        System.out.printf("Titular: %s | Saldo inicial: R$ %.2f%n", conta.titular, conta.getSaldo());

        conta.depositar(250.00);   // saldo 750
        conta.sacar(100.00);       // saldo 650
        boolean saqueNegado = !conta.sacar(1000.00); // maior que o saldo: negado
        conta.depositar(-50.00);   // valor inválido: negado

        System.out.printf("Saldo final: R$ %.2f%n", conta.getSaldo());
        boolean ok = saqueNegado && Math.abs(conta.getSaldo() - 650.00) < 0.001;
        System.out.println(ok ? "Teste: OK ✅" : "Teste: FALHOU ❌");
        if (!ok) {
            System.exit(1);
        }
    }
}
