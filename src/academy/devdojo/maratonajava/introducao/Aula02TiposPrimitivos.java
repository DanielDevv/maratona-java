package academy.devdojo.maratonajava.introducao;

public class Aula02TiposPrimitivos {
    public static void main(String[] args) {
        // os tipos primitivos guardam na memória valores simples
        // int, double, float, char, byte, short, long, boolean
        // cast forçar o tipo para ele colocar dentrou de outro tipo ex colocar um long dentro de um int
        int idade = (int) 10000000000L; // exemplo de cast (int) 10000000000L
        long numeroGrande = 100000;
        double salarioDouvle = 2000.0;
        float salarioFloat = (float) 2500.0D;
        byte idadeByte = 127;
        short idadeShort = 32000;
        boolean verdadeiro = true;
        boolean falso = false;
        char caractere = 65; // tem como colocar numero aqui tbm que é da tabela asc/unicode que representa uma letra
        // string não é um tipo primitivo, String é uma classe
        String nome = "É um graaaaaaaaande texto";

        System.out.println("A idade é "+idade+" anos");
        System.out.println(falso);
        System.out.println(caractere);
        System.out.println(nome);
    }
}
