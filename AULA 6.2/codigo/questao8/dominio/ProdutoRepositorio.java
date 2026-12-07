package dominio;

import java.math.BigDecimal;
import java.util.List;

public interface ProdutoRepositorio {

    void adicionar(Produto produto);

    List<Produto> buscarPorFaixaDePreco(BigDecimal min, BigDecimal max);
}
