import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

// Entidade ReservaHotel: identidade é um UUID gerado na criação
public class ReservaHotel {

    private final UUID id;
    private final String hospede;
    private final int numeroQuarto;
    private LocalDate dataEntrada;
    private LocalDate dataSaida;
    private StatusReserva status;

    public ReservaHotel(String hospede, int numeroQuarto, LocalDate dataEntrada, LocalDate dataSaida) {
        this.id = UUID.randomUUID();
        this.hospede = Objects.requireNonNull(hospede);
        this.numeroQuarto = numeroQuarto;
        validarDatas(dataEntrada, dataSaida);
        this.dataEntrada = dataEntrada;
        this.dataSaida = dataSaida;
        this.status = StatusReserva.CONFIRMADA;
    }

    private void validarDatas(LocalDate entrada, LocalDate saida) {
        if (entrada == null || saida == null || !saida.isAfter(entrada)) {
            throw new IllegalArgumentException("Data de saída tem que ser depois da entrada");
        }
    }

    public void fazerCheckIn() {
        if (status != StatusReserva.CONFIRMADA) {
            throw new IllegalStateException("Check-in só é feito em reserva confirmada. Status atual: " + status);
        }
        status = StatusReserva.CHECK_IN_REALIZADO;
    }

    public void fazerCheckOut() {
        if (status != StatusReserva.CHECK_IN_REALIZADO) {
            throw new IllegalStateException("Não dá para fazer check-out sem check-in");
        }
        status = StatusReserva.CHECK_OUT_REALIZADO;
    }

    // regra pedida: depois do check-in não pode mais cancelar
    public void cancelar() {
        if (status == StatusReserva.CHECK_IN_REALIZADO || status == StatusReserva.CHECK_OUT_REALIZADO) {
            throw new IllegalStateException("Reserva não pode ser cancelada após o check-in");
        }
        if (status == StatusReserva.CANCELADA) {
            throw new IllegalStateException("Reserva já está cancelada");
        }
        status = StatusReserva.CANCELADA;
    }

    // mudar as datas também só antes do check-in
    public void alterarDatas(LocalDate novaEntrada, LocalDate novaSaida) {
        if (status != StatusReserva.CONFIRMADA) {
            throw new IllegalStateException("Só dá para alterar datas de reserva confirmada");
        }
        validarDatas(novaEntrada, novaSaida);
        this.dataEntrada = novaEntrada;
        this.dataSaida = novaSaida;
    }

    public UUID getId() {
        return id;
    }

    public StatusReserva getStatus() {
        return status;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ReservaHotel)) return false;
        return id.equals(((ReservaHotel) o).id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Reserva " + id + " | " + hospede + " | quarto " + numeroQuarto
                + " | " + dataEntrada + " a " + dataSaida + " | " + status;
    }
}
