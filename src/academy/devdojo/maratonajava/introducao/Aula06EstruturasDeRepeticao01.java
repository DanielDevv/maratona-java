package academy.devdojo.maratonajava.introducao;

public class Aula06EstruturasDeRepeticao01 {
    public static void main(String[] args) {
        // while, do while, for
        // como param tem que ter um valor boolean
        int count = 0;
        while(count < 10) { // só executa se a condição for true
            System.out.println(++count);
        }

        count = 0;
        do {// vai exec pelo menos uma vez, indeferente se for verdadeiro ou falso, msm sendo falso exec pelo menos 1x
            System.out.println("dentro do do-while"+ ++count);
        } while (count < 10);

        for (int i=0; i < 10; i++) {
            System.out.println("For "+i);
        }
    }
}
