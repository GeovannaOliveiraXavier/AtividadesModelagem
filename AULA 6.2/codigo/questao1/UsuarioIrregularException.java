public class UsuarioIrregularException extends RuntimeException {
    public UsuarioIrregularException(String nome) {
        super("Usuário em situação irregular (multa ou bloqueio): " + nome);
    }
}
