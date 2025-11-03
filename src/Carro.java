public class Carro {
    private String modelo;
    private String cor;
    private String placa;
    private int ano;

    public Carro(String modelo, String cor, String placa, int ano) {
        this.modelo = modelo;
        this.cor = cor;
        this.placa = placa;
        this.ano = ano;
    }

    public void ligar() {
        System.out.println(modelo + " está ligado.");
    }

    public void acelerar() {
        System.out.println(modelo + " está acelerando!");
    }

    public void frear() {
        System.out.println(modelo + " está freando.");
    }

    public void desligar() {
        System.out.println(modelo + " foi desligado.");
    }
}