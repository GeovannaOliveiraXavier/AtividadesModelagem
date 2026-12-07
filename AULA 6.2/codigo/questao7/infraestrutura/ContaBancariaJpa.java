package infraestrutura;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;

// Classe só de persistência. As anotações ficam aqui e não na ContaBancaria do domínio
@Entity
@Table(name = "conta_bancaria")
public class ContaBancariaJpa {

    @Id
    @Column(name = "numero", length = 20)
    private String numero;

    @Column(name = "titular_cpf", nullable = false, length = 11)
    private String titularCpf;

    @Column(name = "saldo", nullable = false, precision = 15, scale = 2)
    private BigDecimal saldo;

    @Column(name = "limite", nullable = false, precision = 15, scale = 2)
    private BigDecimal limite;

    protected ContaBancariaJpa() {
        // exigido pelo Hibernate
    }

    public ContaBancariaJpa(String numero, String titularCpf, BigDecimal saldo, BigDecimal limite) {
        this.numero = numero;
        this.titularCpf = titularCpf;
        this.saldo = saldo;
        this.limite = limite;
    }

    public String getNumero() { return numero; }
    public String getTitularCpf() { return titularCpf; }
    public BigDecimal getSaldo() { return saldo; }
    public BigDecimal getLimite() { return limite; }

    public void setSaldo(BigDecimal saldo) { this.saldo = saldo; }
}
