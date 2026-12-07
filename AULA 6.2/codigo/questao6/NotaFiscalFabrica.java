import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

// Fábrica da nota fiscal: valida os itens e calcula os impostos na criação
// assim não existe nota com imposto errado ou sem item
public class NotaFiscalFabrica {

    // alíquotas simplificadas do exercício
    private static final BigDecimal ICMS = new BigDecimal("0.18"); // sobre produtos
    private static final BigDecimal ISS = new BigDecimal("0.05");  // sobre serviços

    public static NotaFiscal criar(String cpfCnpjCliente, List<ItemNota> itens) {
        if (itens == null || itens.isEmpty()) {
            throw new IllegalArgumentException("Nota fiscal precisa ter pelo menos um item");
        }
        if (cpfCnpjCliente == null || cpfCnpjCliente.isBlank()) {
            throw new IllegalArgumentException("CPF/CNPJ do cliente é obrigatório");
        }

        BigDecimal totalProdutos = somar(itens, TipoItem.PRODUTO);
        BigDecimal totalServicos = somar(itens, TipoItem.SERVICO);

        BigDecimal icms = totalProdutos.multiply(ICMS).setScale(2, RoundingMode.HALF_EVEN);
        BigDecimal iss = totalServicos.multiply(ISS).setScale(2, RoundingMode.HALF_EVEN);

        return new NotaFiscal(UUID.randomUUID(), cpfCnpjCliente, itens,
                totalProdutos.add(totalServicos).setScale(2), icms, iss, icms.add(iss), LocalDateTime.now());
    }

    private static BigDecimal somar(List<ItemNota> itens, TipoItem tipo) {
        return itens.stream()
                .filter(i -> i.tipo() == tipo)
                .map(ItemNota::subtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
