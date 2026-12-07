import java.time.LocalDate;

public class TesteQuestao1 {
    public static void main(String[] args) {
        ServicoEmprestimo servico = new ServicoEmprestimo();
        LocalDate hoje = LocalDate.of(2026, 12, 7);

        Livro ddd = new Livro("9788550819686", "Aprenda Domain-Driven Design");
        Livro arq = new Livro("9788550819891", "Arquitetura de software: as partes difíceis");
        Usuario aluna = new Usuario("32421BSI006", "Geovanna", TipoUsuario.ALUNO_GRADUACAO);
        Usuario prof = new Usuario("P001", "Victor", TipoUsuario.PROFESSOR);

        System.out.println(servico.emprestarLivro(ddd, aluna, hoje));
        System.out.println(servico.emprestarLivro(arq, prof, hoje));

        try {
            servico.emprestarLivro(ddd, prof, hoje);
        } catch (LivroIndisponivelException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }

        Usuario comMulta = new Usuario("12345", "Carlos", TipoUsuario.ALUNO_POS);
        comMulta.registrarMulta();
        ddd.marcarDevolvido();
        try {
            servico.emprestarLivro(ddd, comMulta, hoje);
        } catch (UsuarioIrregularException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }
    }
}
