
public class Livro {
    private String titulo;
    private Autor autor;
    private boolean disponivel;

    public Livro(String titulo, Autor autor) {
        if(titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("Titulo invalido");
        }
        if(autor == null) {
            throw new IllegalArgumentException("Autor invalido");
        }
        this.titulo = titulo;
        this.autor = autor;
        this.disponivel = true;
    }
    public String getTitulo() {
        return titulo;
    }
    public Autor getAutor() {
        return autor;
    }
    public boolean isDisponivel() {
        return disponivel;
    }
    public void emprestar() {
        if(!disponivel) {
            throw new IllegalStateException("Livro indisponivel.");
        }
        disponivel = false;
    }
    public void devolver() {
        disponivel = true;
    }

}
