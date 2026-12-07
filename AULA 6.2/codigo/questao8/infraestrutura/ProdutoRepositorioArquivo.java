package infraestrutura;

import dominio.Produto;
import dominio.ProdutoRepositorio;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.UncheckedIOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

// Implementação 2: os produtos ficam serializados num arquivo
// a cada busca o arquivo é lido e os objetos são recuperados
public class ProdutoRepositorioArquivo implements ProdutoRepositorio {

    private final Path arquivo;

    public ProdutoRepositorioArquivo(Path arquivo) {
        this.arquivo = arquivo;
    }

    @Override
    public void adicionar(Produto produto) {
        List<Produto> todos = lerTodos();
        boolean jaExiste = todos.stream().anyMatch(p -> p.codigo().equals(produto.codigo()));
        if (jaExiste) {
            throw new IllegalStateException("Produto já cadastrado: " + produto.codigo());
        }
        todos.add(produto);
        gravarTodos(todos);
    }

    @Override
    public List<Produto> buscarPorFaixaDePreco(BigDecimal min, BigDecimal max) {
        return lerTodos().stream()
                .filter(p -> p.preco().compareTo(min) >= 0 && p.preco().compareTo(max) <= 0)
                .sorted(Comparator.comparing(Produto::preco))
                .toList();
    }

    @SuppressWarnings("unchecked")
    private List<Produto> lerTodos() {
        if (!Files.exists(arquivo)) {
            return new ArrayList<>();
        }
        try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(arquivo))) {
            return (List<Produto>) in.readObject();
        } catch (IOException e) {
            throw new UncheckedIOException("Erro ao ler " + arquivo, e);
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException("Arquivo com formato inesperado", e);
        }
    }

    private void gravarTodos(List<Produto> produtos) {
        try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(arquivo))) {
            out.writeObject(new ArrayList<>(produtos));
        } catch (IOException e) {
            throw new UncheckedIOException("Erro ao gravar " + arquivo, e);
        }
    }
}
