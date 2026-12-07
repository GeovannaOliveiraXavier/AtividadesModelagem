import java.math.BigDecimal;

// dados do cliente que a análise usa
public record ClienteCredito(
        String cpf,
        BigDecimal salarioMensal,
        BigDecimal parcelasDeDividasAtivas, // soma do que ele já paga por mês em dívidas
        int comprasPagasEmDia,
        int comprasPagasComAtraso) {
}
