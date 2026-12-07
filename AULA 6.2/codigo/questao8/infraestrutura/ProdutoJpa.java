package infraestrutura;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;

import java.math.BigDecimal;

// a consulta fica declarada com nome na própria entidade de persistência
@Entity
@Table(name = "produto")
@NamedQuery(
        name = "Produto.buscarPorFaixaDePreco",
        query = "SELECT p FROM ProdutoJpa p WHERE p.preco BETWEEN :min AND :max ORDER BY p.preco")
public class ProdutoJpa {

    @Id
    private String codigo;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal preco;

    protected ProdutoJpa() {
    }

    public ProdutoJpa(String codigo, String nome, BigDecimal preco) {
        this.codigo = codigo;
        this.nome = nome;
        this.preco = preco;
    }

    public String getCodigo() { return codigo; }
    public String getNome() { return nome; }
    public BigDecimal getPreco() { return preco; }
}
