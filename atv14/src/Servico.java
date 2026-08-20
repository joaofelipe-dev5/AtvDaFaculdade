public class Servico {
    private final Repositorio repositorio;

    public Servico(Repositorio repositorio) {
        this.repositorio = repositorio;
    }

    public String processar() {
        return "Servico processou -> " + repositorio.buscar();
    }
}
