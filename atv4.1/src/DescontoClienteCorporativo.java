import java.math.BigDecimal;

public class DescontoClienteCorporativo implements RegraDesconto {
    @Override
    public String getNome() {
        return "Cliente corporativo - 15%";
    }

    @Override
    public BigDecimal calcularDesconto(BigDecimal valorCompra) {
        return valorCompra.multiply(new BigDecimal("0.15"));
    }
}
