// Value Object E-mail no formato usuario@dominio
public record Email(String endereco) {

    // usuario e dominio: só letras, números, ponto e sublinhado
    private static final String FORMATO = "^[A-Za-z0-9._]+@[A-Za-z0-9._]+$";

    public Email {
        if (endereco == null || !endereco.contains("@")) {
            throw new IllegalArgumentException("E-mail precisa ter @");
        }
        if (!endereco.matches(FORMATO)) {
            throw new IllegalArgumentException("E-mail fora do formato usuario@dominio: " + endereco);
        }
        endereco = endereco.toLowerCase(); // Geo@UFU.br e geo@ufu.br são o mesmo e-mail
    }

    public String usuario() {
        return endereco.substring(0, endereco.indexOf('@'));
    }

    public String dominio() {
        return endereco.substring(endereco.indexOf('@') + 1);
    }
}
