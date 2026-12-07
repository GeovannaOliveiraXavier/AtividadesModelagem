import java.time.LocalDate;
import java.util.UUID;

// Entidade Emprestimo: criada pelo serviço quando o empréstimo dá certo
public class Emprestimo {

    private final UUID id;
    private final Livro livro;
    private final Usuario usuario;
    private final LocalDate dataEmprestimo;
    private final LocalDate dataDevolucaoPrevista;

    public Emprestimo(Livro livro, Usuario usuario, LocalDate dataEmprestimo, LocalDate dataDevolucaoPrevista) {
        this.id = UUID.randomUUID();
        this.livro = livro;
        this.usuario = usuario;
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucaoPrevista = dataDevolucaoPrevista;
    }

    public UUID getId() {
        return id;
    }

    public LocalDate getDataDevolucaoPrevista() {
        return dataDevolucaoPrevista;
    }

    @Override
    public String toString() {
        return "Empréstimo de \"" + livro.getTitulo() + "\" para " + usuario.getNome()
                + " em " + dataEmprestimo + ", devolver até " + dataDevolucaoPrevista;
    }
}
