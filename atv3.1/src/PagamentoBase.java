public abstract class PagamentoBase implements Pagamento {
    protected double valor;

    public PagamentoBase(double valor) {
        this.valor = valor;
    }

    public double getValorTotal() {
        return valor + calcularTaxa();
    }
}