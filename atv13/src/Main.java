import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        EntityManager<Usuario> em = new EntityManager<>();

        System.out.println("=== TESTE MINI ORM (GENERICS + REFLECTION) ===");

        System.out.print("ID do Usuário (número): ");
        Long id = scanner.nextLong();
        scanner.nextLine();

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        Usuario u1 = new Usuario(id, nome, email);
        System.out.println("\n--- Operação 1: SAVE ---");
        em.save(u1);

        System.out.println("\n--- Operação 2: FIND BY ID ---");
        Usuario buscado = em.findById(Usuario.class, id);
        System.out.println("Objeto recuperado do banco: " + buscado);

        System.out.println("\n--- Operação 3: DELETE ---");
        em.delete(u1);

        System.out.println("\n--- Verificação pós-delete ---");
        Usuario posDelete = em.findById(Usuario.class, id);
        System.out.println("Busca após delete: " + posDelete);

        scanner.close();
    }
}