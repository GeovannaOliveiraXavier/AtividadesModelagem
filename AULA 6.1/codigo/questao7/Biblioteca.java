import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

// Raiz do agregado: cadastrar, emprestar e devolver livro é sempre pela Biblioteca
public class Biblioteca {

    private final String nome;
    private final Map<ISBN, Livro> acervo = new LinkedHashMap<>();

    public Biblioteca(String nome) {
        this.nome = nome;
    }

    public void cadastrarLivro(ISBN isbn, String titulo) {
        if (acervo.containsKey(isbn)) {
            throw new IllegalStateException("Já existe livro com o ISBN " + isbn.codigo());
        }
        acervo.put(isbn, new Livro(isbn, titulo));
    }

    public void emprestar(ISBN isbn) {
        buscar(isbn).marcarEmprestado();
    }

    public void devolver(ISBN isbn) {
        buscar(isbn).marcarDevolvido();
    }

    public long quantidadeDisponivel() {
        return acervo.values().stream().filter(l -> !l.isEmprestado()).count();
    }

    private Livro buscar(ISBN isbn) {
        Livro livro = acervo.get(isbn);
        if (livro == null) throw new IllegalArgumentException("Livro não encontrado: " + isbn.codigo());
        return livro;
    }

    public Collection<Livro> getAcervo() {
        return Collections.unmodifiableCollection(acervo.values());
    }

    public String getNome() {
        return nome;
    }
}
