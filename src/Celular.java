public class Celular {
    private String marca;
    private String modelo;
    private int bateria;

    public Celular(String marca, String modelo, int bateria) {
        this.marca = marca;
        this.modelo = modelo;
        this.bateria = bateria;
    }

    public void ligar() {
        System.out.println("Ligando o celular " + modelo);
    }

    public void tirarFoto() {
        System.out.println("Foto tirada com o celular " + modelo);
    }

    public void enviarMensagem(String msg) {
        System.out.println("Mensagem enviada: " + msg);
    }

    public void reproduzirMusica(String musica) {
        System.out.println("Reproduzindo: " + musica);
    }
}