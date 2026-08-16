import java.math.BigDecimal;

public class CampanhaBlackFriday implements RegraDesconto {
    @Override
    public String getNome() {
        return "Black Friday - 5%";
    }

    @Override
    public BigDecimal calcularDesconto(BigDecimal valorCompra) {
        return valorCompra.multiply(new BigDecimal("0.05"));
    }
}
