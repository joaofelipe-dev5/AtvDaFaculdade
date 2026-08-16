import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            mostrarMenu();
            opcao = lerInteiro(scanner, "Escolha uma opcao: ");

            switch (opcao) {
                case 1:
                    validarCliente(scanner);
                    break;
                case 2:
                    validarProduto(scanner);
                    break;
                case 3:
                    validarPedido(scanner);
                    break;
                case 0:
                    System.out.println("Encerrando o programa...");
                    break;
                default:
                    System.out.println("Opcao invalida.");
                    break;
            }

            System.out.println();
        } while (opcao != 0);

        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("===== SISTEMA DE VALIDACAO =====");
        System.out.println("1 - Validar Cliente");
        System.out.println("2 - Validar Produto");
        System.out.println("3 - Validar Pedido");
        System.out.println("0 - Sair");
    }

    private static void validarCliente(Scanner scanner) {
        System.out.println("\n--- Validar Cliente ---");

        String nome = lerTexto(scanner, "Nome: ");
        int idade = lerInteiro(scanner, "Idade: ");

        Cliente cliente = new Cliente(nome, idade);
        Validador<Cliente> validador = criarValidadorCliente();

        mostrarResultado("Cliente", validador.validar(cliente));
    }

    private static void validarProduto(Scanner scanner) {
        System.out.println("\n--- Validar Produto ---");

        String nome = lerTexto(scanner, "Nome: ");
        double preco = lerDecimal(scanner, "Preco: ");

        Produto produto = new Produto(nome, preco);
        Validador<Produto> validador = criarValidadorProduto();

        mostrarResultado("Produto", validador.validar(produto));
    }

    private static void validarPedido(Scanner scanner) {
        System.out.println("\n--- Validar Pedido ---");

        int quantidade = lerInteiro(scanner, "Quantidade: ");
        double valor = lerDecimal(scanner, "Valor: ");

        Pedido pedido = new Pedido(quantidade, valor);
        Validador<Pedido> validador = criarValidadorPedido();

        mostrarResultado("Pedido", validador.validar(pedido));
    }

    private static Validador<Cliente> criarValidadorCliente() {
        return new Validador<Cliente>()
                .adicionarRegra(cliente -> cliente.getNome().isBlank()
                        ? "Nome nao pode estar vazio."
                        : null)
                .adicionarRegra(cliente -> cliente.getIdade() <= 0
                        ? "Idade deve ser maior que zero."
                        : null);
    }

    private static Validador<Produto> criarValidadorProduto() {
        return new Validador<Produto>()
                .adicionarRegra(produto -> produto.getNome().isBlank()
                        ? "Nome nao pode estar vazio."
                        : null)
                .adicionarRegra(produto -> produto.getPreco() <= 0
                        ? "Preco deve ser maior que zero."
                        : null);
    }

    private static Validador<Pedido> criarValidadorPedido() {
        return new Validador<Pedido>()
                .adicionarRegra(pedido -> pedido.getQuantidade() <= 0
                        ? "Quantidade deve ser maior que zero."
                        : null)
                .adicionarRegra(pedido -> pedido.getValor() <= 0
                        ? "Valor deve ser maior que zero."
                        : null);
    }

    private static void mostrarResultado(String tipo, List<String> erros) {
        System.out.println();

        if (erros.isEmpty()) {
            System.out.println(tipo + " valido!");
            return;
        }

        System.out.println(tipo + " invalido!");
        System.out.println("\nErros encontrados:");

        for (String erro : erros) {
            System.out.println(erro);
        }
    }

    private static String lerTexto(Scanner scanner, String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine();
    }

    private static int lerInteiro(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine();

            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException erro) {
                System.out.println("Digite um numero inteiro valido.");
            }
        }
    }

    private static double lerDecimal(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().replace(",", ".");

            try {
                return Double.parseDouble(entrada);
            } catch (NumberFormatException erro) {
                System.out.println("Digite um numero valido.");
            }
        }
    }
}
