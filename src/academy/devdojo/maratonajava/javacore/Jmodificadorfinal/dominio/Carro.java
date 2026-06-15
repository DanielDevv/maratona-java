package academy.devdojo.maratonajava.javacore.Jmodificadorfinal.dominio;

public class Carro { //final na classe não pode ser estendida, ou seja, não pode ter subclasses
    private String nome;
    public static final double VELOCIDADE_LIMITE = 250; //final = constante, não pode ser alterada, nem se for publica
    public final Comprador COMPRADOR = new Comprador(); //final = constante, não pode ser alterada, mas o objeto pode ser modificado
    // a referencia do objeto comprador não pode ser alterada

    // É possivel inicializar a variavel final no bloco de inicialização ou no construtor
//    static {
//        VELOCIDADE_LIMITE = 250;
//    }

    public final void imprime() { //final no metodo não pode ser sobrescrito, ou seja, não pode ter override
        System.out.println(this.nome);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
