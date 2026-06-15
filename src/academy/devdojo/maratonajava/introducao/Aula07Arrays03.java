package academy.devdojo.maratonajava.introducao;

public class Aula07Arrays03 {
    public static void main(String[] args) {
        int[] numeros = new int[3];
        int[] numeros2 = {1, 2, 3, 4, 5}; // forma mais curta de declarar array
        int[] numeros3 = new int[]{1, 2, 3, 4, 5}; // outra forma de declaração

//        for (int i = 0; i < numeros2.length; i++) {
//            System.out.println(numeros2[i]);
//        }


        for (int num : numeros3) { //versão simplificada do for, não tem o indice aqui
            System.out.println(num); // com uma variavel de ref que percorre o array numeros3
        }

    }
}
