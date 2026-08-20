public class Controlador {
    @Inject
    private Servico servico;

    public void executar() {
        System.out.println("Controlador chamou o servico:");
        System.out.println(servico.processar());
    }
}
