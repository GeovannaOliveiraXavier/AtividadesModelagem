import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

// Entidade que controla o estoque de um produto e dispara o evento quando precisa
public class ItemEstoque {

    private final String produtoId;
    private final int quantidadeMinima;
    private int quantidadeAtual;
    private final List<EstoqueAbaixoDoMinimo> eventos = new ArrayList<>();

    public ItemEstoque(String produtoId, int quantidadeInicial, int quantidadeMinima) {
        this.produtoId = produtoId;
        this.quantidadeAtual = quantidadeInicial;
        this.quantidadeMinima = quantidadeMinima;
    }

    public void retirar(int quantidade) {
        if (quantidade <= 0 || quantidade > quantidadeAtual) {
            throw new IllegalArgumentException("Quantidade inválida para retirada");
        }
        boolean estavaOk = quantidadeAtual >= quantidadeMinima;
        quantidadeAtual -= quantidade;

        // regra: dispara só quando quantidadeAtual < quantidadeMinima
        // e só na hora que cruzou o limite, para não repetir o mesmo aviso a cada venda
        if (estavaOk && quantidadeAtual < quantidadeMinima) {
            eventos.add(new EstoqueAbaixoDoMinimo(produtoId, quantidadeAtual, quantidadeMinima, LocalDateTime.now()));
        }
    }

    public void repor(int quantidade) {
        if (quantidade <= 0) throw new IllegalArgumentException("Quantidade inválida");
        quantidadeAtual += quantidade;
    }

    public List<EstoqueAbaixoDoMinimo> retirarEventos() {
        List<EstoqueAbaixoDoMinimo> copia = List.copyOf(eventos);
        eventos.clear();
        return copia;
    }

    public int getQuantidadeAtual() {
        return quantidadeAtual;
    }
}
