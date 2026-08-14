import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private String nome;
    private List<Emprestimo> emprestimos;

    public Usuario(String nome) {
        if(nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome invalido.");
        }
        this.nome = nome;
        this.emprestimos = new ArrayList<>();
    }
    public String getNome() {
        return nome;
    }
    public void realizarEmprestimo(Livro livro) {
        if (emprestimos.size() >= 3) {
            throw new IllegalArgumentException("Usuario já posssui 3 empréstimos ativos.");
        }
        Emprestimo emprestimo = new Emprestimo(this, livro);
        emprestimos.add(emprestimo);
    }

    public void devolverLivro(Livro livro) {
        for (Emprestimo emprestimo : emprestimos) {
            if (emprestimo.getLivro() == livro) {
                emprestimo.devolver();
                emprestimos.remove(emprestimo);
                return;
            }
        }
        throw new IllegalStateException("Este livro não está emprestado para este usuário.");
    }
    public List<Emprestimo> getEmprestimos(){
        return emprestimos;
    }
}
