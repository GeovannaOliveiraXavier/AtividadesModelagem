import java.util.Objects;

// Value Object CPF usando classe Java "clássica"
// final na classe: ninguém consegue herdar e mudar o comportamento
public final class CPF {

    // final no atributo: depois do construtor o valor não muda mais
    private final String numero;

    public CPF(String numero) {
        if (numero == null) {
            throw new IllegalArgumentException("CPF não pode ser nulo");
        }
        // aceita "123.456.789-09" ou "12345678909", tirando ponto e traço
        String somenteDigitos = numero.replace(".", "").replace("-", "");

        if (!somenteDigitos.matches("\\d{11}")) {
            throw new IllegalArgumentException("CPF deve ter exatamente 11 dígitos: " + numero);
        }
        this.numero = somenteDigitos;
    }

    // só getter, não tem setter
    public String getNumero() {
        return numero;
    }

    public String formatado() {
        return numero.substring(0, 3) + "." + numero.substring(3, 6) + "."
                + numero.substring(6, 9) + "-" + numero.substring(9);
    }

    // Value Object é comparado pelos atributos, não pela referência
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CPF)) return false;
        CPF outro = (CPF) o;
        return numero.equals(outro.numero);
    }

    @Override
    public int hashCode() {
        return Objects.hash(numero);
    }

    @Override
    public String toString() {
        return formatado();
    }
}
