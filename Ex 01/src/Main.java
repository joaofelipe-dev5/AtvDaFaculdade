public class Main {
    public static void main(String[] args) {
        /*
         * O erro no main acontecia porque o metodo estava fora da classe Main.
         * Em Java, todo metodo precisa ficar dentro de uma classe.
         *
         * Outro problema era este:
         * new Autor("Machado de Assis", autor)
         *
         * A variavel autor ainda nao existia naquele momento, entao ela nao podia
         * ser passada para o construtor. Agora o Autor recebe apenas o nome.
         */
        Autor autor = new Autor("Machado de Assis");

        Livro livro = new Livro("Dom Casmurro", autor);
        Livro livro2 = new Livro("Memórias Póstumas de Brás Cubas", autor);

        Usuario usuario = new Usuario("Emanuel");

        usuario.realizarEmprestimo(livro);
        usuario.realizarEmprestimo(livro2);

        System.out.println("Usuario: " + usuario.getNome());
        System.out.println("Autor: " + autor.getNome());
        System.out.println("Livro 1: " + livro.getTitulo() + " | disponivel: " + livro.isDisponivel());
        System.out.println("Livro 2: " + livro2.getTitulo() + " | disponivel: " + livro2.isDisponivel());

        usuario.devolverLivro(livro);

        System.out.println("Livro 1 depois da devolucao: " + livro.isDisponivel());
    }
}
