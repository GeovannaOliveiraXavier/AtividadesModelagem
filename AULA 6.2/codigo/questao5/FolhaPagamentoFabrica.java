import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.YearMonth;

// Fábrica: esconde todos os passos para montar a folha
// quem usa só informa o funcionário e as horas trabalhadas
public class FolhaPagamentoFabrica {

    private final RegrasImposto regras;

    public FolhaPagamentoFabrica(RegrasImposto regras) {
        this.regras = regras;
    }

    public FolhaPagamento gerar(Funcionario funcionario, int horasTrabalhadas, YearMonth competencia) {
        if (horasTrabalhadas < 0) {
            throw new IllegalArgumentException("Horas trabalhadas não podem ser negativas");
        }

        BigDecimal valorHora = funcionario.salarioBase()
                .divide(BigDecimal.valueOf(funcionario.cargaHorariaMensal()), 4, RoundingMode.HALF_EVEN);

        // até a carga horária é hora normal, o que passar é hora extra
        int horasNormais = Math.min(horasTrabalhadas, funcionario.cargaHorariaMensal());
        int horasExtras = Math.max(0, horasTrabalhadas - funcionario.cargaHorariaMensal());

        BigDecimal valorNormais = dinheiro(valorHora.multiply(BigDecimal.valueOf(horasNormais)));
        BigDecimal valorExtras = dinheiro(valorHora
                .multiply(BigDecimal.ONE.add(regras.adicionalHoraExtra()))
                .multiply(BigDecimal.valueOf(horasExtras)));
        BigDecimal bruto = valorNormais.add(valorExtras);

        BigDecimal inss = dinheiro(bruto.multiply(regras.aliquotaInss())).min(regras.tetoInss());

        // IR é calculado em cima do bruto menos o INSS
        BigDecimal baseIr = bruto.subtract(inss);
        BigDecimal irrf = BigDecimal.ZERO.setScale(2);
        if (baseIr.compareTo(regras.faixaIsencaoIrrf()) > 0) {
            irrf = dinheiro(baseIr.subtract(regras.faixaIsencaoIrrf()).multiply(regras.aliquotaIrrf()));
        }

        BigDecimal liquido = bruto.subtract(inss).subtract(irrf);

        return new FolhaPagamento(funcionario, competencia, horasTrabalhadas, horasExtras,
                valorNormais, valorExtras, bruto, inss, irrf, liquido);
    }

    private BigDecimal dinheiro(BigDecimal v) {
        return v.setScale(2, RoundingMode.HALF_EVEN);
    }
}
