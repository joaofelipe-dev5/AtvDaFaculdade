import java.util.Comparator;

public final class ComparadoresFuncionario {
    private ComparadoresFuncionario() {
    }

    // Comparators são estratégias externas: criam critérios sem mudar Funcionario.
    public static final Comparator<Funcionario> POR_SALARIO_CRESCENTE =
            Comparator.comparingDouble(Funcionario::getSalario);

    public static final Comparator<Funcionario> POR_SALARIO_DECRESCENTE =
            POR_SALARIO_CRESCENTE.reversed();

    public static final Comparator<Funcionario> POR_SETOR =
            Comparator.comparing(Funcionario::getSetor, String.CASE_INSENSITIVE_ORDER)
                    .thenComparing(Funcionario::getNome, String.CASE_INSENSITIVE_ORDER);
}
