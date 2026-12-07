import java.time.LocalDate;

// Serviço de Domínio: emprestar envolve Livro, Usuario e Emprestimo ao mesmo tempo,
// então a operação não pertence a nenhum deles sozinho
// não tem atributo de estado, tudo vem por parâmetro
public class ServicoEmprestimo {

    public Emprestimo emprestarLivro(Livro livro, Usuario usuario, LocalDate dataEmprestimo) {
        if (!usuario.estaRegular()) {
            throw new UsuarioIrregularException(usuario.getNome());
        }
        if (!livro.estaDisponivel()) {
            throw new LivroIndisponivelException(livro.getTitulo());
        }

        // prazo depende do tipo do usuário
        LocalDate devolucao = dataEmprestimo.plusDays(usuario.getTipo().getDiasDePrazo());

        livro.marcarEmprestado(); // delega a mudança de estado para a entidade
        return new Emprestimo(livro, usuario, dataEmprestimo, devolucao);
    }
}
