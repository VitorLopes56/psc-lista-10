public class Livro {
    private String titulo;
    private String autor;
    private int paginas;

    public Livro(String titulo, String autor, int paginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.paginas = paginas;
    }

    public void ler() {
        System.out.println("Lendo o livro: " + titulo);
    }

    public void contarHistoria() {
        System.out.println("O livro está contando uma história fascinante!");
    }

    public void ensinar() {
        System.out.println("Este livro ensina novos conceitos!");
    }
}