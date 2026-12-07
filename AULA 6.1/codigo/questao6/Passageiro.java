// Value Object: o passageiro aqui é só nome + documento, sem ciclo de vida próprio no agregado
public record Passageiro(String nome, String documento) {
    public Passageiro {
        if (nome == null || nome.isBlank()) throw new IllegalArgumentException("Nome obrigatório");
        if (documento == null || documento.isBlank()) throw new IllegalArgumentException("Documento obrigatório");
    }
}
