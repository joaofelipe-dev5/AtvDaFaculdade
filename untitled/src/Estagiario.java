public class Estagiario extends Funcionario{
    private final double Vale;
    public Estagiario(String nome, Double SalarioBase,double Vale) {
        super(nome, SalarioBase);
        this.Vale = Vale;
    }
    @Override
    public Double CalcularRemuneracao() {
        return Vale + SalarioBase;
    }
}
