package academy.devdojo.maratonajava.javacore.Lclassesabstratas.test;

import academy.devdojo.maratonajava.javacore.Lclassesabstratas.dominio.Desevolvedor;
import academy.devdojo.maratonajava.javacore.Lclassesabstratas.dominio.Funcionario;
import academy.devdojo.maratonajava.javacore.Lclassesabstratas.dominio.Gerente;

public class FuncionarioTeste01 {
    public static void main(String[] args) {
        Funcionario gerente = new Gerente("Nami", 5000);
        Desevolvedor dev = new Desevolvedor("Touya", 12000);
        System.out.println(gerente);
        System.out.println(dev);
        gerente.imprime();
        dev.imprime();
    }
}
