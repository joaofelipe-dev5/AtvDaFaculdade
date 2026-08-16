import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            Carrinho carrinho = new Carrinho();

            System.out.print("Quantos produtos deseja adicionar ao carrinho? ");
            int quantidadeProdutos = Integer.parseInt(scanner.nextLine());

            for (int i = 1; i <= quantidadeProdutos; i++) {
                System.out.println("\nProduto " + i + ":");

                System.out.print("Nome: ");
                String nome = scanner.nextLine();

                System.out.print("Preco: R$ ");
                double preco = Double.parseDouble(scanner.nextLine().replace(",", "."));

                System.out.print("Quantidade: ");
                int quantidade = Integer.parseInt(scanner.nextLine());

                Produto produto = new Produto(nome, preco);
                carrinho.adicionarItem(produto, quantidade);
            }

            System.out.println("\nItens do carrinho:");
            for (ItemCarrinho item : carrinho.getItens()) {
                System.out.println(item);
            }

            System.out.printf("%nSubtotal: R$ %.2f%n", carrinho.calcularSubtotal());
            System.out.printf("Desconto: R$ %.2f%n", carrinho.calcularDesconto());
            System.out.printf("Frete: R$ %.2f%n", carrinho.calcularFrete());
            System.out.printf("Total: R$ %.2f%n", carrinho.calcularTotal());
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
