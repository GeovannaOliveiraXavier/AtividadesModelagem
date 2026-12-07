import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record NotaFiscal(
        UUID numero,
        String cpfCnpjCliente,
        List<ItemNota> itens,
        BigDecimal valorItens,
        BigDecimal icms,
        BigDecimal iss,
        BigDecimal valorTotalImpostos,
        LocalDateTime emitidaEm) {

    public NotaFiscal {
        itens = List.copyOf(itens);
    }
}
