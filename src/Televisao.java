public class Televisao {
    private String marca;
    private int tamanho;

    public Televisao(String marca, int tamanho) {
        this.marca = marca;
        this.tamanho = tamanho;
    }

    public void ligar() {
        System.out.println("TV " + marca + " de " + tamanho + " polegadas ligada.");
    }

    public void mostrarImagem() {
        System.out.println("Exibindo imagem na tela.");
    }

    public void aumentarVolume() {
        System.out.println("Volume aumentado.");
    }
}