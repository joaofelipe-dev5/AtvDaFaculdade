public class Main {
    // Ponto de entrada do programa.
    public static void main(String[] args) {
        try {
            // Cria os produtos que serão colocados no carrinho.
            Produto teclado = new Produto("Teclado mecânico", 250.00);
            Produto mouse = new Produto("Mouse sem fio", 80.00);

            // Cria o carrinho e adiciona os produtos com suas quantidades.
            Carrinho carrinho = new Carrinho();
            carrinho.adicionarItem(teclado, 1);
            carrinho.adicionarItem(mouse, 2);

            // Exibe os itens e os valores calculados.
            System.out.println("Itens do carrinho:");
            for (ItemCarrinho item : carrinho.getItens()) {
                System.out.println(item);
            }
            System.out.printf("%nSubtotal: R$ %.2f%n", carrinho.calcularSubtotal());
            System.out.printf("Desconto: R$ %.2f%n", carrinho.calcularDesconto());
            System.out.printf("Frete: R$ %.2f%n", carrinho.calcularFrete());
            System.out.printf("Total: R$ %.2f%n", carrinho.calcularTotal());

            // Demonstra a exceção para uma quantidade inválida.
            try {
                carrinho.adicionarItem(mouse, 0);
            } catch (IllegalArgumentException e) {
                System.out.println("Erro ao adicionar item: " + e.getMessage());
            }
        } catch (IllegalArgumentException e) {
            // Trata validações de dados inválidos.
            System.out.println("Erro ao criar ou calcular o carrinho: " + e.getMessage());
        } catch (Exception e) {
            // Trata outros erros inesperados.
            System.out.println("Ocorreu um erro inesperado: " + e.getMessage());
        }
    }
}
