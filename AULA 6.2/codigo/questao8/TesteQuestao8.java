import dominio.Produto;
import dominio.ProdutoRepositorio;
import infraestrutura.ProdutoRepositorioArquivo;

import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;

public class TesteQuestao8 {
    public static void main(String[] args) throws Exception {
        Path arquivo = Files.createTempFile("produtos", ".dat");
        Files.delete(arquivo); // começa sem arquivo

        ProdutoRepositorio repo = new ProdutoRepositorioArquivo(arquivo);
        repo.adicionar(new Produto("P1", "Caderno", new BigDecimal("25.90")));
        repo.adicionar(new Produto("P2", "Mochila", new BigDecimal("149.90")));
        repo.adicionar(new Produto("P3", "Caneta", new BigDecimal("3.50")));
        repo.adicionar(new Produto("P4", "Calculadora", new BigDecimal("89.00")));

        // um repositório novo lendo o mesmo arquivo, para mostrar que os dados foram mesmo gravados
        ProdutoRepositorio outro = new ProdutoRepositorioArquivo(arquivo);
        System.out.println("Produtos entre 10 e 100:");
        outro.buscarPorFaixaDePreco(new BigDecimal("10"), new BigDecimal("100"))
                .forEach(p -> System.out.println("  " + p));

        Files.deleteIfExists(arquivo);
    }
}
