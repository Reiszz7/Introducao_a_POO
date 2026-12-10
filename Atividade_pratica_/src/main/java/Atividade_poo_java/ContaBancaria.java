package Atividade_poo_java;

public class ContaBancaria {
    public String titular;
    public double saldo;

    public void depositar(double valor) {
        this.saldo += valor;
    }

    public void sacar(double valor) {
        this.saldo -= valor;
    }

    public void consultarSaldo() {
        System.out.println("Titular: " + titular + " | Saldo: " + saldo);
    }
}
