import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Funcionario> funcionarios = new ArrayList<>();

        System.out.print("Quantos funcionarios deseja cadastrar? ");
        int quantidade = Integer.parseInt(scanner.nextLine());

        for (int i = 1; i <= quantidade; i++) {
            System.out.println("\nFuncionario " + i + ":");

            System.out.print("Nome: ");
            String nome = scanner.nextLine();

            System.out.print("Salario: ");
            double salario = Double.parseDouble(scanner.nextLine().replace(",", "."));

            System.out.print("Setor: ");
            String setor = scanner.nextLine();

            funcionarios.add(new Funcionario(nome, salario, setor));
        }

        // null faz List.sort usar Comparable: a ordem natural por nome.
        exibir("Nome (ordenação natural)", funcionarios, null);
        // Os próximos usos demonstram cada Comparator alternativo.
        exibir("Salário crescente", funcionarios,
                ComparadoresFuncionario.POR_SALARIO_CRESCENTE);
        exibir("Salário decrescente", funcionarios,
                ComparadoresFuncionario.POR_SALARIO_DECRESCENTE);
        exibir("Setor (e nome em caso de empate)", funcionarios,
                ComparadoresFuncionario.POR_SETOR);

        scanner.close();
    }

    private static void exibir(String titulo, List<Funcionario> origem,
                               java.util.Comparator<Funcionario> comparador) {
        List<Funcionario> ordenados = new ArrayList<>(origem);
        ordenados.sort(comparador);

        System.out.println("\n--- " + titulo + " ---");
        ordenados.forEach(System.out::println);
    }

    /*
     * Use Comparable para a ordenação natural: um único critério principal e
     * permanente para a classe. Neste programa, esse critério é o nome do
     * funcionário, definido no método compareTo da classe Funcionario.
     *
     * Use Comparator para estratégias externas: critérios que podem mudar de
     * acordo com a necessidade do programa, como salário crescente, salário
     * decrescente ou setor. Assim, não é preciso mudar a classe Funcionario
     * sempre que for necessária uma nova forma de ordenar.
     */
}
