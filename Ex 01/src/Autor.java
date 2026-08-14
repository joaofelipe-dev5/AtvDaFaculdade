public class Autor {
    private String nome;

    public Autor(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome invalido.");
        }
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }
}
