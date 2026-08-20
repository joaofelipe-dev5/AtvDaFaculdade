public class Desenvolvedor extends Funcionario{
    private final int HorasExtras;
    private final double ValorHoraExtra;

    public Desenvolvedor(String nome, Double SalarioBase,int HorasExtras, double ValorHoraExtra) {
        super(nome, SalarioBase);
        this.HorasExtras = HorasExtras;
        this.ValorHoraExtra = ValorHoraExtra;
    }

    @Override
    // Sobrescrita: salário-base mais horas extras.
    public Double CalcularRemuneracao() {
        return SalarioBase + (HorasExtras * ValorHoraExtra);
    }
}
