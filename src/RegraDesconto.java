import java.math.BigDecimal;

public interface RegraDesconto {
    BigDecimal calcularDesconto(BigDecimal valorCompra);
}
 // Essa linha acima obriga toda classe de desconto a ter um método que recebe o valor da compra e devolve o desconto !
