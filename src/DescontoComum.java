import java.math.BigDecimal;

public class DescontoComum implements RegraDesconto {
    @Override
    public BigDecimal calcularDesconto(BigDecimal valorCompra) {
        return BigDecimal.ZERO;
    }
}
