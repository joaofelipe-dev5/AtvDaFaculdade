import java.math.BigDecimal;

public class DescontoClientePremium implements RegraDesconto {
    @Override
    public String getNome() {
        return "Cliente premium - 10%";
    }

    @Override
    public BigDecimal calcularDesconto(BigDecimal valorCompra) {
        return valorCompra.multiply(new BigDecimal("0.10"));
    }
}
