package Atividade_poo_java;

public class Main {
    public static void main(String[] args) {

        Carro c = new Carro();
        c.marca = "Fiat";
        c.modelo = "Uno";
        c.velocidade = 0.0;
        c.acelerar();
        c.acelerar();
        c.exibirDados();

        Lampada l = new Lampada();
        l.comodo = "Cozinha";
        l.estaLigada = false;
        l.observar();
        l.ligar();
        l.observar();

        ContaBancaria conta = new ContaBancaria();
        conta.titular = "Carlos";
        conta.saldo = 100.0;
        conta.depositar(50.0);
        conta.sacar(30.0);
        conta.consultarSaldo();

        Retangulo r = new Retangulo();
        r.base = 5.0;
        r.altura = 3.0;
        System.out.println("Área: " + r.calcularArea());
        System.out.println("Perímetro: " + r.calcularPerimetro());

        Aluno a = new Aluno();
        a.nome = "Maria";
        a.nota1 = 7.5;
        a.nota2 = 8.0;
        a.verificarSituacao();
    }
}
