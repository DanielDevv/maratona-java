package academy.devdojo.maratonajava.javacore.Gassociacao.test;

import academy.devdojo.maratonajava.javacore.Gassociacao.exercicio.Aluno;
import academy.devdojo.maratonajava.javacore.Gassociacao.exercicio.Local;
import academy.devdojo.maratonajava.javacore.Gassociacao.exercicio.Professor;
import academy.devdojo.maratonajava.javacore.Gassociacao.exercicio.Seminario;

public class ExercicioAssociacao01 {
    public static void main(String[] args) {
        Local local = new Local("Rua Citrolândia");
        Aluno aluno = new Aluno("Daniel", 24);
        Professor professor = new Professor("Barba Branca", "Pirata");
        Aluno[] alunosSeminario = {aluno};

        Seminario seminario = new Seminario("Onde achar one piece", alunosSeminario, local);

        Seminario[] seminarios = {seminario};

        professor.setSeminarios(seminarios);

        professor.imprime();
    }
}
