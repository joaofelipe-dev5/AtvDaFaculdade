import java.math.BigDecimal;

public class DescontoPorValorCompra implements RegraDesconto {
    @Override
    public BigDecimal calcularDesconto(BigDecimal valorCompra) {
        if (valorCompra.compareTo(new BigDecimal("500.00")) >= 0) {
            return valorCompra.multiply(new BigDecimal("0.03"));

        }
        return BigDecimal.ZERO;
    }
}
