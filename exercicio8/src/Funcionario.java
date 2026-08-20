/** Comparable define a ordenação natural escolhida: nome do funcionário. */
public class Funcionario implements Comparable<Funcionario> {
    private final String nome;
    private final double salario;
    private final String setor;

    public Funcionario(String nome, double salario, String setor) {
        this.nome = nome;
        this.salario = salario;
        this.setor = setor;
    }

    public String getNome() {
        return nome;
    }

    public double getSalario() {
        return salario;
    }

    public String getSetor() {
        return setor;
    }

    @Override
    // Usado por List.sort(null), como demonstrado em Main.
    public int compareTo(Funcionario outro) {
        return nome.compareToIgnoreCase(outro.nome);
    }

    @Override
    public String toString() {
        return String.format("%-10s | R$ %8.2f | %s", nome, salario, setor);
    }
}
