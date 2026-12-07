import java.math.BigDecimal;
import java.time.YearMonth;

// objeto que a fábrica monta: já nasce com todos os valores calculados e consistentes
public record FolhaPagamento(
        Funcionario funcionario,
        YearMonth competencia,
        int horasTrabalhadas,
        int horasExtras,
        BigDecimal valorHorasNormais,
        BigDecimal valorHorasExtras,
        BigDecimal salarioBruto,
        BigDecimal inss,
        BigDecimal irrf,
        BigDecimal salarioLiquido) {

    @Override
    public String toString() {
        return "Folha " + competencia + " - " + funcionario.nome()
                + "\n  horas trabalhadas: " + horasTrabalhadas + " (extras: " + horasExtras + ")"
                + "\n  horas normais: " + valorHorasNormais
                + "\n  horas extras:  " + valorHorasExtras
                + "\n  bruto:         " + salarioBruto
                + "\n  INSS:         -" + inss
                + "\n  IRRF:         -" + irrf
                + "\n  líquido:       " + salarioLiquido;
    }
}
