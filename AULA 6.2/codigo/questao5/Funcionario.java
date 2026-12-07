import java.math.BigDecimal;

public record Funcionario(String matricula, String nome, BigDecimal salarioBase, int cargaHorariaMensal) {
    public Funcionario {
        if (salarioBase == null || salarioBase.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Salário base inválido");
        }
        if (cargaHorariaMensal <= 0) {
            throw new IllegalArgumentException("Carga horária inválida");
        }
    }
}
