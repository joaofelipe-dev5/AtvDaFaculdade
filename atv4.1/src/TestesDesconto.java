import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TestesDesconto {
    public static void main(String[] args) {
        clienteComumSemCampanha();
        clientePremiumSemCampanha();
        clienteCorporativoSemCampanha();
        clientePremiumComCampanha();
        clienteCorporativoComCampanha();
        clienteComumComCampanha();
        variasRegrasCombinadas();
        novaEstrategiaSemMudarCalculadora();

        System.out.println("Todos os testes passaram.");
    }

    private static void clienteComumSemCampanha() {
        ResultadoTeste resultado = calcular(new ClienteComum(1, "Ana", "ana@email.com"), "1000.00");

        verificar("0.00", resultado.totalDesconto);
        verificar("1000.00", resultado.valorFinal);
    }

    private static void clientePremiumSemCampanha() {
        ResultadoTeste resultado = calcular(new ClientePremium(2, "Bruno", "bruno@email.com"), "1000.00");

        verificar("100.00", resultado.totalDesconto);
        verificar("900.00", resultado.valorFinal);
    }

    private static void clienteCorporativoSemCampanha() {
        ResultadoTeste resultado = calcular(new ClienteCorporativo(3, "Empresa", "empresa@email.com"), "1000.00");

        verificar("150.00", resultado.totalDesconto);
        verificar("850.00", resultado.valorFinal);
    }

    private static void clientePremiumComCampanha() {
        ResultadoTeste resultado = calcular(
                new ClientePremium(4, "Carla", "carla@email.com"),
                "1000.00",
                new CampanhaBlackFriday()
        );

        verificar("150.00", resultado.totalDesconto);
        verificar("850.00", resultado.valorFinal);
    }

    private static void clienteCorporativoComCampanha() {
        ResultadoTeste resultado = calcular(
                new ClienteCorporativo(5, "Loja X", "loja@email.com"),
                "1000.00",
                new CampanhaAniversarioLoja()
        );

        verificar("230.00", resultado.totalDesconto);
        verificar("770.00", resultado.valorFinal);
    }

    private static void clienteComumComCampanha() {
        ResultadoTeste resultado = calcular(
                new ClienteComum(6, "Daniel", "daniel@email.com"),
                "1000.00",
                new CampanhaBlackFriday()
        );

        verificar("50.00", resultado.totalDesconto);
        verificar("950.00", resultado.valorFinal);
    }

    private static void variasRegrasCombinadas() {
        ResultadoTeste resultado = calcular(
                new ClientePremium(7, "Eduarda", "eduarda@email.com"),
                "1000.00",
                new CampanhaBlackFriday(),
                new DescontoPorValorCompra()
        );

        verificar("180.00", resultado.totalDesconto);
        verificar("820.00", resultado.valorFinal);
    }

    private static void novaEstrategiaSemMudarCalculadora() {
        RegraDesconto cupom = new RegraDesconto() {
            @Override
            public String getNome() {
                return "Cupom simples";
            }

            @Override
            public BigDecimal calcularDesconto(BigDecimal valorCompra) {
                return new BigDecimal("20.00");
            }
        };

        ResultadoTeste resultado = calcular(
                new ClienteComum(8, "Felipe", "felipe@email.com"),
                "100.00",
                cupom
        );

        verificar("20.00", resultado.totalDesconto);
        verificar("80.00", resultado.valorFinal);
    }

    private static ResultadoTeste calcular(Cliente cliente, String valor, RegraDesconto... outrasRegras) {
        BigDecimal valorCompra = new BigDecimal(valor);

        List<RegraDesconto> regras = new ArrayList<>();
        regras.add(cliente.getRegraDesconto());
        regras.addAll(Arrays.asList(outrasRegras));

        CalculadoraDesconto calculadora = new CalculadoraDesconto(regras);

        return new ResultadoTeste(
                calculadora.calcularTotalDesconto(valorCompra),
                calculadora.calcularValorFinal(valorCompra)
        );
    }

    private static void verificar(String esperado, BigDecimal valorRecebido) {
        BigDecimal valorEsperado = new BigDecimal(esperado).setScale(2, RoundingMode.HALF_UP);
        BigDecimal valorNormalizado = valorRecebido.setScale(2, RoundingMode.HALF_UP);

        if (valorEsperado.compareTo(valorNormalizado) != 0) {
            throw new AssertionError("Esperado: " + valorEsperado + ", recebido: " + valorNormalizado);
        }
    }

    private static class ResultadoTeste {
        BigDecimal totalDesconto;
        BigDecimal valorFinal;

        ResultadoTeste(BigDecimal totalDesconto, BigDecimal valorFinal) {
            this.totalDesconto = totalDesconto;
            this.valorFinal = valorFinal;
        }
    }
}
