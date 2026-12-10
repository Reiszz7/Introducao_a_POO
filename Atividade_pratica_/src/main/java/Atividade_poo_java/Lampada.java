package Atividade_poo_java;

public class Lampada {
    public String comodo;
    public boolean estaLigada;

    public void ligar() {
        this.estaLigada = true;
    }

    public void desligar() {
        this.estaLigada = false;
    }

    public void observar() {
        if (estaLigada) {
            System.out.println("A lâmpada do comodo " + comodo + " está LIGADA");
        } else {
            System.out.println("A lâmpada do comodo " + comodo + " está DESLIGADA");
        }
    }
}
