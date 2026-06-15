package academy.devdojo.maratonajava.javacore.Fmodificadorestatico.dominio;

public class Anime {
    public String nome;
    // Agora episodios pertence a classe anime, então mesmo que teve-se varias instancias de anime o valor para todos vai ser um só
    private static int[] episodios;

    // Ordem exec classe
    // 0 - Bloco de inicialização estático é executado quando a JVM carrega a classe
    // 1 - Alocado espaço em memória pro objeto
    // 2- cada atributo de classe é criado e inicializado com valores default ou o que for passado
    // 3 - O bloco de inicialização é executado
    // 4 - Construtor é executado


    // O bloco de inicialização static será exeutado apenas uma vez, ao contrario da inicalização por instancia que é exec a cada instancia criada
    static {
        System.out.println("Dentro do bloco de inicialização estático 1");
        episodios = new int[100];

        for (int i = 0; i < episodios.length; i++) {
            episodios[i] = i+1;
        }
    }

    // se tiver mais de um bloco estático, será executado na ordem passada no código
    static {
        System.out.println("Dentro do bloco de inicialização estático 2");
    }

    static {
        System.out.println("Dentro do bloco de inicialização estático 3");
    }
    {
        System.out.println("Dentro do bloco de inicialização não estático");
    }

    public Anime(String nome) {
        this.nome = nome;
    }

    public Anime() {
        for(int episodio: Anime.episodios) {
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
