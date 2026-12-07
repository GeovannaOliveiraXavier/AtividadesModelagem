import java.math.BigDecimal;
import java.time.LocalDateTime;

// Value Object interno da conta: registro de uma operação, não muda depois de criado
public record Movimentacao(String tipo, BigDecimal valor, LocalDateTime dataHora) {
}
