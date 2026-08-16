import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IllegalAccessException {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o nome: ");
        String nome = scanner.nextLine();

        System.out.print("Digite a idade: ");
        int idade = Integer.parseInt(scanner.nextLine());

        System.out.print("Digite o e-mail (ou deixe vazio para NULL): ");
        String email = scanner.nextLine();
        if (email.isBlank()) {
            email = null;
        }

        System.out.print("O usuario esta ativo? (true/false): ");
        boolean ativo = Boolean.parseBoolean(scanner.nextLine());

        Usuario usuario = new Usuario(nome, idade, email, ativo,
                "Este campo nao sera enviado ao banco");

        String sql = GeradorSQL.gerarInsert(usuario);
        System.out.println("\nSQL gerado:");
        System.out.println(sql);

        scanner.close();
    }
}
