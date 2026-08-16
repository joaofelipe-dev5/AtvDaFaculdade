import java.math.BigDecimal;

public class CampanhaAniversarioLoja implements RegraDesconto {
    @Override
    public String getNome() {
        return "Aniversario da loja - 8%";
    }

    @Override
    public BigDecimal calcularDesconto(BigDecimal valorCompra) {
        return valorCompra.multiply(new BigDecimal("0.08"));
    }
}
