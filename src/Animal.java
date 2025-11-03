public class Animal {
    private String especie;
    private int idade;
    private double peso;

    public Animal(String especie, int idade, double peso) {
        this.especie = especie;
        this.idade = idade;
        this.peso = peso;
    }

    public void comer() {
        System.out.println(especie + " está comendo.");
    }

    public void dormir() {
        System.out.println(especie + " está dormindo.");
    }

    public void correr() {
        System.out.println(especie + " está correndo!");
    }

    public void emitirSom() {
        System.out.println(especie + " emitiu um som!");
    }
}