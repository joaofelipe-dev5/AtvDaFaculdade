public class ClientePremium extends Cliente {
    public ClientePremium(int id, String nome, String email) {
        super(id, nome, email);
    }

    @Override
    public String getTipo() {
        return "Premium";
    }

    @Override
    public RegraDesconto getRegraDesconto() {
        return new DescontoClientePremium();
    }
}

