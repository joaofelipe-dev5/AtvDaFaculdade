import java.math.BigDecimal;

public class DescontoClienteComum implements RegraDesconto {
    @Override
    public String getNome() {
        return "Cliente comum";
    }

    @Override
    public BigDecimal calcularDesconto(BigDecimal valorCompra) {
        return BigDecimal.ZERO;
    }
}
