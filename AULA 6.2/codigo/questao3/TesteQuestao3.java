import java.math.BigDecimal;
import java.time.LocalDate;

public class TesteQuestao3 {
    public static void main(String[] args) {
        Reserva reserva = new Reserva("CLI-32421", 304,
                LocalDate.of(2026, 12, 20), LocalDate.of(2026, 12, 23), new BigDecimal("250.00"));

        ReservaConfirmada evento = reserva.confirmar();
        System.out.println("Evento gerado: " + evento);

        System.out.println("Eventos para publicar: " + reserva.retirarEventos().size());
        System.out.println("Depois de retirar: " + reserva.retirarEventos().size());

        try {
            reserva.confirmar();
        } catch (IllegalStateException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }
    }
}
