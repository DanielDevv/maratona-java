package academy.devdojo.maratonajava.javacore.Hheranca.test;

import academy.devdojo.maratonajava.javacore.Hheranca.dominio.Funcionario;

public class HerançaTest02 {
    public static void main(String[] args) {
        // 0 - Bloco de inicialização estático da super classe é executado quando a JVM carrega a classe pai
        // 1 - Bloco de inicialização estático da sub classe é executado quando a JVM carrega a classe filha
        // 2 - Alocado espaço em memória pro objeto da super classe
        // 3 - cada atributo de super classe é criado e inicializado com valores default ou o que for passado da classe pai
        // 4 - O bloco de inicialização da super classe é executado na ordem em que aparece
        // 5 - Construtor da super classe é executado
        // 6 - Alocado espaço em memória pro objeto da sub classe
        // 7 - cada atributo de sub classe é criado e inicializado com valores default ou o que for passado da classe
        // 8 - O bloco de inicialização da sub classe é executado na ordem em que aparece
        // 9 - Construtor da sub classe é executado


        Funcionario funcionario = new Funcionario("Jiraya");
        // Quando trabalha com herança a superclasse é inicializada antes da subclasse, ou seja, a classe Pessoa é inicializada antes da classe Funcionario
        // A classe pai tem precedencia sobre a classe filha, ou seja, a classe Pessoa tem precedência sobre a classe Funcionario
    }
}
