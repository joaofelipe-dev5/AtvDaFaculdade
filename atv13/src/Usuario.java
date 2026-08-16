@Entidade(tabela = "usuarios")
public class Usuario {

    @Id
    @Coluna(nome = "id_usuario")
    private Long id;

    @Coluna(nome = "nome_completo")
    private String nome;

    @Coluna(nome = "email")
    private String email;

    public Usuario() {}

    public Usuario(Long id, String nome, String email) {
        this.id = id;
        this.nome = nome;
        this.email = email;
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public String getEmail() { return email; }

    @Override
    public String toString() {
        return "Usuario [id=" + id + ", nome=" + nome + ", email=" + email + "]";
    }
}