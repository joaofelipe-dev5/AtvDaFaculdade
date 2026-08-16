public class CartaoCredito extends PagamentoBase {
    private String numeroCartao;

    public CartaoCredito(double valor, String numeroCartao) {
        super(valor);
        this.numeroCartao = numeroCartao;
    }

    @Override
    public boolean validar() {
        return numeroCartao != null && numeroCartao.length() == 3; // aceita exatamente 3 dígitos
    }

    @Override
    public double calcularTaxa() {
        return valor * 0.03;
    }

    @Override
    public void processar() {
        System.out.printf("[CARTÃO CRÉDITO] Valor: R$ %.2f | Taxa (3%%): R$ %.2f | Total: R$ %.2f%n",
                valor, calcularTaxa(), getValorTotal());
    }
}