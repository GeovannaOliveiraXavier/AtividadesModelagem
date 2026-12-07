import java.math.BigDecimal;
import java.util.List;

public class TesteQuestao6 {
    public static void main(String[] args) {
        NotaFiscal nota = NotaFiscalFabrica.criar("123.456.789-09", List.of(
                new ItemNota("Notebook", 1, new BigDecimal("3000.00"), TipoItem.PRODUTO),
                new ItemNota("Mouse", 2, new BigDecimal("50.00"), TipoItem.PRODUTO),
                new ItemNota("Instalação de software", 1, new BigDecimal("200.00"), TipoItem.SERVICO)));

        System.out.println("Nota " + nota.numero());
        System.out.println("Itens: " + nota.valorItens());
        System.out.println("ICMS: " + nota.icms() + " | ISS: " + nota.iss() + " | Total impostos: " + nota.valorTotalImpostos());

        try {
            NotaFiscalFabrica.criar("123.456.789-09", List.of());
        } catch (IllegalArgumentException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }
    }
}
