import java.time.LocalDate;

public class TesteQuestao5 {
    public static void main(String[] args) {
        ReservaHotel r1 = new ReservaHotel("Geovanna", 102, LocalDate.of(2026, 12, 20), LocalDate.of(2026, 12, 23));
        System.out.println(r1);
        r1.cancelar();
        System.out.println("Cancelada antes do check-in: " + r1.getStatus());

        ReservaHotel r2 = new ReservaHotel("Maria", 205, LocalDate.of(2026, 12, 20), LocalDate.of(2026, 12, 22));
        r2.fazerCheckIn();
        try {
            r2.cancelar();
        } catch (IllegalStateException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }
        System.out.println("r1 igual a r2? " + r1.equals(r2));
    }
}
