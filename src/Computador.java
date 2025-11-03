public class Computador {
    private String processador;
    private int memoriaRam;
    private int armazenamento;

    public Computador(String processador, int memoriaRam, int armazenamento) {
        this.processador = processador;
        this.memoriaRam = memoriaRam;
        this.armazenamento = armazenamento;
    }

    public void ligar() {
        System.out.println("Computador ligado.");
    }

    public void executarPrograma(String nome) {
        System.out.println("Executando o programa: " + nome);
    }

    public void salvarArquivo(String nome) {
        System.out.println("Arquivo " + nome + " salvo com sucesso.");
    }

    public void desligar() {
        System.out.println("Computador desligado.");
    }
}