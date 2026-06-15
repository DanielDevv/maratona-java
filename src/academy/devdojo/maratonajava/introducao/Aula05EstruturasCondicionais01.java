package academy.devdojo.maratonajava.introducao;

public class Aula05EstruturasCondicionais01 {
    public static void main(String[] args) {
        int idade = 15;
        boolean isAutorizadoBebida = idade >= 18;
        if(isAutorizadoBebida) {
            System.out.println("Autorizado a beber bebida alcoolica");
        } else {
            System.out.println("Não Autorizado a beber bebida alcoolica");
        }

        if(!isAutorizadoBebida) {
            System.out.println("Não Autorizado a beber bebida alcoolica");
        }

        System.out.println("Fora do if");



    }
}
