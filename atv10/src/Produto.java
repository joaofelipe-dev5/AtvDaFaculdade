public class Produto {
    private final String nome;
    private double preco;
    public static final String CATEGORIA = "GERAL";

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public Produto(String nome) {
        this(nome, 0.0);
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    private String descricaoInterna() {
        return nome + " - " + preco;
    }
}
