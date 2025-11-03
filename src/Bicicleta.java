public class Bicicleta {
    private String cor;
    private String tipoFreio;
    private int aro;

    public Bicicleta(String cor, String tipoFreio, int aro) {
        this.cor = cor;
        this.tipoFreio = tipoFreio;
        this.aro = aro;
    }

    public void pedalar() {
        System.out.println("Pedalando a bicicleta " + cor);
    }

    public void frear() {
        System.out.println("Freando a bicicleta.");
    }
}