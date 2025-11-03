public class Main {
    public static void main(String[] args) {
        Pessoa p = new Pessoa("Vitor", 21, "123.456.789-00", "vitor@email.com");
        Carro c = new Carro("Civic", "Preto", "ABC-1234", 2022);
        Animal a = new Animal("Cachorro", 3, 10.5);

        p.falar("Olá, mundo!");
        c.ligar();
        a.emitirSom();

        Computador comp = new Computador("Intel i7", 16, 512);
        comp.executarPrograma("Eclipse IDE");

        Celular cel = new Celular("Samsung", "Galaxy S24", 100);
        cel.tirarFoto();

        Livro livro = new Livro("O Programador", "Ada Lovelace", 300);
        livro.ler();

        Televisao tv = new Televisao("LG", 55);
        tv.ligar();

        Relogio r = new Relogio("Digital", "Casio");
        r.despertar();

        Bicicleta b = new Bicicleta("Vermelha", "Disco", 29);
        b.pedalar();

        Geladeira g = new Geladeira("Brastemp", 400);
        g.congelar();
    }
}