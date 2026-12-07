package infraestrutura;

import dominio.Produto;
import dominio.ProdutoRepositorio;
import jakarta.persistence.EntityManager;

import java.math.BigDecimal;
import java.util.List;

// Implementação 1: Hibernate usando a @NamedQuery
public class ProdutoRepositorioHibernate implements ProdutoRepositorio {

    private final EntityManager em;

    public ProdutoRepositorioHibernate(EntityManager em) {
        this.em = em;
    }

    @Override
    public void adicionar(Produto produto) {
        em.getTransaction().begin();
        em.persist(new ProdutoJpa(produto.codigo(), produto.nome(), produto.preco()));
        em.getTransaction().commit();
    }

    @Override
    public List<Produto> buscarPorFaixaDePreco(BigDecimal min, BigDecimal max) {
        return em.createNamedQuery("Produto.buscarPorFaixaDePreco", ProdutoJpa.class)
                .setParameter("min", min)
                .setParameter("max", max)
                .getResultList()
                .stream()
                .map(p -> new Produto(p.getCodigo(), p.getNome(), p.getPreco()))
                .toList();
    }
}
