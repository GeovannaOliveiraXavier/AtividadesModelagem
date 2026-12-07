// cada tipo de usuário tem um prazo de devolução diferente
public enum TipoUsuario {
    ALUNO_GRADUACAO(7),
    ALUNO_POS(14),
    PROFESSOR(30);

    private final int diasDePrazo;

    TipoUsuario(int diasDePrazo) {
        this.diasDePrazo = diasDePrazo;
    }

    public int getDiasDePrazo() {
        return diasDePrazo;
    }
}
