import java.math.BigDecimal;
import java.math.RoundingMode;

// Value Object Dinheiro (valor + moeda), usado pelo conversor
public record Dinheiro(BigDecimal valor, String moeda) {
    public Dinheiro {
        if (valor == null || valor.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Valor inválido");
        }
        if (moeda == null || !moeda.matches("[A-Z]{3}")) {
            throw new IllegalArgumentException("Moeda deve ter código de 3 letras (ex.: BRL)");
        }
        valor = valor.setScale(2, RoundingMode.HALF_EVEN);
    }

    @Override
    public String toString() {
        return moeda + " " + valor;
    }
}
