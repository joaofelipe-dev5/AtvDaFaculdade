import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Double> numeros = new ArrayList<>();

        System.out.println("=== Utilitarios Numericos com Generics ===");

        int quantidade = lerQuantidade(scanner);

        for (int i = 1; i <= quantidade; i++) {
            double numero = lerNumero(scanner, "Digite o " + i + "o numero: ");
            numeros.add(numero);
        }

        System.out.println();
        System.out.println("Numeros digitados: " + numeros);
        System.out.println("Soma: " + UtilitariosNumericos.soma(numeros));
        System.out.println("Media: " + UtilitariosNumericos.media(numeros));
        System.out.println("Maior valor: " + UtilitariosNumericos.maior(numeros));

        System.out.println();
        System.out.println("Exemplo PECS:");

        // Producer Extends: a lista produz numeros para o metodo ler.
        System.out.println("Producer Extends (? extends Number): "
                + UtilitariosNumericos.somaProdutor(numeros));

        // Consumer Super: a lista consome/recebe valores Integer.
        List<Number> numerosRecebidos = new ArrayList<>();
        UtilitariosNumericos.adicionarInteiros(numerosRecebidos);
        System.out.println("Consumer Super (? super Integer): " + numerosRecebidos);

        scanner.close();
    }

    private static int lerQuantidade(Scanner scanner) {
        while (true) {
            System.out.print("Quantos numeros voce deseja informar? ");
            String entrada = scanner.nextLine();

            try {
                int quantidade = Integer.parseInt(entrada);

                if (quantidade > 0) {
                    return quantidade;
                }

                System.out.println("Informe uma quantidade maior que zero.");
            } catch (NumberFormatException erro) {
                System.out.println("Digite um numero inteiro valido.");
            }
        }
    }

    private static double lerNumero(Scanner scanner, String mensagem) {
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
