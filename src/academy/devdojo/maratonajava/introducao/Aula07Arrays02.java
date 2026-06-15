package academy.devdojo.maratonajava.introducao;

public class Aula07Arrays02 {
    public static void main(String[] args) {
        // os valores padrão quando se inicializa um array de tipos primitivos são:
        // byte, short, int , long , float e double o valor padrão é zero
        // char '\u0000' o valor padrão é ese unicode que significa espaço em branco ' '
        // boolean o valor padrão é false
        // String o valor padrão é null


        String[] nomes = new String[3];
        nomes[0] = "Goku";
        nomes[1] = "Kurosaki";
        nomes[2] = "Luffy";

        for (int i = 0; i < nomes.length; i++) {
            System.out.println(nomes[i]);
        }
    }
}
