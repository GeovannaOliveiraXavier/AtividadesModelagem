import java.util.List;
import java.util.Objects;

// Entidade Livro: a identidade é o ISBN, os outros dados podem mudar (ex.: nova edição do cadastro)
public class Livro {

    private final String isbn; // identidade, nunca muda
    private String titulo;
    private String subtitulo;
    private List<String> autores; // no formato "SOBRENOME, Nome"
    private int edicao;
    private String local;
    private String editora;
    private int ano;

    public Livro(String isbn, String titulo, String subtitulo, List<String> autores,
                 int edicao, String local, String editora, int ano) {
        this.isbn = validarIsbn(isbn);
        this.titulo = Objects.requireNonNull(titulo, "título obrigatório");
        this.subtitulo = subtitulo;
        if (autores == null || autores.isEmpty()) {
            throw new IllegalArgumentException("Livro precisa de pelo menos um autor");
        }
        this.autores = List.copyOf(autores);
        this.edicao = edicao;
        this.local = local;
        this.editora = editora;
        this.ano = ano;
    }

    // aceita ISBN-10 ou ISBN-13, com ou sem hífen, e confere o dígito verificador
    private static String validarIsbn(String isbn) {
        if (isbn == null) {
            throw new IllegalArgumentException("ISBN não pode ser nulo");
        }
        String limpo = isbn.replace("-", "").replace(" ", "").toUpperCase();

        if (limpo.matches("\\d{13}") && isbn13Valido(limpo)) {
            return limpo;
        }
        if (limpo.matches("\\d{9}[\\dX]") && isbn10Valido(limpo)) {
            return limpo;
        }
        throw new IllegalArgumentException("ISBN inválido: " + isbn);
    }

    // ISBN-13: pesos 1 e 3 alternados, a soma tem que ser múltiplo de 10
    private static boolean isbn13Valido(String isbn) {
        int soma = 0;
        for (int i = 0; i < 13; i++) {
            int digito = isbn.charAt(i) - '0';
            soma += (i % 2 == 0) ? digito : digito * 3;
        }
        return soma % 10 == 0;
    }

    // ISBN-10: pesos de 10 até 1, a soma tem que ser múltiplo de 11 (X vale 10)
    private static boolean isbn10Valido(String isbn) {
        int soma = 0;
        for (int i = 0; i < 10; i++) {
            char c = isbn.charAt(i);
            int valor = (c == 'X') ? 10 : c - '0';
            soma += valor * (10 - i);
        }
        return soma % 11 == 0;
    }

    // regra de negócio: citação em formato ABNT (NBR 6023)
    // SOBRENOME, Nome. Título: subtítulo. 2. ed. Local: Editora, ano.
    public String citacao() {
        StringBuilder sb = new StringBuilder();

        // até 3 autores vão todos separados por ";", mais que isso usa o primeiro + et al.
        if (autores.size() <= 3) {
            sb.append(String.join("; ", autores));
        } else {
            sb.append(autores.get(0)).append(" et al");
        }
        sb.append(". ");

        sb.append(titulo);
        if (subtitulo != null && !subtitulo.isBlank()) {
            sb.append(": ").append(subtitulo);
        }
        sb.append(". ");

        // a 1ª edição não é indicada
        if (edicao > 1) {
            sb.append(edicao).append(". ed. ");
        }
        sb.append(local).append(": ").append(editora).append(", ").append(ano).append(".");
        return sb.toString();
    }

    public void atualizarEditora(String novaEditora, String novoLocal) {
        this.editora = Objects.requireNonNull(novaEditora);
        this.local = Objects.requireNonNull(novoLocal);
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    // entidade: compara só pelo ISBN
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Livro)) return false;
        return isbn.equals(((Livro) o).isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isbn);
    }
}
