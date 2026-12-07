package dominio;

import java.math.BigDecimal;
import java.util.Objects;

// Raiz do agregado. Aqui a conta tem limite (cheque especial),
// então o saldo pode ficar negativo até o limite e faz sentido buscar contas negativas
public class ContaBancaria {

    private final String numero; // identidade
    private final String titularCpf;
    private BigDecimal saldo;
    private final BigDecimal limite;

    public ContaBancaria(String numero, String titularCpf, BigDecimal limite) {
        this(numero, titularCpf, BigDecimal.ZERO, limite);
    }

    // usado pelo repositório para reconstruir a conta que veio do banco
    public ContaBancaria(String numero, String titularCpf, BigDecimal saldo, BigDecimal limite) {
        this.numero = Objects.requireNonNull(numero);
        this.titularCpf = Objects.requireNonNull(titularCpf);
        this.saldo = saldo;
        this.limite = limite;
    }

    public void depositar(BigDecimal valor) {
        validar(valor);
        saldo = saldo.add(valor);
    }

    public void sacar(BigDecimal valor) {
        validar(valor);
        if (saldo.add(limite).compareTo(valor) < 0) {
            throw new IllegalStateException("Saque passa do limite da conta " + numero);
        }
        saldo = saldo.subtract(valor);
    }

    public boolean estaNegativa() {
        return saldo.compareTo(BigDecimal.ZERO) < 0;
    }

    private void validar(BigDecimal valor) {
        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Valor inválido");
        }
    }

    public String getNumero() { return numero; }
    public String getTitularCpf() { return titularCpf; }
    public BigDecimal getSaldo() { return saldo; }
    public BigDecimal getLimite() { return limite; }

    @Override
    public boolean equals(Object o) {
        return o instanceof ContaBancaria c && numero.equals(c.numero);
    }

    @Override
    public int hashCode() {
        return numero.hashCode();
    }

    @Override
    public String toString() {
        return "Conta " + numero + " (titular " + titularCpf + ") saldo=" + saldo;
    }
}
