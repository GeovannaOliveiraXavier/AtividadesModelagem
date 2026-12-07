import java.util.UUID;

// Entidade interna do agregado: só o Voo cria e muda a Reserva
// por isso o construtor e os métodos de mudança não são public
public class Reserva {

    private final UUID codigo;
    private final Passageiro passageiro;
    private final String assento;
    private StatusReserva status;

    Reserva(Passageiro passageiro, String assento) {
        this.codigo = UUID.randomUUID();
        this.passageiro = passageiro;
        this.assento = assento;
        this.status = StatusReserva.PENDENTE;
    }

    void confirmar() {
        if (status != StatusReserva.PENDENTE) {
            throw new IllegalStateException("Só reserva pendente pode ser confirmada");
        }
        status = StatusReserva.CONFIRMADA;
    }

    void cancelar() {
        status = StatusReserva.CANCELADA;
    }

    public UUID getCodigo() {
        return codigo;
    }

    public Passageiro getPassageiro() {
        return passageiro;
    }

    public String getAssento() {
        return assento;
    }

    public StatusReserva getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return passageiro.nome() + " | assento " + assento + " | " + status;
    }
}
