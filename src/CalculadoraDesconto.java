import java.math.BigDecimal;
import java.util.List;

public class CalculadoraDesconto {
    private List<RegraDesconto> regras;


    // Guarda a lista de regras que a calculadora vai usar.

    public CalculadoraDesconto(List<RegraDesconto> regras) {
        this.regras = regras;

    }
    // Calcula o total de desconto somando todas as regras da lista.
    // Começa o total em zero para depois somar cada desconto.
    //Para cada regra de desconto dentro da lista regras, execute o bloco.

    // RegraDesconto: tipo de cada regra da lista.
    // regra: variável temporária que pega uma regra por vez.
    // regras: lista completa com todas as regras de desconto.

    // Calcula o desconto da regra atual usando o valor da compra.
    // Soma esse desconto ao total acumulado.

    public BigDecimal calcularTotalDesconto(BigDecimal valorCompra){
     BigDecimal totalDesconto = BigDecimal.ZERO;
     for(RegraDesconto regra: regras){
         totalDesconto = totalDesconto.add(regra.calcularDesconto(valorCompra));
     }
     return totalDesconto; //retorna o total depois de somar todos os descontos.
    }
    public BigDecimal calcularValorFinal(BigDecimal valorCompra){
        return valorCompra.subtract(calcularTotalDesconto(valorCompra));
    }

}


