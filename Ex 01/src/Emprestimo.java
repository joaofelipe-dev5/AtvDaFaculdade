public class Emprestimo {
    private Usuario usuario;
    private Livro livro;
    private boolean ativo;

    public Emprestimo(Usuario usuario, Livro livro) {
        if(usuario == null){
            throw new IllegalArgumentException("Usuário inválido");
        }
        if(livro == null){
            throw new IllegalArgumentException("Livro inválido");
        }
        this.usuario = usuario;
        this.livro = livro;

        livro.emprestar();
        ativo = true;
    }
    public Usuario getUsuario() {
        return usuario;
    }
    public Livro getLivro() {
        return livro;
    }
    public boolean isAtivo() {
        return ativo;
    }
    public void devolver() {
        if (!ativo){
            throw new IllegalStateException("Empréstimo já foi devolvido.");
        }
        livro.devolver();
        ativo = false;
    }

}
