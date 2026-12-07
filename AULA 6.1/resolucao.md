# Modelagem — Resolução da Atividade Aula 6.1

**Aluno(a):** Geovanna
**Matrícula:** 32421BSI006
**Curso:** Bacharelado em Sistemas de Informação (BSI) — UFU
**Data de entrega:** [07/12/2026]
**Professor(a):** Victor Sobreira

---

## Sumário

- [Atividade:: Implementando um Value Object](#questão-1---atividade-implementando-um-value-object)
- [Atividade:: Mais sobre Objetos de Valor (1)](#questão-2---atividade-mais-sobre-objetos-de-valor-1)
- [Atividade:: Mais sobre Objetos de Valor (2)](#questão-3---atividade-mais-sobre-objetos-de-valor-2)
- [Atividade:: Implementando uma Entidade](#questão-4---atividade-implementando-uma-entidade)
- [Atividade:: Mais sobre Entidades](#questão-5---atividade-mais-sobre-entidades)
- [Atividade:: Implementando um Agregado](#questão-6---atividade-implementando-um-agregado)
- [Atividade:: Mais sobre Agregados](#questão-7---atividade-mais-sobre-agregados)

Todos os códigos estão na pasta `codigo/`, separados por questão. Cada pasta tem uma classe `TesteQuestaoN` com um `main` que testa os casos válidos e os inválidos. Foram compilados e executados com Java 17:

```
javac -encoding UTF-8 -d out codigo/questao1/*.java
java -cp out TesteQuestao1
```

---

## Questão 1 - Atividade:: Implementando um Value Object

**Enunciado:**
> 1. Implemente um CPF como Value Object, considerando a estrutura clássica de classes Java:
> - Garantir que os atributos não sejam alterados após a criação do objeto;
> - Garantir que haja exatamente 11 dígitos.

**Resolução:**

A classe é `final` e o atributo `numero` é `private final`, então depois do construtor o valor não muda e ninguém consegue herdar a classe para mudar isso. Não tem setter. A validação fica no construtor: tiro ponto e traço e confiro se sobraram exatamente 11 dígitos. Se não, lança exceção e o objeto nem chega a existir. Como é Value Object, o `equals` e o `hashCode` comparam pelo número, não pela referência.

Arquivo: `codigo/questao1/CPF.java`

```java
public final class CPF {

    private final String numero;

    public CPF(String numero) {
        if (numero == null) {
            throw new IllegalArgumentException("CPF não pode ser nulo");
        }
        String somenteDigitos = numero.replace(".", "").replace("-", "");

        if (!somenteDigitos.matches("\\d{11}")) {
            throw new IllegalArgumentException("CPF deve ter exatamente 11 dígitos: " + numero);
        }
        this.numero = somenteDigitos;
    }

    public String getNumero() {
        return numero;
    }

    public String formatado() {
        return numero.substring(0, 3) + "." + numero.substring(3, 6) + "."
                + numero.substring(6, 9) + "-" + numero.substring(9);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CPF)) return false;
        CPF outro = (CPF) o;
        return numero.equals(outro.numero);
    }

    @Override
    public int hashCode() {
        return Objects.hash(numero);
    }

    @Override
    public String toString() {
        return formatado();
    }
}
```

No teste, `new CPF("123.456.789-09")` e `new CPF("12345678909")` deram `equals` igual a `true`, e `new CPF("1234567")` lançou a exceção.

---

**Enunciado:**
> 2. Refaça o exemplo usando o recurso de "record".

**Resolução:**

Com `record` o código fica bem menor. O Java já cria os campos `private final`, o método de acesso `numero()`, o `equals`, o `hashCode` e o `toString`. A validação vai no construtor compacto, que roda antes de o valor ser guardado.

Arquivo: `codigo/questao1/CpfRecord.java`

```java
public record CpfRecord(String numero) {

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
```

---

## Questão 2 - Atividade:: Mais sobre Objetos de Valor (1)

**Enunciado:**
> 1. Implemente CoordenadaGPS (com latitude/longitude) que:
> - Valide valores no intervalo (-90 a +90 para latitude e longitude de 0 a 180).
> - Implementar distanceTo(CoordenadaGPS outra).

**Resolução:**

Fiz como `record`. A latitude é validada entre -90 e +90. Na longitude usei o intervalo de -180 a +180, porque as longitudes a oeste de Greenwich são negativas. Uberlândia, por exemplo, fica em -48, e com o intervalo de 0 a 180 ela seria rejeitada.

O `distanceTo` usa a fórmula de Haversine, que calcula a distância entre dois pontos na superfície da Terra considerando ela uma esfera de raio 6371 km.

Arquivo: `codigo/questao2/CoordenadaGPS.java`

```java
public record CoordenadaGPS(double latitude, double longitude) {

    private static final double RAIO_TERRA_KM = 6371.0;

    public CoordenadaGPS {
        if (latitude < -90 || latitude > 90) {
            throw new IllegalArgumentException("Latitude deve estar entre -90 e +90: " + latitude);
        }
        if (longitude < -180 || longitude > 180) {
            throw new IllegalArgumentException("Longitude deve estar entre -180 e +180: " + longitude);
        }
    }

    public double distanceTo(CoordenadaGPS outra) {
        double lat1 = Math.toRadians(latitude);
        double lat2 = Math.toRadians(outra.latitude);
        double difLat = Math.toRadians(outra.latitude - latitude);
        double difLon = Math.toRadians(outra.longitude - longitude);

        double a = Math.sin(difLat / 2) * Math.sin(difLat / 2)
                + Math.cos(lat1) * Math.cos(lat2) * Math.sin(difLon / 2) * Math.sin(difLon / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return RAIO_TERRA_KM * c;
    }
}
```

No teste, a distância em linha reta entre Uberlândia (-18.9186, -48.2772) e São Paulo (-23.5505, -46.6333) deu 542,5 km.

---

**Enunciado:**
> 2. Criar um Value Object Senha que:
> - Exija no mínimo 8 caracteres;
> - Armazena apenas o hash da senha.

**Resolução:**

O construtor é privado e a criação é pelo método `Senha.criar(texto)`, que confere o tamanho e já transforma a senha em hash SHA-256. O texto puro não fica guardado em lugar nenhum. Para conferir um login, o método `confere` gera o hash da tentativa e compara com o hash guardado. O `toString` não mostra nada da senha.

Arquivo: `codigo/questao2/Senha.java`

```java
public final class Senha {

    private final String hash;

    private Senha(String hash) {
        this.hash = hash;
    }

    public static Senha criar(String textoPuro) {
        if (textoPuro == null || textoPuro.length() < 8) {
            throw new IllegalArgumentException("Senha deve ter no mínimo 8 caracteres");
        }
        return new Senha(gerarHash(textoPuro));
    }

    public boolean confere(String tentativa) {
        return tentativa != null && hash.equals(gerarHash(tentativa));
    }

    public String getHash() {
        return hash;
    }

    private static String gerarHash(String texto) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] bytes = md.digest(texto.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(bytes);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 não disponível", e);
        }
    }

    // equals e hashCode comparam pelo hash
    // toString devolve "Senha[****]"
}
```

Num sistema de verdade o ideal seria usar um algoritmo próprio para senha, como BCrypt, que coloca um "salt" diferente em cada hash. Usei o SHA-256 porque já vem no Java e não precisa de biblioteca.

---

**Enunciado:**
> 3. Crie um Value Object para E-mail que:
> - Não permita emails sem "@";
> - Exija o formato usuario@dominio;
> - Permita apenas letras, números, ponto e sublinhado para usuario e dominio.

**Resolução:**

A validação usa a expressão regular `^[A-Za-z0-9._]+@[A-Za-z0-9._]+$`: um ou mais caracteres permitidos, um `@` só, e mais caracteres permitidos depois. O e-mail é guardado em minúsculo, porque `Geo@UFU.br` e `geo@ufu.br` são o mesmo endereço.

Arquivo: `codigo/questao2/Email.java`

```java
public record Email(String endereco) {

    private static final String FORMATO = "^[A-Za-z0-9._]+@[A-Za-z0-9._]+$";

    public Email {
        if (endereco == null || !endereco.contains("@")) {
            throw new IllegalArgumentException("E-mail precisa ter @");
        }
        if (!endereco.matches(FORMATO)) {
            throw new IllegalArgumentException("E-mail fora do formato usuario@dominio: " + endereco);
        }
        endereco = endereco.toLowerCase();
    }

    public String usuario() {
        return endereco.substring(0, endereco.indexOf('@'));
    }

    public String dominio() {
        return endereco.substring(endereco.indexOf('@') + 1);
    }
}
```

No teste, `geovanna.ufu.br`, `geo@`, `geo-x@ufu.br` (tem hífen) e `geo@ufu@br` (dois @) foram rejeitados.

---

## Questão 3 - Atividade:: Mais sobre Objetos de Valor (2)

**Enunciado:**
> 4. Implemente um Value Object Temperatura com:
> - Validação: -273.15°C (zero absoluto) e lançamento de exceção para valores inválidos;
> - Conversão com toFahrenheit().

**Resolução:**

A temperatura é guardada em Celsius e o construtor rejeita qualquer valor abaixo de -273,15 °C. A conversão usa F = C × 9/5 + 32. O método `somar` mostra a imutabilidade: em vez de mudar o objeto, ele devolve uma temperatura nova.

Arquivo: `codigo/questao3/Temperatura.java`

```java
public record Temperatura(double celsius) {

    public static final double ZERO_ABSOLUTO = -273.15;

    public Temperatura {
        if (celsius < ZERO_ABSOLUTO) {
            throw new IllegalArgumentException("Temperatura abaixo do zero absoluto: " + celsius + "°C");
        }
    }

    public double toFahrenheit() {
        return celsius * 9 / 5 + 32;
    }

    public Temperatura somar(double graus) {
        return new Temperatura(celsius + graus);
    }
}
```

No teste, 25 °C deu 77 °F e `new Temperatura(-300)` lançou a exceção.

---

## Questão 4 - Atividade:: Implementando uma Entidade

**Enunciado:**
> 1. Implemente uma entidade Livro para um sistema de biblioteca;
> 2. Considere que o id é definido pelo código ISBN, validado no construtor da classe e lançando uma exceção caso o código seja inválido;
> 3. Implemente a regra que devolva a citação do livro, por padrão, em formato ABNT.

**Resolução:**

O Livro é uma Entidade porque é identificado pelo ISBN. O título, a editora ou o local podem ser corrigidos no cadastro e ele continua sendo o mesmo livro. Por isso o `isbn` é `final` e o `equals`/`hashCode` usam só ele.

O ISBN é validado no construtor, aceitando ISBN-10 ou ISBN-13, com ou sem hífen. Além do tamanho, o código confere o dígito verificador:
- ISBN-13: os dígitos são multiplicados por 1 e 3 alternadamente e a soma tem que ser múltiplo de 10.
- ISBN-10: os dígitos são multiplicados de 10 até 1 e a soma tem que ser múltiplo de 11 (o último pode ser X, que vale 10).

A citação segue a NBR 6023: `SOBRENOME, Nome. Título: subtítulo. 2. ed. Local: Editora, ano.` Com até três autores, todos aparecem separados por ponto e vírgula. Com mais de três, aparece o primeiro e "et al.". A 1ª edição não é indicada. (Na ABNT o título fica em negrito, mas como o método devolve texto simples isso fica para quem for exibir.)

Arquivo: `codigo/questao4/Livro.java`

```java
public class Livro {

    private final String isbn; // identidade
    private String titulo;
    private String subtitulo;
    private List<String> autores; // "SOBRENOME, Nome"
    private int edicao;
    private String local;
    private String editora;
    private int ano;

    public Livro(String isbn, String titulo, String subtitulo, List<String> autores,
                 int edicao, String local, String editora, int ano) {
        this.isbn = validarIsbn(isbn);
        this.titulo = Objects.requireNonNull(titulo, "título obrigatório");
        this.subtitulo = subtitulo;
        if (autores == null || autores.isEmpty()) {
            throw new IllegalArgumentException("Livro precisa de pelo menos um autor");
        }
        this.autores = List.copyOf(autores);
        this.edicao = edicao;
        this.local = local;
        this.editora = editora;
        this.ano = ano;
    }

    private static String validarIsbn(String isbn) {
        if (isbn == null) {
            throw new IllegalArgumentException("ISBN não pode ser nulo");
        }
        String limpo = isbn.replace("-", "").replace(" ", "").toUpperCase();

        if (limpo.matches("\\d{13}") && isbn13Valido(limpo)) {
            return limpo;
        }
        if (limpo.matches("\\d{9}[\\dX]") && isbn10Valido(limpo)) {
            return limpo;
        }
        throw new IllegalArgumentException("ISBN inválido: " + isbn);
    }

    private static boolean isbn13Valido(String isbn) {
        int soma = 0;
        for (int i = 0; i < 13; i++) {
            int digito = isbn.charAt(i) - '0';
            soma += (i % 2 == 0) ? digito : digito * 3;
        }
        return soma % 10 == 0;
    }

    private static boolean isbn10Valido(String isbn) {
        int soma = 0;
        for (int i = 0; i < 10; i++) {
            char c = isbn.charAt(i);
            int valor = (c == 'X') ? 10 : c - '0';
            soma += valor * (10 - i);
        }
        return soma % 11 == 0;
    }

    public String citacao() {
        StringBuilder sb = new StringBuilder();
        if (autores.size() <= 3) {
            sb.append(String.join("; ", autores));
        } else {
            sb.append(autores.get(0)).append(" et al");
        }
        sb.append(". ");

        sb.append(titulo);
        if (subtitulo != null && !subtitulo.isBlank()) {
            sb.append(": ").append(subtitulo);
        }
        sb.append(". ");

        if (edicao > 1) {
            sb.append(edicao).append(". ed. ");
        }
        sb.append(local).append(": ").append(editora).append(", ").append(ano).append(".");
        return sb.toString();
    }

    public void atualizarEditora(String novaEditora, String novoLocal) {
        this.editora = Objects.requireNonNull(novaEditora);
        this.local = Objects.requireNonNull(novoLocal);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Livro)) return false;
        return isbn.equals(((Livro) o).isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isbn);
    }
}
```

Saída do teste, usando dois livros das referências da aula 7.1:

```
KHONONOV, Vlad. Aprenda Domain-Driven Design: alinhando arquitetura de software e estratégia de negócios. Rio de Janeiro: Alta Books, 2024.
FORD, Neal et al. Arquitetura de software: as partes difíceis. Rio de Janeiro: Alta Books, 2024.
Mesmo livro? true
Erro esperado: ISBN inválido: 9788550819687
```

---

## Questão 5 - Atividade:: Mais sobre Entidades

**Enunciado:**
> 1. Implemente uma entidade ReservaHotel com:
> - Identidade: UUID.
> - Regra: Não pode ser cancelada após check-in.

**Resolução:**

O `id` é um UUID gerado no construtor e é `final`. O ciclo de vida da reserva fica no enum `StatusReserva` (CONFIRMADA, CHECK_IN_REALIZADO, CHECK_OUT_REALIZADO, CANCELADA), e cada mudança de estado é um método da própria entidade, que confere se a mudança é permitida. Assim a regra não fica espalhada no sistema e a classe não é anêmica.

Arquivo: `codigo/questao5/ReservaHotel.java`

```java
public class ReservaHotel {

    private final UUID id;
    private final String hospede;
    private final int numeroQuarto;
    private LocalDate dataEntrada;
    private LocalDate dataSaida;
    private StatusReserva status;

    public ReservaHotel(String hospede, int numeroQuarto, LocalDate dataEntrada, LocalDate dataSaida) {
        this.id = UUID.randomUUID();
        this.hospede = Objects.requireNonNull(hospede);
        this.numeroQuarto = numeroQuarto;
        validarDatas(dataEntrada, dataSaida);
        this.dataEntrada = dataEntrada;
        this.dataSaida = dataSaida;
        this.status = StatusReserva.CONFIRMADA;
    }

    public void fazerCheckIn() {
        if (status != StatusReserva.CONFIRMADA) {
            throw new IllegalStateException("Check-in só é feito em reserva confirmada. Status atual: " + status);
        }
        status = StatusReserva.CHECK_IN_REALIZADO;
    }

    public void fazerCheckOut() {
        if (status != StatusReserva.CHECK_IN_REALIZADO) {
            throw new IllegalStateException("Não dá para fazer check-out sem check-in");
        }
        status = StatusReserva.CHECK_OUT_REALIZADO;
    }

    public void cancelar() {
        if (status == StatusReserva.CHECK_IN_REALIZADO || status == StatusReserva.CHECK_OUT_REALIZADO) {
            throw new IllegalStateException("Reserva não pode ser cancelada após o check-in");
        }
        if (status == StatusReserva.CANCELADA) {
            throw new IllegalStateException("Reserva já está cancelada");
        }
        status = StatusReserva.CANCELADA;
    }

    public void alterarDatas(LocalDate novaEntrada, LocalDate novaSaida) {
        if (status != StatusReserva.CONFIRMADA) {
            throw new IllegalStateException("Só dá para alterar datas de reserva confirmada");
        }
        validarDatas(novaEntrada, novaSaida);
        this.dataEntrada = novaEntrada;
        this.dataSaida = novaSaida;
    }

    // equals e hashCode usam só o id
}
```

No teste, a reserva cancelada antes do check-in ficou como CANCELADA, e a que já tinha feito check-in lançou "Reserva não pode ser cancelada após o check-in".

---

**Enunciado:**
> 2. No contexto de publicações acadêmicas, científicas e documentos digitais faça uma análise sobre os códigos ISBN, ISSN e DOI. Como eles poderiam ser utilizados na implementação de diferentes entidades? Dê exemplos práticos.

**Resolução:**

**ISBN (International Standard Book Number)**
Identifica um livro, e cada edição e formato (impresso, e-book) recebe um ISBN diferente. Hoje tem 13 dígitos com dígito verificador no final. Serve de identidade para a entidade **Livro** (ou Edição), como foi feito na questão 4. Ex.: num sistema de biblioteca, `Livro` com id `9788550819686`. Os exemplares físicos do mesmo livro precisam de outro id (como o número de tombo), porque todos têm o mesmo ISBN.

**ISSN (International Standard Serial Number)**
Identifica uma publicação seriada, como uma revista ou periódico científico, e não cada número ou artigo dela. Tem 8 dígitos no formato `1234-567X`, e o último é verificador (pode ser X). Serve de identidade para a entidade **Periódico**. Ex.: num sistema de avaliação de produção acadêmica, `Periodico` identificado pelo ISSN, com nome e classificação. Os volumes e números da revista ficam ligados a ele.

**DOI (Digital Object Identifier)**
Identifica um objeto digital de forma permanente, como um artigo, capítulo, tese ou conjunto de dados. Tem o formato `10.prefixo/sufixo` e pode ser acessado por `https://doi.org/` + DOI, que redireciona para onde o documento está, mesmo se o site da editora mudar. Serve de identidade para entidades como **Artigo** ou **ConjuntoDeDados**. Ex.: num repositório de artigos, `Artigo` com id `10.3390/smartcities4040070` (o artigo da plataforma de insônia citado na aula 7.1), guardando o ISSN do periódico onde saiu.

Na implementação, os três podem ser Objetos de Valor (`Isbn`, `Issn`, `Doi`), cada um validando o seu formato no construtor, e usados como identidade das entidades. Um exemplo de modelo:
- `Livro(Isbn id, ...)`
- `Periodico(Issn id, ...)`
- `Artigo(Doi id, Issn periodicoId, ...)`, guardando o id do periódico e não o objeto inteiro.
- `CapituloDeLivro(Doi id, Isbn livroId, ...)`, já que capítulos também podem ter DOI.

Um cuidado é que nem toda publicação tem esses códigos. Muito trabalho de conclusão de curso ou artigo de evento não tem DOI. Nesses casos é melhor a entidade ter um UUID próprio e deixar o DOI como atributo opcional.

---

## Questão 6 - Atividade:: Implementando um Agregado

**Enunciado:**
> 1. Implemente um agregado para o contexto de um sistema de reserva de passagens, considerando elementos como Reserva, Voo, Passageiro.
> 2. Garanta que a reserva de um passageiro só pode ser confirmada se o voo não estiver lotado.

**Resolução:**

A raiz do agregado é o **Voo**, porque a regra de lotação depende de todas as reservas do voo juntas. Se cada Reserva se confirmasse sozinha, ela não saberia quantas já foram confirmadas.

- **Voo (raiz):** guarda a capacidade e a lista de reservas. É o único ponto de acesso de fora: `reservar`, `confirmarReserva` e `cancelarReserva`.
- **Reserva (entidade interna):** tem código UUID e status (PENDENTE, CONFIRMADA, CANCELADA). O construtor e os métodos `confirmar` e `cancelar` não são públicos, então só o Voo consegue mexer nela.
- **Passageiro (objeto de valor):** nome e documento, sem ciclo de vida dentro do agregado.

A invariante fica em `confirmarReserva`: se o número de confirmadas já chegou na capacidade, lança exceção. A lista de reservas é devolvida com `Collections.unmodifiableList`, para ninguém adicionar ou remover reserva sem passar pelo Voo.

Arquivo principal: `codigo/questao6/Voo.java` (também `Reserva.java`, `Passageiro.java`, `StatusReserva.java`)

```java
public record Passageiro(String nome, String documento) { ... }

public class Reserva {
    private final UUID codigo;
    private final Passageiro passageiro;
    private final String assento;
    private StatusReserva status;

    Reserva(Passageiro passageiro, String assento) { ... status = PENDENTE; }

    void confirmar() {
        if (status != StatusReserva.PENDENTE) {
            throw new IllegalStateException("Só reserva pendente pode ser confirmada");
        }
        status = StatusReserva.CONFIRMADA;
    }

    void cancelar() {
        status = StatusReserva.CANCELADA;
    }
}

public class Voo {

    private final String codigoVoo;
    private final String origem;
    private final String destino;
    private final LocalDateTime partida;
    private final int capacidade;
    private final List<Reserva> reservas = new ArrayList<>();

    public UUID reservar(Passageiro passageiro, String assento) {
        boolean assentoOcupado = reservas.stream()
                .anyMatch(r -> r.getAssento().equals(assento) && r.getStatus() != StatusReserva.CANCELADA);
        if (assentoOcupado) {
            throw new IllegalStateException("Assento " + assento + " já está reservado");
        }
        Reserva reserva = new Reserva(passageiro, assento);
        reservas.add(reserva);
        return reserva.getCodigo();
    }

    // invariante: só confirma se o voo não estiver lotado
    public void confirmarReserva(UUID codigoReserva) {
        if (estaLotado()) {
            throw new IllegalStateException("Voo " + codigoVoo + " lotado. Reserva não pode ser confirmada");
        }
        buscar(codigoReserva).confirmar();
    }

    public void cancelarReserva(UUID codigoReserva) {
        buscar(codigoReserva).cancelar();
    }

    public boolean estaLotado() {
        return quantidadeConfirmadas() >= capacidade;
    }

    public long quantidadeConfirmadas() {
        return reservas.stream().filter(r -> r.getStatus() == StatusReserva.CONFIRMADA).count();
    }

    public List<Reserva> getReservas() {
        return Collections.unmodifiableList(reservas);
    }
}
```

Saída do teste, com um voo de 2 lugares:

```
Voo G3 1234 UDI -> GRU em 2026-12-20T08:30 (2/2 confirmados)
Erro esperado: Voo G3 1234 lotado. Reserva não pode ser confirmada
Voo G3 1234 UDI -> GRU em 2026-12-20T08:30 (2/2 confirmados)
  Geovanna | assento 1A | CONFIRMADA
  Ana | assento 1B | CANCELADA
  Carlos | assento 2A | CONFIRMADA
```

A terceira reserva só conseguiu ser confirmada depois que uma das outras foi cancelada.

---

## Questão 7 - Atividade:: Mais sobre Agregados

**Enunciado:**
> 1. Implemente um agregado para um sistema bancário onde:
> - Raiz: ContaBancária
> - Invariante: saldo nunca pode ser negativo.
> - Métodos: depositar(), sacar() (validando saldo).

**Resolução:**

A `ContaBancaria` é a raiz e o saldo só muda por `depositar` e `sacar`. Não existe `setSaldo`. O `sacar` confere se o saldo é suficiente antes de subtrair, então a conta nunca fica negativa. Cada operação gera uma `Movimentacao`, que é um objeto de valor interno do agregado e funciona como o extrato. Usei `BigDecimal` para não ter erro de arredondamento com dinheiro.

Arquivo: `codigo/questao7/ContaBancaria.java` (também `Movimentacao.java`)

```java
public record Movimentacao(String tipo, BigDecimal valor, LocalDateTime dataHora) { }

public class ContaBancaria {

    private final UUID id;
    private final String titular;
    private BigDecimal saldo = BigDecimal.ZERO;
    private final List<Movimentacao> movimentacoes = new ArrayList<>();

    public ContaBancaria(String titular) {
        this.id = UUID.randomUUID();
        this.titular = Objects.requireNonNull(titular);
    }

    public void depositar(BigDecimal valor) {
        validarValor(valor);
        saldo = saldo.add(valor);
        movimentacoes.add(new Movimentacao("DEPOSITO", valor, LocalDateTime.now()));
    }

    public void sacar(BigDecimal valor) {
        validarValor(valor);
        if (saldo.compareTo(valor) < 0) {
            throw new IllegalStateException("Saldo insuficiente. Saldo: " + saldo + ", saque: " + valor);
        }
        saldo = saldo.subtract(valor);
        movimentacoes.add(new Movimentacao("SAQUE", valor, LocalDateTime.now()));
    }

    private void validarValor(BigDecimal valor) {
        if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Valor tem que ser maior que zero");
        }
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public List<Movimentacao> getMovimentacoes() {
        return Collections.unmodifiableList(movimentacoes);
    }
}
```

No teste, depois de depositar 500,00 e sacar 120,50 o saldo ficou 379,50. O saque de 1000 foi recusado e o saldo continuou 379,50.

---

**Enunciado:**
> 2. Implemente um agregado para um sistema de bibliotecas onde:
> - Raiz: Biblioteca
> - Entidade interna: Livro (não pode ser emprestado diretamente, só pela raiz).
> - Value Object: ISBN (identificador imutável do livro).

**Resolução:**

- **ISBN (objeto de valor):** `record` que valida os 13 dígitos e o dígito verificador. Por ser `record`, é imutável e pode ser usado como chave do mapa do acervo.
- **Livro (entidade interna):** identificado pelo ISBN. O construtor e os métodos `marcarEmprestado` e `marcarDevolvido` não são públicos, então de fora do pacote não dá para criar nem emprestar um livro direto.
- **Biblioteca (raiz):** guarda o acervo e oferece `cadastrarLivro`, `emprestar` e `devolver`. Ela não deixa cadastrar dois livros com o mesmo ISBN, e o próprio Livro não deixa ser emprestado duas vezes.

Arquivos: `codigo/questao7/ISBN.java`, `Livro.java`, `Biblioteca.java`

```java
public record ISBN(String codigo) {
    public ISBN {
        if (codigo == null) throw new IllegalArgumentException("ISBN nulo");
        codigo = codigo.replace("-", "");
        if (!codigo.matches("\\d{13}") || !digitoValido(codigo)) {
            throw new IllegalArgumentException("ISBN inválido: " + codigo);
        }
    }
    // digitoValido: pesos 1 e 3, soma múltiplo de 10
}

public class Livro {
    private final ISBN isbn;
    private final String titulo;
    private boolean emprestado;

    Livro(ISBN isbn, String titulo) { ... }

    void marcarEmprestado() {
        if (emprestado) throw new IllegalStateException("Livro já está emprestado: " + titulo);
        emprestado = true;
    }

    void marcarDevolvido() {
        if (!emprestado) throw new IllegalStateException("Livro não está emprestado: " + titulo);
        emprestado = false;
    }
}

public class Biblioteca {

    private final String nome;
    private final Map<ISBN, Livro> acervo = new LinkedHashMap<>();

    public void cadastrarLivro(ISBN isbn, String titulo) {
        if (acervo.containsKey(isbn)) {
            throw new IllegalStateException("Já existe livro com o ISBN " + isbn.codigo());
        }
        acervo.put(isbn, new Livro(isbn, titulo));
    }

    public void emprestar(ISBN isbn) {
        buscar(isbn).marcarEmprestado();
    }

    public void devolver(ISBN isbn) {
        buscar(isbn).marcarDevolvido();
    }

    public Collection<Livro> getAcervo() {
        return Collections.unmodifiableCollection(acervo.values());
    }
}
```

No teste, com dois livros cadastrados, depois de um empréstimo ficou 1 disponível. Tentar emprestar o mesmo livro de novo deu erro, e depois da devolução voltaram a ser 2 disponíveis.

---

## Referências

- Slides da aula 6.1 — Design Tático e Padrões de Modelos de Domínio (Objetos de Valor, Entidades e Agregados), Prof. Victor Sobreira
- ABNT NBR 6023:2018: Informação e documentação, Referências, Elaboração
- ISBN: https://www.cblservicos.org.br/isbn/
- ISSN: https://www.issn.org/
- DOI: https://www.doi.org/
