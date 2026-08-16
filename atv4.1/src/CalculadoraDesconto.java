import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

/*
 Analise simples do Open/Closed:
 A calculadora esta aberta para extensao porque novas regras podem ser criadas
 implementando RegraDesconto. Ela esta fechada para modificacao porque nao precisa
 mudar quando aparece uma nova campanha ou tipo de desconto.

 Exemplo: para criar um DescontoAniversariante, basta fazer uma nova classe que
 implemente RegraDesconto e adicionar essa regra na lista. A calculadora continua igual.
*/
public class CalculadoraDesconto {
    private List<RegraDesconto> regras;

    public CalculadoraDesconto(List<RegraDesconto> regras) {
        this.regras = regras;
    }

    public BigDecimal calcularTotalDesconto(BigDecimal valorCompra) {
        BigDecimal totalDesconto = BigDecimal.ZERO;

        for (RegraDesconto regra : regras) {
            totalDesconto = totalDesconto.add(regra.calcularDesconto(valorCompra));
        }

        return totalDesconto.setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal calcularValorFinal(BigDecimal valorCompra) {
        return valorCompra.subtract(calcularTotalDesconto(valorCompra)).setScale(2, RoundingMode.HALF_UP);
    }
}
