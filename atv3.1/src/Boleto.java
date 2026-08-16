public class Boleto extends PagamentoBase {
    private String codigoBarras;

    public Boleto(double valor, String codigoBarras) {
        super(valor);
        this.codigoBarras = codigoBarras;
    }

    @Override
    public boolean validar() {
        return codigoBarras != null && codigoBarras.length() == 3; // alterado para 3 dígitos
    }

    @Override
    public double calcularTaxa() {
        return 2.50;
    }

    @Override
    public void processar() {
        System.out.printf("[BOLETO] Valor: R$ %.2f | Taxa Fixa: R$ %.2f | Total: R$ %.2f%n",
                valor, calcularTaxa(), getValorTotal());
    }
}