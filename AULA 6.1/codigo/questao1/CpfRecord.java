// Mesmo Value Object, agora com record
// o record já cria os campos private final, o método numero(), equals, hashCode e toString
public record CpfRecord(String numero) {

    // construtor compacto: roda antes de guardar o valor
    public CpfRecord {
        if (numero == null) {
            throw new IllegalArgumentException("CPF não pode ser nulo");
        }
        numero = numero.replace(".", "").replace("-", "");

        if (!numero.matches("\\d{11}")) {
            throw new IllegalArgumentException("CPF deve ter exatamente 11 dígitos");
        }
    }
}
