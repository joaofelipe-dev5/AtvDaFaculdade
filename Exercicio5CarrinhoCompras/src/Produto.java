/** Produto imutável: nome e preço não mudam após sua criação. */
/**
 * Produto é imutável: não há setters e seus atributos são final. ItemCarrinho
 * possui uma associação com Produto, pois um produto existe sem o carrinho.
 */
public final class Produto {
    // Dados privados e finais: só são definidos pelo construtor.
    private final String nome;
    private final double preco;

    public Produto(String nome, double preco) {
        // Valida os dados antes de criar o produto.
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome do produto é obrigatório.");
        }
        if (preco < 0) {
            throw new IllegalArgumentException("O preço não pode ser negativo.");
        }
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }
}
