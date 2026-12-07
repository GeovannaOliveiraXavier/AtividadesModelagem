import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

// Raiz do agregado: tudo que mexe nas reservas passa pelo Voo
// assim a regra de lotação fica num lugar só
public class Voo {

    private final String codigoVoo;   // ex.: "G3 1234"
    private final String origem;
    private final String destino;
    private final LocalDateTime partida;
    private final int capacidade;
    private final List<Reserva> reservas = new ArrayList<>();

    public Voo(String codigoVoo, String origem, String destino, LocalDateTime partida, int capacidade) {
        if (capacidade <= 0) throw new IllegalArgumentException("Capacidade tem que ser maior que zero");
        this.codigoVoo = codigoVoo;
        this.origem = origem;
        this.destino = destino;
        this.partida = partida;
        this.capacidade = capacidade;
    }

    public UUID reservar(Passageiro passageiro, String assento) {
        boolean assentoOcupado = reservas.stream()
                .anyMatch(r -> r.getAssento().equals(assento) && r.getStatus() != StatusReserva.CANCELADA);
        if (assentoOcupado) {
            throw new IllegalStateException("Assento " + assento + " já está reservado");
        }
        Reserva reserva = new Reserva(passageiro, assento);
        reservas.add(reserva);
        return reserva.getCodigo();
    }

    // invariante: só confirma se o voo não estiver lotado
    public void confirmarReserva(UUID codigoReserva) {
        if (estaLotado()) {
            throw new IllegalStateException("Voo " + codigoVoo + " lotado. Reserva não pode ser confirmada");
        }
        buscar(codigoReserva).confirmar();
    }

    public void cancelarReserva(UUID codigoReserva) {
        buscar(codigoReserva).cancelar();
    }

    public boolean estaLotado() {
        return quantidadeConfirmadas() >= capacidade;
    }

    public long quantidadeConfirmadas() {
        return reservas.stream().filter(r -> r.getStatus() == StatusReserva.CONFIRMADA).count();
    }

    private Reserva buscar(UUID codigo) {
        return reservas.stream()
                .filter(r -> r.getCodigo().equals(codigo))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Reserva não encontrada neste voo"));
    }

    // quem está fora só consegue ler a lista, não alterar
    public List<Reserva> getReservas() {
        return Collections.unmodifiableList(reservas);
    }

    public String getCodigoVoo() {
        return codigoVoo;
    }

    @Override
    public String toString() {
        return "Voo " + codigoVoo + " " + origem + " -> " + destino + " em " + partida
                + " (" + quantidadeConfirmadas() + "/" + capacidade + " confirmados)";
    }
}
