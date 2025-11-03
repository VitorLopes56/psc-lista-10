public class Relogio {
    private String tipo;
    private String marca;

    public Relogio(String tipo, String marca) {
        this.tipo = tipo;
        this.marca = marca;
    }

    public void marcarHora() {
        System.out.println("Marcando hora corretamente.");
    }

    public void despertar() {
        System.out.println("O alarme do relógio tocou!");
    }
}