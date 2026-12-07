import java.math.BigDecimal;
import java.math.RoundingMode;

// Serviço de Domínio: a decisão junta dados do cliente, do histórico e do pedido de empréstimo
public class AnaliseCredito {

    // regras da política de crédito (valores do exercício)
    private static final BigDecimal LIMITE_COMPROMETIMENTO = new BigDecimal("0.30"); // 30% do salário
    private static final int MAX_ATRASOS = 2;
    private static final BigDecimal MULTIPLO_SEM_HISTORICO = new BigDecimal("3"); // até 3 salários

    public ResultadoAnalise avaliar(ClienteCredito cliente, BigDecimal valorEmprestimo, int prazoMeses) {
        if (cliente.salarioMensal().compareTo(BigDecimal.ZERO) <= 0) {
            return new ResultadoAnalise(false, "Cliente sem renda informada");
        }
        if (cliente.comprasPagasComAtraso() > MAX_ATRASOS) {
            return new ResultadoAnalise(false, "Histórico com mais de " + MAX_ATRASOS + " compras pagas com atraso");
        }

        boolean semHistorico = cliente.comprasPagasEmDia() + cliente.comprasPagasComAtraso() == 0;
        BigDecimal maximoSemHistorico = cliente.salarioMensal().multiply(MULTIPLO_SEM_HISTORICO);
        if (semHistorico && valorEmprestimo.compareTo(maximoSemHistorico) > 0) {
            return new ResultadoAnalise(false, "Sem histórico de compras, o máximo é " + maximoSemHistorico);
        }

        // parcela nova + dívidas que já existem não podem passar de 30% do salário
        BigDecimal parcela = valorEmprestimo.divide(BigDecimal.valueOf(prazoMeses), 2, RoundingMode.HALF_EVEN);
        BigDecimal totalMensal = parcela.add(cliente.parcelasDeDividasAtivas());
        BigDecimal comprometimento = totalMensal.divide(cliente.salarioMensal(), 4, RoundingMode.HALF_EVEN);

        if (comprometimento.compareTo(LIMITE_COMPROMETIMENTO) > 0) {
            return new ResultadoAnalise(false, "Comprometeria " + porcentagem(comprometimento) + " do salário");
        }
        return new ResultadoAnalise(true, "Aprovado. Parcela de " + parcela
                + ", comprometimento de " + porcentagem(comprometimento));
    }

    private String porcentagem(BigDecimal taxa) {
        return taxa.multiply(new BigDecimal("100")).setScale(1, RoundingMode.HALF_EVEN) + "%";
    }
}
