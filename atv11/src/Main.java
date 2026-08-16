import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o nome da classe: ");
        String nomeClasse = scanner.nextLine();

        System.out.print("Digite o nome da pessoa: ");
        String nome = scanner.nextLine();

        System.out.print("Digite a idade da pessoa: ");
        int idade = scanner.nextInt();

        Pessoa p = (Pessoa) InstanciadorDinamico.instanciar(nomeClasse, nome, idade);

        if (p != null) {
            System.out.println("\nObjeto criado com sucesso:");
            p.exibir();
        }

        scanner.close();
    }
}