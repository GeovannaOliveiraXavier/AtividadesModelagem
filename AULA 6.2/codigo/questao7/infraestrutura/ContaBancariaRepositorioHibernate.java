package infraestrutura;

import dominio.ContaBancaria;
import dominio.ContaBancariaRepositorio;
import jakarta.persistence.EntityManager;

import java.util.List;
import java.util.Optional;

// Implementação na infraestrutura usando JPA/Hibernate
public class ContaBancariaRepositorioHibernate implements ContaBancariaRepositorio {

    private final EntityManager em;

    public ContaBancariaRepositorioHibernate(EntityManager em) {
        this.em = em;
    }

    @Override
    public void adicionar(ContaBancaria conta) {
        em.getTransaction().begin();
        em.persist(paraJpa(conta));
        em.getTransaction().commit();
    }

    @Override
    public void atualizar(ContaBancaria conta) {
        em.getTransaction().begin();
        ContaBancariaJpa jpa = em.find(ContaBancariaJpa.class, conta.getNumero());
        if (jpa == null) {
            em.getTransaction().rollback();
            throw new IllegalArgumentException("Conta não existe: " + conta.getNumero());
        }
        jpa.setSaldo(conta.getSaldo());
        em.getTransaction().commit();
    }

    @Override
    public Optional<ContaBancaria> buscarPorNumero(String numero) {
        ContaBancariaJpa jpa = em.find(ContaBancariaJpa.class, numero);
        return Optional.ofNullable(jpa).map(this::paraDominio);
    }

    // busca pedida na atividade: contas com saldo negativo
    @Override
    public List<ContaBancaria> buscarComSaldoNegativo() {
        return em.createQuery(
                        "SELECT c FROM ContaBancariaJpa c WHERE c.saldo < 0 ORDER BY c.saldo",
                        ContaBancariaJpa.class)
                .getResultList()
                .stream()
                .map(this::paraDominio)
                .toList();
    }

    // conversões entre o objeto do domínio e o da persistência
    private ContaBancariaJpa paraJpa(ContaBancaria c) {
        return new ContaBancariaJpa(c.getNumero(), c.getTitularCpf(), c.getSaldo(), c.getLimite());
    }

    private ContaBancaria paraDominio(ContaBancariaJpa j) {
        return new ContaBancaria(j.getNumero(), j.getTitularCpf(), j.getSaldo(), j.getLimite());
    }
}
