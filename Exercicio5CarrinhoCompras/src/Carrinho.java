import java.util.ArrayList;
import java.util.List;

/**
 * Carrinho e ItemCarrinho têm composição: o Carrinho cria e controla seus
 * itens. Agregação seria uma relação mais fraca, como uma Loja que agrupa
 * carrinhos sem determinar sua existência. Associação é a ligação do item ao
 * produto, que pode existir de modo independente.
 */
public class Carrinho {
    // Regras de desconto e frete da compra.
    private static final double VALOR_MINIMO_DESCONTO = 200.00;
    private static final double PERCENTUAL_DESCONTO = 0.10;
    private static final double VALOR_FRETE_GRATIS = 100.00;
    private static final double FRETE_PADRAO = 15.00;

    // Composição: a coleção pertence e é controlada pelo carrinho.
    private final List<ItemCarrinho> itens = new ArrayList<>();

    // Cria um item validado e o adiciona à coleção interna.
    public void adicionarItem(Produto produto, int quantidade) {
        itens.add(new ItemCarrinho(produto, quantidade));
    }

    // Remove um item somente se a posição informada existir.
    public void removerItem(int indice) {
        if (indice < 0 || indice >= itens.size()) {
            throw new IllegalArgumentException("Índice de item inválido.");
        }
        itens.remove(indice);
    }

    // Retorna cópia imutável, protegendo a lista interna contra alterações externas.
    public List<ItemCarrinho> getItens() {
        return List.copyOf(itens);
    }

    // Cálculo solicitado: subtotal é a soma do total de cada item.
    public double calcularSubtotal() {
        double subtotal = 0;
        for (ItemCarrinho item : itens) {
            subtotal += item.calcularTotal();
        }
        return subtotal;
    }

    // Aplica 10% de desconto ao subtotal a partir de R$ 200,00.
    public double calcularDesconto() {
        double subtotal = calcularSubtotal();
        return subtotal >= VALOR_MINIMO_DESCONTO ? subtotal * PERCENTUAL_DESCONTO : 0;
    }

    // Frete é grátis a partir de R$ 100,00; abaixo disso custa R$ 15,00.
    public double calcularFrete() {
        return calcularSubtotal() >= VALOR_FRETE_GRATIS ? 0 : FRETE_PADRAO;
    }

    // Fórmula final: subtotal menos desconto, mais frete.
    public double calcularTotal() {
        return calcularSubtotal() - calcularDesconto() + calcularFrete();
    }
}
