public class ClienteCorporativo extends Cliente {
    public ClienteCorporativo(int id, String nome, String email) {
        super(id, nome, email);
    }

    @Override
    public String getTipo() {
        return "Corporativo";
    }

    @Override
    public RegraDesconto getRegraDesconto() {
        return new DescontoClienteCorporativo();
    }
}

