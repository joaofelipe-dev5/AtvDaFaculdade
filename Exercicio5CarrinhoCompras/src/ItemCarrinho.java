/** Item imutável que associa um produto à quantidade desejada. */
/** Item imutável que liga um Produto a uma quantidade de compra. */
public final class ItemCarrinho {
    // Associação: o item mantém uma referência para o produto.
    private final Produto produto;
    private final int quantidade;

    public ItemCarrinho(Produto produto, int quantidade) {
        if (produto == null) {
            throw new IllegalArgumentException("O produto do item é obrigatório.");
        }
        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
        }
        this.produto = produto;
        this.quantidade = quantidade;
    }

    public Produto getProduto() {
        return produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    // Multiplica o preço do produto pela quantidade do item.
    public double calcularTotal() {
        return produto.getPreco() * quantidade;
    }

    @Override
    public String toString() {
        return produto.getNome() + " | Quantidade: " + quantidade
                + " | Total: R$ %.2f".formatted(calcularTotal());
    }
}
