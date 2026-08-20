import java.math.BigDecimal;

public class DescontoCorporativo implements RegraDesconto {
    @Override
    public BigDecimal calcularDesconto(BigDecimal valorCompra) {
        return valorCompra.multiply(new BigDecimal("0.15"));
    }
}
