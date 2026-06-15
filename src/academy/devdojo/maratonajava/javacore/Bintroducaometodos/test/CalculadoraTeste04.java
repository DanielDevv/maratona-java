package academy.devdojo.maratonajava.javacore.Bintroducaometodos.test;

import academy.devdojo.maratonajava.javacore.Bintroducaometodos.dominio.Calculadora;

public class CalculadoraTeste04 {
    public static void main(String[] args) {
        Calculadora calculadora = new Calculadora();

        int num1 = 1;
        int num2 = 2;

        // quando o tipo é primitivo o valor passado como argumento não é a referencia em memória é uma cópia
        // então mesmo que dentro do método eu altere esse valor, o valor de fora vai ser o mesmo
        calculadora.alteraDoisNumeros(num1, num2); // quando o valor é primitivo é enviado uma cópia como argumento
        System.out.println("Dentro CalculadoraTeste04");
        System.out.println(num1);
        System.out.println(num2);
    }
}
