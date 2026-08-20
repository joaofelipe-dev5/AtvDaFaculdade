import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o nome completo da classe (ex.: Produto ou java.lang.String): ");
        String nomeClasse = scanner.nextLine();

        System.out.println();
        InspetorDeClasses.inspecionar(nomeClasse);

        scanner.close();
    }
}
