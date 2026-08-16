public interface Pagamento {
    boolean validar();
    double calcularTaxa();
    void processar();
}