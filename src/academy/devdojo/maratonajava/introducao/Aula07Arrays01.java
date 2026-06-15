package academy.devdojo.maratonajava.introducao;

public class Aula07Arrays01 {
    public static void main(String[] args) {
        // variavel do tipo reference existe 2 tipos de variavel primitivo e reference
        int[] idades = new int[3]; // arrays são objetos na memória, nesse caso tem três posições, o valor padrão é zero
        idades[0] = 21;
        idades[1] = 15;
        idades[2] = 11;
        System.out.println(idades[0]);
        System.out.println(idades[1]);
        System.out.println(idades[2]);
    }
}
