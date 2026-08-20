import java.math.BigDecimal;

public class DescontoPremium implements RegraDesconto {
    @Override
    public BigDecimal calcularDesconto(BigDecimal valorCompra) {
        return valorCompra.multiply(new BigDecimal("0.10"));
    }
}



// Estou criando uma classe pública chamada DescontoPremium, e ela promete seguir a interface RegraDesconto



/*Essa classe implementa RegraDesconto, então é obrigada a ter calcularDesconto. Dentro desse método, ela retorna 10% do valor da compra. */



/*@Override: Ela serve para dizer que esse método veio de uma interface ou de uma classe mãe, e eu estou escrevendo ele aqui.
Ou Seja @Override é uma anotação.
 */