package academy.devdojo.maratonajava.javacore.Bintroducaometodos.dominio;

public class Estudante {
    public String nome = "Zoro";
    public int idade;
    public char sexo;

    // para referenciar algo que está dentro do proprio objeto usar o this(este/esse)
    public void imprime() {
        System.out.println(this.nome);
        System.out.println(this.idade);
        System.out.println(this.sexo);
    }
}
