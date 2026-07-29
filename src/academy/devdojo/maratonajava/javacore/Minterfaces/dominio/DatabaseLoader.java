package academy.devdojo.maratonajava.javacore.Minterfaces.dominio;

public class DatabaseLoader implements DataLoader, DataRemover { // aqui no caso diferente do abstract usamos o implements para implementar a interface, e não extends
    // usando interfaces podemos ter multiplas heranças, diferente das classes abstratas que só podemos ter uma herança
    // então posso colocar multiplas interfaces separadas por virgula, e a classe que implementar a interface vai ter que obrigatoriamente implementar todos os métodos da interface
    @Override
    public void load() {
        System.out.println("Carregando dados do Banco de Dados");
    }

    @Override
    public void remove() {
        System.out.println("Removendo dados do Banco de Dados");
    }

    @Override
    public void checkPermission() {
        System.out.println("Checando permissões no Banco de Dados");
    }

    public static void retrieveMaxDataSize() {
        System.out.println("Dentro do retrieveMaxDataSize na classe DatabaseLoader");
    }
}
