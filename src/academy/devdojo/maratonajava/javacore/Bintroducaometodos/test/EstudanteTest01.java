package academy.devdojo.maratonajava.javacore.Bintroducaometodos.test;

import academy.devdojo.maratonajava.javacore.Bintroducaometodos.dominio.Estudante;
import academy.devdojo.maratonajava.javacore.Bintroducaometodos.dominio.ImpressoraEstudante;

public class EstudanteTest01 {
    public static void main(String[] args) {
        Estudante estudante01 = new Estudante();
        Estudante estudante02 = new Estudante();
        ImpressoraEstudante impressora = new ImpressoraEstudante();

        estudante01.nome = "Midoriya";
        estudante01.idade = 15;
        estudante01.sexo = 'M';

        estudante02.nome = "Sakura";
        estudante02.idade = 16;
        estudante02.sexo = 'F';

        // quando o argumento não é primitivo, mas sim por referencia(objeto), acontece que o param da função origem vai apontar
        // para a mesma referencia
        impressora.imprime(estudante01);// o param definido estudante da função irá apontar para a mesma referencia de estudante01(variavel de referencia)
        // aqui a mesma coisa dps que o processo da função termina o param da função não aponta mais para a referencia do obj de cima
        impressora.imprime(estudante02); // a referencia "morre" ai quando chama denovo, é apontado para o novo endereço de memória passado como argumento

        System.out.println("##########################");

        impressora.imprime(estudante01);
        impressora.imprime(estudante02);
    }
}
