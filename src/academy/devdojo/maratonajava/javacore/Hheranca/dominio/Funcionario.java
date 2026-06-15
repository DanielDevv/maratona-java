package academy.devdojo.maratonajava.javacore.Hheranca.dominio;

public class Funcionario extends Pessoa { // Funcionario é uma Pessoa, ou seja, Funcionario herda os atributos e métodos de Pessoa
    private double salario;

    static {
        System.out.println("Dentro do bloco de inicialização estático de Funcionario");
    }
    {
        System.out.println("Dentro do bloco de inicialização de Funcionario 1");
    }
    {
        System.out.println("Dentro do bloco de inicialização de Funcionario 2");
    }

    public Funcionario(String nome) {
        // O Super segue a mesma regra do this, ou seja, tem que ser a primeira linha do construtor
        super(nome); // super é usado para acessar os construtores da classe pai, ou seja, da classe Pessoa
        System.out.println("Dentro do construtor de Funcionario");
    }

    public void imprime() {
        super.imprime(); // super é usado para acessar os métodos da classe pai, ou seja, da classe Pessoa
        System.out.println(this.salario);
    }

    public void relatorioPagamento() {
        System.out.println("Eu " + this.nome + "recebi o salário de " + this.salario);
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }
}
