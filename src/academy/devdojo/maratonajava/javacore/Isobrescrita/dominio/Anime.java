package academy.devdojo.maratonajava.javacore.Isobrescrita.dominio;

public class Anime {
    private String nome;

    // na sobreescrita o nome da função precisa ser o mesmo os parametros tambem precisa ser o mesmo e o tipo de retorno precisa ser a classe ou a subclasse
    //o modificador de acesso não pode ser mais restritivo do que o da classe pai
    @Override
    public String toString() {
        return "Anime{" +
                "nome='" + nome + '\'' +
                '}';
    }

    public Anime(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
