import java.math.BigDecimal;
import java.math.RoundingMode;

// Serviço de Domínio sem estado: a tabela de câmbio vem por parâmetro,
// assim a mesma instância serve para qualquer data/cotação
public class ConversorMoeda {

    public Dinheiro converter(Dinheiro origem, String moedaDestino, TabelaCambio tabela) {
        if (origem.moeda().equals(moedaDestino)) {
            return origem;
        }
        // passa para reais e depois para a moeda de destino
        BigDecimal emReais = origem.valor().multiply(tabela.cotacao(origem.moeda()));
        BigDecimal convertido = emReais.divide(tabela.cotacao(moedaDestino), 2, RoundingMode.HALF_EVEN);
        return new Dinheiro(convertido, moedaDestino);
    }
}
