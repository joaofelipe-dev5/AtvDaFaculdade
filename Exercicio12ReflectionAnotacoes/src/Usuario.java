@Tabela(nome = "usuarios")
public class Usuario {
    @Coluna(nome = "nome")
    private final String nome;

    @Coluna(nome = "idade")
    private final int idade;

    @Coluna(nome = "email")
    private final String email;

    @Coluna(nome = "ativo")
    private final boolean ativo;

    private final String observacaoInterna;

    public Usuario(String nome, int idade, String email, boolean ativo,
                   String observacaoInterna) {
        this.nome = nome;
        this.idade = idade;
        this.email = email;
        this.ativo = ativo;
        this.observacaoInterna = observacaoInterna;
    }
}
