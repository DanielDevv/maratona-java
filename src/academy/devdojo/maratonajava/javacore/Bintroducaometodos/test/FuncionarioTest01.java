package academy.devdojo.maratonajava.javacore.Bintroducaometodos.test;

import academy.devdojo.maratonajava.javacore.Bintroducaometodos.dominio.Funcionario;

public class FuncionarioTest01 {
    public static void main(String[] args) {
        Funcionario funcionario = new Funcionario();

        double[] salarios = {1200, 987.32, 2000};

        funcionario.setNome("Sanji");
        funcionario.setIdade(23);
        funcionario.setSalarios(salarios);
        funcionario.imprimir();

        System.out.println("Média: " + funcionario.getMedia());
    }
}
