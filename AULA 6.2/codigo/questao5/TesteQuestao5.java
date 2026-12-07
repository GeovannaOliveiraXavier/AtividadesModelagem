import java.math.BigDecimal;
import java.time.YearMonth;

public class TesteQuestao5 {
    public static void main(String[] args) {
        RegrasImposto regras = new RegrasImposto(
                new BigDecimal("0.11"), new BigDecimal("900.00"),
                new BigDecimal("2500.00"), new BigDecimal("0.15"),
                new BigDecimal("0.50"));
        FolhaPagamentoFabrica fabrica = new FolhaPagamentoFabrica(regras);

        Funcionario ana = new Funcionario("F01", "Ana", new BigDecimal("4400.00"), 220);
        System.out.println(fabrica.gerar(ana, 230, YearMonth.of(2026, 11)));

        Funcionario joao = new Funcionario("F02", "João", new BigDecimal("2200.00"), 220);
        System.out.println(fabrica.gerar(joao, 200, YearMonth.of(2026, 11)));

        try {
            fabrica.gerar(ana, -5, YearMonth.of(2026, 11));
        } catch (IllegalArgumentException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }
    }
}
