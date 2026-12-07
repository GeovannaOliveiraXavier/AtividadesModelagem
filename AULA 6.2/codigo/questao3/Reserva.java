import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

// Raiz do agregado Reserva: quando a reserva é confirmada ela registra o evento
public class Reserva {

    private final UUID id;
    private final String clienteId;
    private final int numeroQuarto;
    private final LocalDate dataEntrada;
    private final LocalDate dataSaida;
    private final BigDecimal valorDiaria;
    private boolean confirmada;
    private final List<DomainEvent> eventos = new ArrayList<>();

    public Reserva(String clienteId, int numeroQuarto, LocalDate dataEntrada, LocalDate dataSaida, BigDecimal valorDiaria) {
        if (!dataSaida.isAfter(dataEntrada)) {
            throw new IllegalArgumentException("Saída tem que ser depois da entrada");
        }
        this.id = UUID.randomUUID();
        this.clienteId = clienteId;
        this.numeroQuarto = numeroQuarto;
        this.dataEntrada = dataEntrada;
        this.dataSaida = dataSaida;
        this.valorDiaria = valorDiaria;
    }

    public BigDecimal custoTotal() {
        long diarias = ChronoUnit.DAYS.between(dataEntrada, dataSaida);
        return valorDiaria.multiply(BigDecimal.valueOf(diarias));
    }

    // gera a confirmação e guarda o evento para ser publicado depois
    public ReservaConfirmada confirmar() {
        if (confirmada) {
            throw new IllegalStateException("Reserva já foi confirmada");
        }
        confirmada = true;
        ReservaConfirmada evento = new ReservaConfirmada(
                id, clienteId, dataEntrada, dataSaida, custoTotal(), LocalDateTime.now());
        eventos.add(evento);
        return evento;
    }

    // quem salva a reserva pega os eventos e publica (ex.: e-mail para o cliente, governança do hotel)
    public List<DomainEvent> retirarEventos() {
        List<DomainEvent> copia = List.copyOf(eventos);
        eventos.clear();
        return copia;
    }

    public UUID getId() {
        return id;
    }
}
