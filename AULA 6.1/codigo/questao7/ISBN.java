// Value Object ISBN (versão ISBN-13), imutável
public record ISBN(String codigo) {

    public ISBN {
        if (codigo == null) throw new IllegalArgumentException("ISBN nulo");
        codigo = codigo.replace("-", "");
        if (!codigo.matches("\\d{13}") || !digitoValido(codigo)) {
            throw new IllegalArgumentException("ISBN inválido: " + codigo);
        }
    }

    private static boolean digitoValido(String c) {
        int soma = 0;
        for (int i = 0; i < 13; i++) {
            int d = c.charAt(i) - '0';
            soma += (i % 2 == 0) ? d : d * 3;
        }
        return soma % 10 == 0;
    }
}
