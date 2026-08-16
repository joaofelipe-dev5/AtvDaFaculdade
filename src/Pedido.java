public class Pedido {
    private int quantidade;
    private double valor;

    public Pedido(int quantidade, double valor) {
        this.quantidade = quantidade;
        this.valor = valor;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public double getValor() {
        return valor;
    }
}
