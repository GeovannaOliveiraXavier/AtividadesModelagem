import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.Objects;

// Value Object Senha: a senha em texto nunca fica guardada, só o hash
public final class Senha {

    private final String hash;

    private Senha(String hash) {
        this.hash = hash;
    }

    // cria a partir da senha digitada pelo usuário
    public static Senha criar(String textoPuro) {
        if (textoPuro == null || textoPuro.length() < 8) {
            throw new IllegalArgumentException("Senha deve ter no mínimo 8 caracteres");
        }
        return new Senha(gerarHash(textoPuro));
    }

    // confere uma tentativa de login comparando os hashes
    public boolean confere(String tentativa) {
        return tentativa != null && hash.equals(gerarHash(tentativa));
    }

    public String getHash() {
        return hash;
    }

    private static String gerarHash(String texto) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] bytes = md.digest(texto.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(bytes);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 não disponível", e);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Senha)) return false;
        return hash.equals(((Senha) o).hash);
    }

    @Override
    public int hashCode() {
        return Objects.hash(hash);
    }

    // não mostra nada da senha no toString
    @Override
    public String toString() {
        return "Senha[****]";
    }
}
