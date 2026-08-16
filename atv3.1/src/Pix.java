public class Pix extends PagamentoBase {
    private String chavePix;

    public Pix(double valor, String chavePix) {
        super(valor);
        this.chavePix = chavePix;
    }

    @Override
    public boolean validar() {
        return chavePix != null && !chavePix.isBlank();
    }

    @Override
    public double calcularTaxa() {
        return 0.0;
    }

    @Override
    public void processar() {
        System.out.printf("[PIX] Chave: %s | Valor: R$ %.2f | Taxa: R$ 0,00 | Total: R$ %.2f%n",
                chavePix, valor, getValorTotal());
    }
}