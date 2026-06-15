package academy.devdojo.maratonajava.javacore.Eblocosinicializacao.dominio;

public class Anime {
    public String nome;
    private int[] episodios;

    // Ordem exec classe
    // 1 - Alocado espaço em memória pro objeto
    // 2- cada atributo de classe é criado e inicializado com valores default ou o que for passado
    // 3 - O bloco de inicialização é executado
    // 4 - Construtor é executado


    // bloco de inicialização(instancia) é executado antes do construtor, sempre que a classe é instanciada ele é chamado
    {
        System.out.println("Dentro do bloco de inicialização");
        episodios = new int[100];

        for (int i = 0; i < episodios.length; i++) {
            episodios[i] = i+1;
        }
    }

    public Anime(String nome) {
        this.nome = nome;
    }

    public Anime() {
        for(int episodio: this.episodios) {
            System.out.print(episodio + " ");
        }
        System.out.println();
    }

    public String getNome() {
        return nome;
    }

    public int[] getEpisodios() {
        return episodios;
    }
}
