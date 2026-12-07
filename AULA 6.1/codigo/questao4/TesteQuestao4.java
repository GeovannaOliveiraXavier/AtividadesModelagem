import java.util.List;

public class TesteQuestao4 {
    public static void main(String[] args) {
        // livro das referências da aula 7.1
        Livro livro = new Livro("978-85-508-1968-6",
                "Aprenda Domain-Driven Design",
                "alinhando arquitetura de software e estratégia de negócios",
                List.of("KHONONOV, Vlad"), 1, "Rio de Janeiro", "Alta Books", 2024);
        System.out.println(livro.citacao());

        Livro comQuatroAutores = new Livro("9788550819891",
                "Arquitetura de software",
                "as partes difíceis",
                List.of("FORD, Neal", "RICHARDS, Mark", "SADALAGE, Pramod", "DEHGHANI, Zhamak"),
                1, "Rio de Janeiro", "Alta Books", 2024);
        System.out.println(comQuatroAutores.citacao());

        // mesmo ISBN com título diferente: continua sendo o mesmo livro
        Livro mesmoIsbn = new Livro("9788550819686", "Outro título", null,
                List.of("FULANO, Ciclano"), 2, "São Paulo", "Outra", 2025);
        System.out.println("Mesmo livro? " + livro.equals(mesmoIsbn));
        System.out.println("Citação com edição: " + mesmoIsbn.citacao());

        try {
            new Livro("9788550819687", "Teste", null, List.of("A, B"), 1, "X", "Y", 2020);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }
    }
}
