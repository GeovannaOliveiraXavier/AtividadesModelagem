import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;

public class TesteQuestao2 {
    public static void main(String[] args) {
        System.out.println("--- Conversor de moeda ---");
        // cotações fictícias para o teste
        TabelaCambio tabela = new TabelaCambio(LocalDate.of(2026, 12, 7), Map.of(
                "USD", new BigDecimal("5.40"),
                "EUR", new BigDecimal("6.30")));
        ConversorMoeda conversor = new ConversorMoeda();

        Dinheiro cemDolares = new Dinheiro(new BigDecimal("100"), "USD");
        System.out.println(cemDolares + " = " + conversor.converter(cemDolares, "BRL", tabela));
        System.out.println(cemDolares + " = " + conversor.converter(cemDolares, "EUR", tabela));
        Dinheiro reais = new Dinheiro(new BigDecimal("1000"), "BRL");
        System.out.println(reais + " = " + conversor.converter(reais, "USD", tabela));
        try {
            conversor.converter(reais, "JPY", tabela);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }

        System.out.println("--- Análise de crédito ---");
        AnaliseCredito analise = new AnaliseCredito();
        ClienteCredito bom = new ClienteCredito("111", new BigDecimal("4000"), new BigDecimal("300"), 10, 1);
        ClienteCredito endividado = new ClienteCredito("222", new BigDecimal("3000"), new BigDecimal("800"), 5, 0);
        ClienteCredito atrasado = new ClienteCredito("333", new BigDecimal("5000"), BigDecimal.ZERO, 4, 3);
        ClienteCredito novo = new ClienteCredito("444", new BigDecimal("2000"), BigDecimal.ZERO, 0, 0);

        System.out.println("Bom pagador: " + analise.avaliar(bom, new BigDecimal("6000"), 12));
        System.out.println("Endividado: " + analise.avaliar(endividado, new BigDecimal("3000"), 12));
        System.out.println("Com atrasos: " + analise.avaliar(atrasado, new BigDecimal("1000"), 10));
        System.out.println("Sem histórico: " + analise.avaliar(novo, new BigDecimal("10000"), 24));
    }
}
