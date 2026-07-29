package academy.devdojo.maratonajava.javacore.Minterfaces.dominio;

public interface DataLoader {

    public static final int MAX_DATA_SEIZE = 10; // todos os atributos em uma interfaces são constantes.

    public abstract void load(); // no final os méttodos definidos dentro da inerface vão ser publicos e abstratos, não precisa colocar public abstract

    default void checkPermission() { // já é publico por padrão esse método
        System.out.println("Fazendo checagem de permissões");
    }

    // para criar um método concreto derntro de interfaces, tem que usar a palavra default e abrir o corpo da fun, e o método concreto não pode ser sobrescrito, mas pode ser chamado dentro da classe que implementa a interface

    // A interface foi criado com o intuito de criar um contrato para outras classes implementarem

    public static void retrieveMaxDataSize() {
        System.out.println("Dentro do retrieveMaxDataSize na interface");
    }
}
