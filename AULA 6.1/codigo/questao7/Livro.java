// Entidade interna do agregado Biblioteca
// construtor e métodos de empréstimo sem "public": de fora do pacote ninguém empresta direto
public class Livro {

    private final ISBN isbn;
    private final String titulo;
    private boolean emprestado;

    Livro(ISBN isbn, String titulo) {
        this.isbn = isbn;
        this.titulo = titulo;
    }

    void marcarEmprestado() {
        if (emprestado) throw new IllegalStateException("Livro já está emprestado: " + titulo);
        emprestado = true;
    }

    void marcarDevolvido() {
        if (!emprestado) throw new IllegalStateException("Livro não está emprestado: " + titulo);
        emprestado = false;
    }

    public ISBN getIsbn() {
        return isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isEmprestado() {
        return emprestado;
    }
}
