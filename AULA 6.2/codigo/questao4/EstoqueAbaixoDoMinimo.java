import java.time.LocalDateTime;

// Evento: o estoque de um produto ficou abaixo do mínimo
public record EstoqueAbaixoDoMinimo(
        String produtoId,
        int quantidadeAtual,
        int quantidadeMinima,
        LocalDateTime ocorridoEm) {

    public EstoqueAbaixoDoMinimo {
        // o evento só faz sentido se o fato aconteceu mesmo
        if (quantidadeAtual >= quantidadeMinima) {
            throw new IllegalArgumentException("Estoque não está abaixo do mínimo");
        }
    }
}
