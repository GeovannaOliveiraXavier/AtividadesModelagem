public class Usuario {

    private final String matricula;
    private final String nome;
    private final TipoUsuario tipo;
    private boolean temMulta;
    private boolean bloqueado;

    public Usuario(String matricula, String nome, TipoUsuario tipo) {
        this.matricula = matricula;
        this.nome = nome;
        this.tipo = tipo;
    }

    // situação regular = sem multa pendente e sem bloqueio
    public boolean estaRegular() {
        return !temMulta && !bloqueado;
    }

    public void registrarMulta() {
        temMulta = true;
    }

    public void pagarMulta() {
        temMulta = false;
    }

    public void bloquear() {
        bloqueado = true;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getNome() {
        return nome;
    }

    public TipoUsuario getTipo() {
        return tipo;
    }
}
