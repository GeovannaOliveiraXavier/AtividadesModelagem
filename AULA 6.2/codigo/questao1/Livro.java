public class Livro {

    private final String isbn;
    private final String titulo;
    private boolean disponivel = true;

    public Livro(String isbn, String titulo) {
        this.isbn = isbn;
        this.titulo = titulo;
    }

    public boolean estaDisponivel() {
        return disponivel;
    }

    public void marcarEmprestado() {
        if (!disponivel) throw new LivroIndisponivelException(titulo);
        disponivel = false;
    }

    public void marcarDevolvido() {
        disponivel = true;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitulo() {
        return titulo;
    }
}
