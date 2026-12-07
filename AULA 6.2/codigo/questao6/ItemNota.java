import java.math.BigDecimal;

public record ItemNota(String descricao, int quantidade, BigDecimal valorUnitario, TipoItem tipo) {
    public ItemNota {
        if (quantidade <= 0) throw new IllegalArgumentException("Quantidade tem que ser maior que zero");
        if (valorUnitario == null || valorUnitario.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Valor unitário inválido");
        }
    }

    public BigDecimal subtotal() {
        return valorUnitario.multiply(BigDecimal.valueOf(quantidade));
    }
}
