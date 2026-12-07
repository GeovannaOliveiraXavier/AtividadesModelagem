import java.math.BigDecimal;

public class TesteQuestao7 {
    public static void main(String[] args) {
        System.out.println("--- Conta bancária ---");
        ContaBancaria conta = new ContaBancaria("Geovanna");
        conta.depositar(new BigDecimal("500.00"));
        conta.sacar(new BigDecimal("120.50"));
        System.out.println("Saldo: " + conta.getSaldo());
        try {
            conta.sacar(new BigDecimal("1000"));
        } catch (IllegalStateException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }
        System.out.println("Saldo continua: " + conta.getSaldo());
        System.out.println("Movimentações: " + conta.getMovimentacoes().size());

        System.out.println("--- Biblioteca ---");
        Biblioteca bib = new Biblioteca("Biblioteca Santa Mônica");
        ISBN ddd = new ISBN("978-85-508-1968-6");
        ISBN arq = new ISBN("9788550819891");
        bib.cadastrarLivro(ddd, "Aprenda Domain-Driven Design");
        bib.cadastrarLivro(arq, "Arquitetura de software: as partes difíceis");

        bib.emprestar(ddd);
        System.out.println("Disponíveis: " + bib.quantidadeDisponivel());
        try {
            bib.emprestar(ddd);
        } catch (IllegalStateException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }
        bib.devolver(ddd);
        System.out.println("Disponíveis depois da devolução: " + bib.quantidadeDisponivel());
        try {
            new ISBN("123");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }
    }
}
