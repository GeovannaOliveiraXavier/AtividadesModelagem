import java.time.LocalDateTime;
import java.util.UUID;

public class TesteQuestao6 {
    public static void main(String[] args) {
        // voo pequeno com 2 lugares só para testar a lotação
        Voo voo = new Voo("G3 1234", "UDI", "GRU", LocalDateTime.of(2026, 12, 20, 8, 30), 2);

        UUID r1 = voo.reservar(new Passageiro("Geovanna", "MG-11.111.111"), "1A");
        UUID r2 = voo.reservar(new Passageiro("Ana", "MG-22.222.222"), "1B");
        UUID r3 = voo.reservar(new Passageiro("Carlos", "SP-33.333.333"), "2A");

        voo.confirmarReserva(r1);
        voo.confirmarReserva(r2);
        System.out.println(voo);

        try {
            voo.confirmarReserva(r3);
        } catch (IllegalStateException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }

        // cancelando uma, abre vaga e a terceira consegue confirmar
        voo.cancelarReserva(r2);
        voo.confirmarReserva(r3);
        System.out.println(voo);
        voo.getReservas().forEach(r -> System.out.println("  " + r));
    }
}
