public class Main {
    public static void main(String[] args) {
        Controlador controlador = Container.resolver(Controlador.class);
        controlador.executar();

        System.out.println();
        try {
            Container.resolver(ServicoDefeituoso.class);
        } catch (RuntimeException e) {
            System.out.println("Dependencia nao encontrada tratada -> " + e.getMessage());
        }
    }
}
