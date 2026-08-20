// Importa o BigDecimal para trabalhar com valores de dinheiro.
import java.math.BigDecimal;

// Importa ArrayList para criar uma lista vazia e adicionar regras depois.
import java.util.ArrayList;

// Importa List para guardar as regras de desconto.
import java.util.List;

// Importa Scanner para ler dados digitados pelo usuario.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Cria o Scanner para ler dados digitados pelo usuario.
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o valor da compra:");
        // Le o valor digitado pelo usuario e transforma em BigDecimal.
        BigDecimal valorDaCompra = new BigDecimal(sc.nextLine());

        // Cria uma lista vazia para adicionar as regras escolhidas.
        List<RegraDesconto> regras = new ArrayList<>();

        System.out.println("Escolha o tipo de cliente:");
        System.out.println("1 - Cliente comum");
        System.out.println("2 - Cliente premium");
        System.out.println("3 - Cliente corporativo");

        int tipoCliente = sc.nextInt();

        // Adiciona a regra de desconto conforme o tipo de cliente escolhido.
        switch (tipoCliente) {
            case 1:
                regras.add(new DescontoComum());
                break;
            case 2:
                regras.add(new DescontoPremium());
                break;
            case 3:
                regras.add(new DescontoCorporativo());
                break;
            default:
                System.out.println("Tipo invalido. Cliente comum selecionado.");
                regras.add(new DescontoComum());
        }

        System.out.println("Escolha o desconto extra:");
        System.out.println("0 - Nenhum");
        System.out.println("1 - Black Friday");
        System.out.println("2 - Desconto por valor da compra");
        System.out.println("3 - Os dois");

        int descontoExtra = sc.nextInt();

        // Adiciona as regras extras escolhidas pelo usuario.
        switch (descontoExtra) {
            case 1:
                regras.add(new DescontoBlackFriday());
                break;
            case 2:
                regras.add(new DescontoPorValorCompra());
                break;
            case 3:
                regras.add(new DescontoBlackFriday());
                regras.add(new DescontoPorValorCompra());
                break;
            case 0:
                break;
            default:
                System.out.println("Opcao invalida. Nenhum desconto extra aplicado.");
        }

        // Cria a calculadora e entrega a lista de regras para ela usar.
        CalculadoraDesconto calculadora = new CalculadoraDesconto(regras);

        // Calcula e guarda o total de desconto da compra.
        BigDecimal totalDesconto = calculadora.calcularTotalDesconto(valorDaCompra);

        // Calcula e guarda o valor final depois dos descontos.
        BigDecimal valorFinal = calculadora.calcularValorFinal(valorDaCompra);

        System.out.println("Valor da compra: R$ " + valorDaCompra.setScale(2));
        System.out.println("Total de desconto: R$ " + totalDesconto.setScale(2));
        System.out.println("Valor final: R$ " + valorFinal.setScale(2));

        sc.close();
    }
}

