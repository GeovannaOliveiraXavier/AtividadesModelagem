import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;

// Value Object com as cotações de um dia: quanto vale 1 unidade de cada moeda em reais (BRL)
// usar o real como base evita ter que guardar a taxa de todos os pares de moedas
public record TabelaCambio(LocalDate data, Map<String, BigDecimal> valorEmReais) {
    public TabelaCambio {
        valorEmReais = Map.copyOf(valorEmReais);
    }

    public BigDecimal cotacao(String moeda) {
        if (moeda.equals("BRL")) return BigDecimal.ONE;
        BigDecimal taxa = valorEmReais.get(moeda);
        if (taxa == null) throw new IllegalArgumentException("Sem cotação para " + moeda + " em " + data);
        return taxa;
    }
}
