import java.math.BigDecimal;

public interface RegraDesconto {
    String getNome();

    BigDecimal calcularDesconto(BigDecimal valorCompra);
}
