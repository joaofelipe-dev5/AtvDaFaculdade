import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ProcessadorDePagamentos processador = new ProcessadorDePagamentos();

        System.out.println("=== SISTEMA DE PAGAMENTOS ===");
        System.out.println("1 - Cartão de Crédito");
        System.out.println("2 - Pix");
        System.out.println("3 - Boleto");
        System.out.print("Opção: ");
        int opcao = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Valor do pagamento: R$ ");
        double valor = scanner.nextDouble();
        scanner.nextLine();

        Pagamento pagamento = null;

        switch (opcao) {
            case 1:
                System.out.print("Número do Cartão (3 dígitos): ");
                String cartao = scanner.nextLine();
                pagamento = new CartaoCredito(valor, cartao);
                break;
            case 2:
                System.out.print("Chave Pix: ");
                String chave = scanner.nextLine();
                pagamento = new Pix(valor, chave);
                break;
            case 3:
                System.out.print("Código de Barras (3 dígitos): ");
                String boleto = scanner.nextLine();
                pagamento = new Boleto(valor, boleto);
                break;
            default:
                System.out.println("Opção inválida!");
        }

        if (pagamento != null) {
            System.out.println("\n--- Processando ---");
            processador.processarPagamento(pagamento);
        }

        scanner.close();
    }
}