/** Classe base abstrata: toda subclasse deve definir sua remuneração. */
abstract class Funcionario {
    protected final Double SalarioBase;
    protected final String Nome;
    public Funcionario(String nome, Double SalarioBase){
        this.Nome = nome;
        this.SalarioBase = SalarioBase;
    }
    /** Método polimórfico, sobrescrito por cada tipo de funcionário. */
    public abstract Double CalcularRemuneracao();
    public Double getSalarioBase() {
        return SalarioBase;
    }
    public String getNome() {
        return Nome;
    }

    @Override
    public String toString() {
        return String.format("%s{Nome='%s', Remuneracao=R$ %.2f}",
                getClass().getSimpleName(), Nome, CalcularRemuneracao());
    }
}
