public class Geladeira {
    private String marca;
    private int capacidade;

    public Geladeira(String marca, int capacidade) {
        this.marca = marca;
        this.capacidade = capacidade;
    }

    public void resfriar() {
        System.out.println("Geladeira " + marca + " está resfriando alimentos.");
    }

    public void congelar() {
        System.out.println("Congelando alimentos...");
    }
}