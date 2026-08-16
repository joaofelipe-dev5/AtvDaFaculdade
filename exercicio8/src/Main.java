import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Funcionario> funcionarios = List.of(
                new Funcionario("Ana", 4500.00, "Financeiro"),
                new Funcionario("Carlos", 6200.00, "TI"),
                new Funcionario("Beatriz", 5100.00, "RH"),
                new Funcionario("Daniel", 5100.00, "TI"),
                new Funcionario("Eduarda", 3900.00, "Financeiro")
        );

        exibir("Nome (ordenação natural)", funcionarios, null);
        exibir("Salário crescente", funcionarios,
                ComparadoresFuncionario.POR_SALARIO_CRESCENTE);
        exibir("Salário decrescente", funcionarios,
                ComparadoresFuncionario.POR_SALARIO_DECRESCENTE);
        exibir("Setor (e nome em caso de empate)", funcionarios,
                ComparadoresFuncionario.POR_SETOR);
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
