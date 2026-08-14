package PACKAGE_NAME;

    public Desenvolvedor(String nome, Double SalarioBase,int HorasExtras, double ValorHoraExtra) {
        super(nome, SalarioBase);
        this.HorasExtras = HorasExtras;
        this.ValorHoraExtra = ValorHoraExtra;
    }

    @Override
    public Double CalcularRemuneracao() {
        return SalarioBase + (HorasExtras * ValorHoraExtra);
    }
}
