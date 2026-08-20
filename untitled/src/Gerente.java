public class Gerente extends Funcionario{
    private final Double Bonusporequipe;
    public Gerente(String nome, Double SalarioBase, Double Bonusporequipe) {
        super(nome, SalarioBase);
        this.Bonusporequipe = Bonusporequipe;
    }
    @Override
    // Sobrescrita: salário-base mais bônus por equipe.
    public Double CalcularRemuneracao() {
        return SalarioBase + Bonusporequipe;
    }
}
