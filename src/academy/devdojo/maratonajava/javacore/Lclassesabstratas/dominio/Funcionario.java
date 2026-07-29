package academy.devdojo.maratonajava.javacore.Lclassesabstratas.dominio;

public abstract class Funcionario extends Pessoa { // essa classe com o atributo "abstract" virou um template
    // não pode criar algo concreto
    protected String nome;
    protected double salario;

    // abstract é uma classe criada para ser extendida, não para ser instanciada ela vai ser superclasse

    public Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
        calculaBonus();
    }

    @Override
    public void imprime() {
        System.out.println("Imprimindo...");
    }

    public abstract void calculaBonus(); // método abstrato não tem corpo, ele obriga as classes filhas a implementarem esse método

    // Essa classe pode ter tambem métodos concretos, em uma classe absract, pode ter ambos métodos concretos e absratos

    // Métodos abstratos só podem existir em classes abstratas, mas classes abstratas podem ter métodos concretos e abstratos
}
