package academy.devdojo.maratonajava.javacore.Aintroducaoclasses.test;

import academy.devdojo.maratonajava.javacore.Aintroducaoclasses.dominio.Carro;

public class CarroTest01 {
    public static void main(String[] args) {
        Carro carro1 = new Carro();
        Carro carro2 = new Carro();

        carro1.nome = "Jeep Compass";
        carro1.modelo = "SUV";
        carro1.ano = 2024;

        carro2.nome = "Volvo XC60";
        carro2.modelo = "SUV";
        carro2.ano = 2025;

        carro1 = carro2;

        System.out.println("Nome: " + carro1.nome + " modelo: " + carro1.modelo + " ano: " + carro1.ano);
        System.out.println("Nome: " + carro2.nome + " modelo: " + carro2.modelo + " ano: " + carro2.ano);
    }
}
