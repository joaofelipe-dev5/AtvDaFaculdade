public class ClienteComum extends Cliente {
    public ClienteComum(int id, String nome, String email) {
        super(id, nome, email);
    }

    @Override
    public String getTipo() {
        return "Comum";
    }

    @Override
    public RegraDesconto getRegraDesconto() {
        return new DescontoClienteComum();
    }
}

