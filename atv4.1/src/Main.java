import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;

        do {
            mostrarMenu();
            opcao = lerInteiro("Escolha uma opcao: ");

            switch (opcao) {
                case 1:
                    calcularDesconto();
                    break;
                case 2:
                    mostrarEstrategias();
                    break;
                case 3:
                    executarExemplo();
                    break;
                case 0:
                    System.out.println("Programa encerrado.");
                    break;
                default:
                    System.out.println("Opcao invalida.");
            }
        } while (opcao != 0);
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("=================================");
        System.out.println("      SISTEMA DE DESCONTOS");
        System.out.println("=================================");
        System.out.println("1 - Calcular desconto");
        System.out.println("2 - Ver estrategias disponiveis");
        System.out.println("3 - Executar exemplo");
        System.out.println("0 - Sair");
    }

    private static void calcularDesconto() {
        System.out.println();
        System.out.println("=== Calcular desconto ===");

        String nome = lerTexto("Nome do cliente: ");
        String email = lerTexto("Email do cliente: ");
        Cliente cliente = escolherCliente(nome, email);
        BigDecimal valorCompra = lerValor("Valor da compra: ");

        List<RegraDesconto> regras = new ArrayList<>();
        regras.add(cliente.getRegraDesconto());

        RegraDesconto campanha = escolherCampanha();
        if (campanha != null) {
            regras.add(campanha);
        }

        String resposta = lerTexto("Aplicar desconto por compra acima de R$ 500,00? (s/n): ");
        if (resposta.equalsIgnoreCase("s")) {
            regras.add(new DescontoPorValorCompra());
        }

        mostrarResultado(cliente, valorCompra, regras);
    }

    private static Cliente escolherCliente(String nome, String email) {
        System.out.println();
        System.out.println("Tipo de cliente:");
        System.out.println("1 - Comum");
        System.out.println("2 - Premium");
        System.out.println("3 - Corporativo");

        int tipo = lerInteiro("Escolha o tipo: ");

        switch (tipo) {
            case 1:
                return new ClienteComum(1, nome, email);
            case 2:
                return new ClientePremium(1, nome, email);
            case 3:
                return new ClienteCorporativo(1, nome, email);
            default:
                System.out.println("Tipo invalido. Cliente comum selecionado.");
                return new ClienteComum(1, nome, email);
        }
    }

    private static RegraDesconto escolherCampanha() {
        System.out.println();
        System.out.println("Campanha promocional:");
        System.out.println("0 - Sem campanha");
        System.out.println("1 - Black Friday");
        System.out.println("2 - Aniversario da loja");

        int campanha = lerInteiro("Escolha a campanha: ");

        switch (campanha) {
            case 1:
                return new CampanhaBlackFriday();
            case 2:
                return new CampanhaAniversarioLoja();
            default:
                return null;
        }
    }

    private static void mostrarEstrategias() {
        System.out.println();
        System.out.println("=== Estrategias disponiveis ===");
        System.out.println("- Cliente comum: sem desconto");
        System.out.println("- Cliente premium: 10%");
        System.out.println("- Cliente corporativo: 15%");
        System.out.println("- Black Friday: 5%");
        System.out.println("- Aniversario da loja: 8%");
        System.out.println("- Compra acima de R$ 500,00: 3%");
    }

    private static void executarExemplo() {
        Cliente cliente = new ClientePremium(1, "Pedro", "pedro@email.com");
        BigDecimal valorCompra = new BigDecimal("1000.00");

        List<RegraDesconto> regras = List.of(
                cliente.getRegraDesconto(),
                new CampanhaBlackFriday(),
                new DescontoPorValorCompra()
        );

        System.out.println();
        System.out.println("=== Exemplo ===");
        mostrarResultado(cliente, valorCompra, regras);
    }

    private static void mostrarResultado(Cliente cliente, BigDecimal valorCompra, List<RegraDesconto> regras) {
        CalculadoraDesconto calculadora = new CalculadoraDesconto(regras);
        BigDecimal totalDesconto = calculadora.calcularTotalDesconto(valorCompra);
        BigDecimal valorFinal = calculadora.calcularValorFinal(valorCompra);

        System.out.println();
        System.out.println("=== Resultado ===");
        System.out.println("Cliente: " + cliente.getNome() + " (" + cliente.getTipo() + ")");
        System.out.println("Valor original: R$ " + formatar(valorCompra));
        System.out.println("Descontos aplicados:");

        for (RegraDesconto regra : regras) {
            BigDecimal desconto = regra.calcularDesconto(valorCompra).setScale(2, RoundingMode.HALF_UP);

            if (desconto.compareTo(BigDecimal.ZERO) > 0) {
                System.out.println("- " + regra.getNome() + ": R$ " + formatar(desconto));
            }
        }

        if (totalDesconto.compareTo(BigDecimal.ZERO) == 0) {
            System.out.println("- Nenhum desconto aplicado");
        }

        System.out.println("Total de descontos: R$ " + formatar(totalDesconto));
        System.out.println("Valor final: R$ " + formatar(valorFinal));

        esperarVoltarMenu();
    }

    private static void esperarVoltarMenu() {
        int opcao;

        do {
            opcao = lerInteiro("\nDigite 0 para voltar ao menu principal: ");

            if (opcao != 0) {
                System.out.println("Opcao invalida.");
            }
        } while (opcao != 0);
    }

    private static String lerTexto(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String texto = scanner.nextLine();

            if (!texto.isBlank()) {
                return texto;
            }

            System.out.println("Esse campo nao pode ficar vazio.");
        }
    }

    private static int lerInteiro(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException erro) {
                System.out.println("Digite um numero valido.");
            }
        }
    }

    private static BigDecimal lerValor(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                String valorDigitado = scanner.nextLine().replace(",", ".");
                BigDecimal valor = new BigDecimal(valorDigitado);

                if (valor.compareTo(BigDecimal.ZERO) >= 0) {
                    return valor;
                }

                System.out.println("O valor nao pode ser negativo.");
            } catch (NumberFormatException erro) {
                System.out.println("Digite um valor valido.");
            }
        }
    }

    private static String formatar(BigDecimal valor) {
        return valor.setScale(2, RoundingMode.HALF_UP).toString();
    }
}
