import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

// Evento de Domínio: fato que já aconteceu, por isso o nome no passado e o record (imutável)
public record ReservaConfirmada(
        UUID reservaId,
        String clienteId,
        LocalDate dataEntrada,
        LocalDate dataSaida,
        BigDecimal custoTotal,
        LocalDateTime ocorridoEm) implements DomainEvent {
}
