package dominio;

import java.io.Serializable;
import java.math.BigDecimal;

// Serializable só para a implementação que grava em arquivo conseguir serializar
public record Produto(String codigo, String nome, BigDecimal preco) implements Serializable {
    public Produto {
        if (preco == null || preco.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Preço inválido");
        }
    }
}
