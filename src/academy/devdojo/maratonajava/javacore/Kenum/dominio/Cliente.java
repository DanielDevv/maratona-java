package academy.devdojo.maratonajava.javacore.Kenum.dominio;

public class Cliente {
    public enum TipoPagamento {
        DEBITO, CREDITO, PIX
    }

    private String nome;
    private TipoCliente tipoCliente; //usar quando tem escolhas dentro do atributo, para evitar erros de digitação e facilitar a leitura do código
    private TipoPagamento tipoPagamento;

    public Cliente(String nome, TipoCliente tipoCliente, TipoPagamento tipoPagamento) {
        this.nome = nome;
        this.tipoCliente = tipoCliente;
        this.tipoPagamento = tipoPagamento;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "nome='" + nome + '\'' +
                ", tipoCliente=" + tipoCliente +
                ", tipoClienteInt=" + tipoCliente.VALOR +
                ", tipoPagamento=" + tipoPagamento +
                '}';
    }
}
