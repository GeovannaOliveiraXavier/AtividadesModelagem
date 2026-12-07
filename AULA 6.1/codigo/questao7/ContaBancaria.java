import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

// Raiz do agregado ContaBancaria
// invariante: o saldo nunca fica negativo
public class ContaBancaria {

    private final UUID id;
    private final String titular;
    private BigDecimal saldo = BigDecimal.ZERO;
    private final List<Movimentacao> movimentacoes = new ArrayList<>();

    public ContaBancaria(String titular) {
        this.id = UUID.randomUUID();
        this.titular = Objects.requireNonNull(titular);
    }

    public void depositar(BigDecimal valor) {
        validarValor(valor);
        saldo = saldo.add(valor);
        movimentacoes.add(new Movimentacao("DEPOSITO", valor, LocalDateTime.now()));
    }

    public void sacar(BigDecimal valor) {
        validarValor(valor);
        if (saldo.compareTo(valor) < 0) {
            throw new IllegalStateException("Saldo insuficiente. Saldo: " + saldo + ", saque: " + valor);
        }
        saldo = saldo.subtract(valor);
        movimentacoes.add(new Movimentacao("SAQUE", valor, LocalDateTime.now()));
    }

    private void validarValor(BigDecimal valor) {
        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Valor tem que ser maior que zero");
        }
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public UUID getId() {
        return id;
    }

    public String getTitular() {
        return titular;
    }

    public List<Movimentacao> getMovimentacoes() {
        return Collections.unmodifiableList(movimentacoes);
    }
}
