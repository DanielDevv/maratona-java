package academy.devdojo.maratonajava.introducao;

public class Aula05EstruturasCondicionais03Exercicios {
    public static void main(String[] args) {
        double salarioAnual = 70000;

        if(salarioAnual <= 34712) {
            System.out.println("Taxa de imposto é 9.70%, no final será pago: "+calculoImposto(salarioAnual, 9.70));
        } else if(salarioAnual >= 43713 && salarioAnual <= 68507) {
            System.out.println("Taxa de imposto é 37.35%, no final será pago: "+calculoImposto(salarioAnual, 37.35));
        } else {
            System.out.println("Taxa de imposto é 49.50%, no final será pago: "+calculoImposto(salarioAnual, 49.50));
        }
    }

    public static double calculoImposto(double salario, double taxa) {
        return salario*taxa/100;
    }
}
