# Modelagem — Resolução da Atividade Aula 6.2

**Aluno(a):** Geovanna
**Matrícula:** 32421BSI006
**Curso:** Bacharelado em Sistemas de Informação (BSI) — UFU
**Data de entrega:** [07/12/2026]
**Professor(a):** Victor Sobreira

---

## Sumário

- [Atividade:: Implementando um Serviço](#questão-1---atividade-implementando-um-serviço)
- [Atividade:: Mais sobre serviços](#questão-2---atividade-mais-sobre-serviços)
- [Atividade:: Implementando um Evento](#questão-3---atividade-implementando-um-evento)
- [Atividade:: Mais sobre Evento](#questão-4---atividade-mais-sobre-evento)
- [Atividade:: Implementando uma Fábrica](#questão-5---atividade-implementando-uma-fábrica)
- [Atividade:: Mais sobre Fábricas](#questão-6---atividade-mais-sobre-fábricas)
- [Atividade:: Implementando um Repositório](#questão-7---atividade-implementando-um-repositório)
- [Atividade:: Mais sobre Repositório](#questão-8---atividade-mais-sobre-repositório)

Os códigos estão na pasta `codigo/`, um por questão, cada um com uma classe `TesteQuestaoN` que roda os casos de teste. Todos foram compilados e executados com Java 17. Nas questões 7 e 8 as classes do Hibernate foram compiladas com a API do Jakarta Persistence (`jakarta.persistence-api-3.1.0.jar`), e o teste roda com a implementação em memória (questão 7) e em arquivo (questão 8), que não precisam de banco.

---

## Questão 1 - Atividade:: Implementando um Serviço

**Enunciado:**
> 1. Considere o contexto de um sistema de bibliotecas e implemente:
> - um ServicoEmprestimo que utiliza Livro, Usuario e Emprestimo para efetuar a operação emprestarLivro.

**Resolução:**

Emprestar um livro não é responsabilidade só do Livro nem só do Usuário: a operação precisa olhar os dois e ainda criar o Emprestimo. Por isso ela fica num Serviço de Domínio. O `ServicoEmprestimo` não tem atributos, tudo chega por parâmetro, então ele é sem estado como o slide pede. As mudanças de estado continuam nas entidades (`livro.marcarEmprestado()`), o serviço só coordena.

Arquivo: `codigo/questao1/ServicoEmprestimo.java`

```java
public class ServicoEmprestimo {

    public Emprestimo emprestarLivro(Livro livro, Usuario usuario, LocalDate dataEmprestimo) {
        if (!usuario.estaRegular()) {
            throw new UsuarioIrregularException(usuario.getNome());
        }
        if (!livro.estaDisponivel()) {
            throw new LivroIndisponivelException(livro.getTitulo());
        }

        LocalDate devolucao = dataEmprestimo.plusDays(usuario.getTipo().getDiasDePrazo());

        livro.marcarEmprestado();
        return new Emprestimo(livro, usuario, dataEmprestimo, devolucao);
    }
}
```

---

**Enunciado:**
> 2. Considere que:
> - Um livro só pode ser emprestado se estiver disponível.
> - O usuário deve estar em situação regular para realizar um empréstimo.
> - A data de devolução depende do tipo de usuário.
> - Exceções devem ser lançadas para tentativas de empréstimo com usuário irregular ou livro indisponível.

**Resolução:**

**Livro disponível:** o `Livro` tem o atributo `disponivel` e o método `estaDisponivel()`. O serviço confere antes, e o próprio `marcarEmprestado()` também recusa se o livro já estiver emprestado.

**Usuário regular:** o `Usuario` sabe se está regular pelo método `estaRegular()`, que é falso se ele tiver multa pendente ou estiver bloqueado.

**Data de devolução por tipo:** o enum `TipoUsuario` guarda o prazo de cada tipo, então para mudar um prazo só muda o enum.

```java
public enum TipoUsuario {
    ALUNO_GRADUACAO(7),
    ALUNO_POS(14),
    PROFESSOR(30);
    ...
}
```

**Exceções:** foram criadas duas, `UsuarioIrregularException` e `LivroIndisponivelException`. Com nomes próprios fica claro na hora de tratar o erro qual regra foi quebrada.

Saída do teste:

```
Empréstimo de "Aprenda Domain-Driven Design" para Geovanna em 2026-12-07, devolver até 2026-12-14
Empréstimo de "Arquitetura de software: as partes difíceis" para Victor em 2026-12-07, devolver até 2027-01-06
Erro esperado: Livro indisponível para empréstimo: Aprenda Domain-Driven Design
Erro esperado: Usuário em situação irregular (multa ou bloqueio): Carlos
```

---

## Questão 2 - Atividade:: Mais sobre serviços

**Enunciado:**
> 1. Implemente um serviço de ConversorMoeda capaz de realizar conversão de valores entre diferentes moedas, baseado em diferentes taxas de câmbio.

**Resolução:**

Converter dinheiro não pertence ao `Dinheiro` em si, porque depende de uma cotação que vem de fora e muda todo dia. Por isso é um Serviço. Para ele continuar sem estado, a cotação não fica guardada num atributo (o slide fala para evitar `private BigDecimal taxaAtual`). Ela vem por parâmetro numa `TabelaCambio`, que é um objeto de valor com as cotações de um dia. Assim o mesmo conversor funciona com qualquer tabela.

A tabela guarda quanto vale cada moeda em reais. Para converter de dólar para euro, o serviço passa o valor para reais e depois para euro, sem precisar ter a taxa de todos os pares de moedas.

Arquivos: `codigo/questao2/ConversorMoeda.java`, `Dinheiro.java`, `TabelaCambio.java`

```java
public record Dinheiro(BigDecimal valor, String moeda) { ... } // moeda com 3 letras, ex.: BRL

public record TabelaCambio(LocalDate data, Map<String, BigDecimal> valorEmReais) {
    public BigDecimal cotacao(String moeda) {
        if (moeda.equals("BRL")) return BigDecimal.ONE;
        BigDecimal taxa = valorEmReais.get(moeda);
        if (taxa == null) throw new IllegalArgumentException("Sem cotação para " + moeda + " em " + data);
        return taxa;
    }
}

public class ConversorMoeda {

    public Dinheiro converter(Dinheiro origem, String moedaDestino, TabelaCambio tabela) {
        if (origem.moeda().equals(moedaDestino)) {
            return origem;
        }
        BigDecimal emReais = origem.valor().multiply(tabela.cotacao(origem.moeda()));
        BigDecimal convertido = emReais.divide(tabela.cotacao(moedaDestino), 2, RoundingMode.HALF_EVEN);
        return new Dinheiro(convertido, moedaDestino);
    }
}
```

Saída do teste, com cotações inventadas (1 USD = 5,40 BRL e 1 EUR = 6,30 BRL):

```
USD 100.00 = BRL 540.00
USD 100.00 = EUR 85.71
BRL 1000.00 = USD 185.19
Erro esperado: Sem cotação para JPY em 2026-12-07
```

---

**Enunciado:**
> 2. Implemente um serviço de AnaliseCredito que avalia se um empréstimo deve ser concedido a um cliente, considerando seu histórico de compras, dívidas ativas, salário e valor do empréstimo.

**Resolução:**

A decisão junta dados do cliente com o pedido de empréstimo, então também é um Serviço de Domínio. Ele devolve um `ResultadoAnalise` com aprovado ou não e o motivo, para o atendente conseguir explicar a decisão ao cliente.

Regras que usei (valores do exercício):
- Sem salário informado: reprovado.
- Mais de 2 compras pagas com atraso no histórico: reprovado.
- Cliente sem nenhum histórico de compras: pode pedir no máximo 3 salários.
- A parcela nova somada às parcelas das dívidas que ele já tem não pode passar de 30% do salário.

Arquivo: `codigo/questao2/AnaliseCredito.java` (também `ClienteCredito.java` e `ResultadoAnalise.java`)

```java
public class AnaliseCredito {

    private static final BigDecimal LIMITE_COMPROMETIMENTO = new BigDecimal("0.30");
    private static final int MAX_ATRASOS = 2;
    private static final BigDecimal MULTIPLO_SEM_HISTORICO = new BigDecimal("3");

    public ResultadoAnalise avaliar(ClienteCredito cliente, BigDecimal valorEmprestimo, int prazoMeses) {
        if (cliente.salarioMensal().compareTo(BigDecimal.ZERO) <= 0) {
            return new ResultadoAnalise(false, "Cliente sem renda informada");
        }
        if (cliente.comprasPagasComAtraso() > MAX_ATRASOS) {
            return new ResultadoAnalise(false, "Histórico com mais de " + MAX_ATRASOS + " compras pagas com atraso");
        }

        boolean semHistorico = cliente.comprasPagasEmDia() + cliente.comprasPagasComAtraso() == 0;
        BigDecimal maximoSemHistorico = cliente.salarioMensal().multiply(MULTIPLO_SEM_HISTORICO);
        if (semHistorico && valorEmprestimo.compareTo(maximoSemHistorico) > 0) {
            return new ResultadoAnalise(false, "Sem histórico de compras, o máximo é " + maximoSemHistorico);
        }

        BigDecimal parcela = valorEmprestimo.divide(BigDecimal.valueOf(prazoMeses), 2, RoundingMode.HALF_EVEN);
        BigDecimal totalMensal = parcela.add(cliente.parcelasDeDividasAtivas());
        BigDecimal comprometimento = totalMensal.divide(cliente.salarioMensal(), 4, RoundingMode.HALF_EVEN);

        if (comprometimento.compareTo(LIMITE_COMPROMETIMENTO) > 0) {
            return new ResultadoAnalise(false, "Comprometeria " + porcentagem(comprometimento) + " do salário");
        }
        return new ResultadoAnalise(true, "Aprovado. Parcela de " + parcela
                + ", comprometimento de " + porcentagem(comprometimento));
    }
}
```

Saída do teste:

```
Bom pagador: aprovado=true, Aprovado. Parcela de 500.00, comprometimento de 20.0%
Endividado: aprovado=false, Comprometeria 35.0% do salário
Com atrasos: aprovado=false, Histórico com mais de 2 compras pagas com atraso
Sem histórico: aprovado=false, Sem histórico de compras, o máximo é 6000
```

---

## Questão 3 - Atividade:: Implementando um Evento

**Enunciado:**
> 1. Considere o contexto de um sistema de hotel:
> - Implemente um evento representativo para ReservaConfirmada:
> - Considere informações como: identificação da reserva, do cliente, datas de entrada e saída, custo total;

**Resolução:**

O evento é um `record`, então é imutável, e o nome está no passado porque registra algo que já aconteceu. Ele leva só os dados que quem for reagir precisa: id da reserva, id do cliente, datas, custo total e quando aconteceu. O cliente vai pelo id e não pelo objeto inteiro, para o evento não ficar pesado.

Arquivo: `codigo/questao3/ReservaConfirmada.java`

```java
public interface DomainEvent {
    LocalDateTime ocorridoEm();
}

public record ReservaConfirmada(
        UUID reservaId,
        String clienteId,
        LocalDate dataEntrada,
        LocalDate dataSaida,
        BigDecimal custoTotal,
        LocalDateTime ocorridoEm) implements DomainEvent {
}
```

---

**Enunciado:**
> 2. Considere ainda um agregado representativo da reserva, contendo uma funcionalidade para gerar a confirmação de reserva.

**Resolução:**

A `Reserva` é a raiz do agregado. O método `confirmar()` confere se a reserva ainda não foi confirmada, calcula o custo total (diárias × valor da diária) e registra o evento numa lista interna. Depois, quem salvar a reserva chama `retirarEventos()` e publica os eventos, por exemplo para mandar o e-mail de confirmação ao cliente e avisar a governança do hotel. Assim a Reserva não precisa conhecer essas outras partes.

Arquivo: `codigo/questao3/Reserva.java`

```java
public class Reserva {

    private final UUID id;
    private final String clienteId;
    private final int numeroQuarto;
    private final LocalDate dataEntrada;
    private final LocalDate dataSaida;
    private final BigDecimal valorDiaria;
    private boolean confirmada;
    private final List<DomainEvent> eventos = new ArrayList<>();

    public BigDecimal custoTotal() {
        long diarias = ChronoUnit.DAYS.between(dataEntrada, dataSaida);
        return valorDiaria.multiply(BigDecimal.valueOf(diarias));
    }

    public ReservaConfirmada confirmar() {
        if (confirmada) {
            throw new IllegalStateException("Reserva já foi confirmada");
        }
        confirmada = true;
        ReservaConfirmada evento = new ReservaConfirmada(
                id, clienteId, dataEntrada, dataSaida, custoTotal(), LocalDateTime.now());
        eventos.add(evento);
        return evento;
    }

    public List<DomainEvent> retirarEventos() {
        List<DomainEvent> copia = List.copyOf(eventos);
        eventos.clear();
        return copia;
    }
}
```

No teste, uma reserva de 20/12 a 23/12 com diária de 250,00 gerou o evento com custo total de 750,00. Tentar confirmar de novo lançou "Reserva já foi confirmada".

---

## Questão 4 - Atividade:: Mais sobre Evento

**Enunciado:**
> 1. Implemente um evento EstoqueAbaixoDoMinimo:
> - Dados: produtoId, quantidadeAtual, quantidadeMinima.
> - Regra: Disparar apenas quando: quantidadeAtual < quantidadeMinima.

**Resolução:**

O evento é um `record` com os três dados pedidos e a data. O construtor recusa criar o evento se a quantidade não estiver abaixo do mínimo, porque o evento tem que representar um fato verdadeiro.

Quem dispara é a entidade `ItemEstoque`, no método `retirar`. Ela só registra o evento no momento em que o estoque passa de "ok" para "abaixo do mínimo". Se continuar vendendo com o estoque já baixo, o aviso não se repete a cada venda. Depois de uma reposição, se cair de novo, dispara de novo.

Arquivos: `codigo/questao4/EstoqueAbaixoDoMinimo.java`, `ItemEstoque.java`

```java
public record EstoqueAbaixoDoMinimo(
        String produtoId,
        int quantidadeAtual,
        int quantidadeMinima,
        LocalDateTime ocorridoEm) {

    public EstoqueAbaixoDoMinimo {
        if (quantidadeAtual >= quantidadeMinima) {
            throw new IllegalArgumentException("Estoque não está abaixo do mínimo");
        }
    }
}

public class ItemEstoque {
    ...
    public void retirar(int quantidade) {
        if (quantidade <= 0 || quantidade > quantidadeAtual) {
            throw new IllegalArgumentException("Quantidade inválida para retirada");
        }
        boolean estavaOk = quantidadeAtual >= quantidadeMinima;
        quantidadeAtual -= quantidade;

        if (estavaOk && quantidadeAtual < quantidadeMinima) {
            eventos.add(new EstoqueAbaixoDoMinimo(produtoId, quantidadeAtual, quantidadeMinima, LocalDateTime.now()));
        }
    }
}
```

Saída do teste (estoque inicial 20, mínimo 5):

```
Depois de tirar 10: 10 | eventos: []
Depois de tirar 6: 4 | eventos: [EstoqueAbaixoDoMinimo[produtoId=PROD-10, quantidadeAtual=4, quantidadeMinima=5, ...]]
Depois de tirar 1: 3 | eventos: []
Depois de repor e tirar 9: 4 | eventos: [EstoqueAbaixoDoMinimo[produtoId=PROD-10, quantidadeAtual=4, quantidadeMinima=5, ...]]
```

---

## Questão 5 - Atividade:: Implementando uma Fábrica

**Enunciado:**
> 1. Considere o contexto de um Sistema de RH envolvendo a geração de uma folha de pagamento para um funcionário, com base nas horas trabalhadas, salário base, horas extras e aplicação de impostos.

**Resolução:**

Montar uma folha tem vários passos que dependem uns dos outros: calcular o valor da hora, separar horas normais e extras, somar o bruto, descontar o INSS e depois calcular o IR em cima do bruto menos o INSS. Se cada parte do sistema fizesse essa conta do seu jeito, cada uma poderia chegar num valor diferente. Por isso a criação fica numa Fábrica, e a `FolhaPagamento` já nasce com todos os valores calculados e consistentes.

Os objetos usados:
- **Funcionario:** matrícula, nome, salário base e carga horária mensal (ex.: 220 h).
- **RegrasImposto:** alíquotas usadas no cálculo. São simplificadas para o exercício (INSS de 11% com teto, IR de 15% sobre o que passar da faixa de isenção, hora extra com 50% a mais), não é a tabela oficial completa.
- **FolhaPagamento:** resultado, um `record` imutável.

---

**Enunciado:**
> 2. Implemente uma fábrica capaz de gerar folhas de pagamento, parametrizada pelo funcionário e quantidade de horas trabalhadas, considerando também os demais itens citados.

**Resolução:**

Usei uma classe dedicada (`FolhaPagamentoFabrica`) e não um método estático, porque a lógica é mais complexa e as regras de imposto entram no construtor da fábrica. O método `gerar` recebe o funcionário e as horas trabalhadas, como o enunciado pede (e a competência, que é o mês da folha).

Arquivo: `codigo/questao5/FolhaPagamentoFabrica.java`

```java
public class FolhaPagamentoFabrica {

    private final RegrasImposto regras;

    public FolhaPagamentoFabrica(RegrasImposto regras) {
        this.regras = regras;
    }

    public FolhaPagamento gerar(Funcionario funcionario, int horasTrabalhadas, YearMonth competencia) {
        if (horasTrabalhadas < 0) {
            throw new IllegalArgumentException("Horas trabalhadas não podem ser negativas");
        }

        BigDecimal valorHora = funcionario.salarioBase()
                .divide(BigDecimal.valueOf(funcionario.cargaHorariaMensal()), 4, RoundingMode.HALF_EVEN);

        int horasNormais = Math.min(horasTrabalhadas, funcionario.cargaHorariaMensal());
        int horasExtras = Math.max(0, horasTrabalhadas - funcionario.cargaHorariaMensal());

        BigDecimal valorNormais = dinheiro(valorHora.multiply(BigDecimal.valueOf(horasNormais)));
        BigDecimal valorExtras = dinheiro(valorHora
                .multiply(BigDecimal.ONE.add(regras.adicionalHoraExtra()))
                .multiply(BigDecimal.valueOf(horasExtras)));
        BigDecimal bruto = valorNormais.add(valorExtras);

        BigDecimal inss = dinheiro(bruto.multiply(regras.aliquotaInss())).min(regras.tetoInss());

        BigDecimal baseIr = bruto.subtract(inss);
        BigDecimal irrf = BigDecimal.ZERO.setScale(2);
        if (baseIr.compareTo(regras.faixaIsencaoIrrf()) > 0) {
            irrf = dinheiro(baseIr.subtract(regras.faixaIsencaoIrrf()).multiply(regras.aliquotaIrrf()));
        }

        BigDecimal liquido = bruto.subtract(inss).subtract(irrf);

        return new FolhaPagamento(funcionario, competencia, horasTrabalhadas, horasExtras,
                valorNormais, valorExtras, bruto, inss, irrf, liquido);
    }
}
```

Saída do teste, para uma funcionária com salário de 4.400,00, 220 h de carga e 230 h trabalhadas:

```
Folha 2026-11 - Ana
  horas trabalhadas: 230 (extras: 10)
  horas normais: 4400.00
  horas extras:  300.00
  bruto:         4700.00
  INSS:         -517.00
  IRRF:         -252.45
  líquido:       3930.55
```

Conferindo: a hora vale 4400 / 220 = 20,00, e a hora extra vale 30,00, então 10 extras dão 300,00. O INSS é 11% de 4700 = 517,00. O IR é 15% de (4700 − 517 − 2500) = 252,45.

---

## Questão 6 - Atividade:: Mais sobre Fábricas

**Enunciado:**
> 1. Implemente uma NotaFiscalFabrica considerando:
> - Validação: Itens não podem ser vazios.
> - Calcule impostos automaticamente.

**Resolução:**

A fábrica é um método estático `NotaFiscalFabrica.criar(cliente, itens)`. Ela recusa a lista de itens vazia e calcula os impostos na hora da criação: ICMS de 18% sobre os produtos e ISS de 5% sobre os serviços (alíquotas simplificadas do exercício). Cada `ItemNota` também se valida (quantidade e valor maiores que zero). Assim não existe nota fiscal sem item ou com imposto calculado errado.

Arquivo: `codigo/questao6/NotaFiscalFabrica.java` (também `ItemNota.java`, `NotaFiscal.java`, `TipoItem.java`)

```java
public class NotaFiscalFabrica {

    private static final BigDecimal ICMS = new BigDecimal("0.18");
    private static final BigDecimal ISS = new BigDecimal("0.05");

    public static NotaFiscal criar(String cpfCnpjCliente, List<ItemNota> itens) {
        if (itens == null || itens.isEmpty()) {
            throw new IllegalArgumentException("Nota fiscal precisa ter pelo menos um item");
        }
        if (cpfCnpjCliente == null || cpfCnpjCliente.isBlank()) {
            throw new IllegalArgumentException("CPF/CNPJ do cliente é obrigatório");
        }

        BigDecimal totalProdutos = somar(itens, TipoItem.PRODUTO);
        BigDecimal totalServicos = somar(itens, TipoItem.SERVICO);

        BigDecimal icms = totalProdutos.multiply(ICMS).setScale(2, RoundingMode.HALF_EVEN);
        BigDecimal iss = totalServicos.multiply(ISS).setScale(2, RoundingMode.HALF_EVEN);

        return new NotaFiscal(UUID.randomUUID(), cpfCnpjCliente, itens,
                totalProdutos.add(totalServicos).setScale(2), icms, iss, icms.add(iss), LocalDateTime.now());
    }

    private static BigDecimal somar(List<ItemNota> itens, TipoItem tipo) {
        return itens.stream()
                .filter(i -> i.tipo() == tipo)
                .map(ItemNota::subtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
```

No teste, uma nota com notebook (3000,00), dois mouses (50,00 cada) e uma instalação de software (200,00) deu itens de 3300,00, ICMS de 558,00 (18% de 3100) e ISS de 10,00 (5% de 200). Com a lista vazia lançou "Nota fiscal precisa ter pelo menos um item".

---

## Questão 7 - Atividade:: Implementando um Repositório

**Enunciado:**
> 1. Considere o contexto de um Sistema Bancário contendo um agregado para ContaBancaria

**Resolução:**

A `ContaBancaria` é a raiz do agregado e fica no pacote `dominio`. Diferente da aula 6.1, aqui a conta tem um limite (cheque especial), então o saldo pode ficar negativo até esse limite. Isso é o que faz sentido para a busca de contas negativas pedida no próximo item. A regra continua na própria conta: o `sacar` não deixa passar do saldo mais o limite.

```java
public class ContaBancaria {

    private final String numero;
    private final String titularCpf;
    private BigDecimal saldo;
    private final BigDecimal limite;

    public void sacar(BigDecimal valor) {
        validar(valor);
        if (saldo.add(limite).compareTo(valor) < 0) {
            throw new IllegalStateException("Saque passa do limite da conta " + numero);
        }
        saldo = saldo.subtract(valor);
    }

    public boolean estaNegativa() {
        return saldo.compareTo(BigDecimal.ZERO) < 0;
    }
    ...
}
```

---

**Enunciado:**
> 2. Apresente a implementação de ContaBancariaRepositorio acompanhada de uma implementação de persistência usando Hibernate (ou outro mecanismo de persistência que tenha maior familiaridade), com destaque para uma operação de busca para contas com saldo negativo.

**Resolução:**

**Interface no domínio:** `ContaBancariaRepositorio` usa nomes do negócio (`adicionar`, `buscarPorNumero`, `buscarComSaldoNegativo`) e não tem nada de Hibernate nem SQL.

```java
package dominio;

public interface ContaBancariaRepositorio {

    void adicionar(ContaBancaria conta);

    void atualizar(ContaBancaria conta);

    Optional<ContaBancaria> buscarPorNumero(String numero);

    List<ContaBancaria> buscarComSaldoNegativo();
}
```

**Implementação com Hibernate na infraestrutura:** para não colocar `@Entity` e `@Table` na classe do domínio (um dos cuidados do slide), criei a `ContaBancariaJpa`, que é só para persistência. O repositório converte de um para o outro. A busca de contas negativas é uma consulta JPQL com `WHERE c.saldo < 0`, ordenada da mais negativa para a menos negativa.

```java
package infraestrutura;

@Entity
@Table(name = "conta_bancaria")
public class ContaBancariaJpa {

    @Id
    @Column(name = "numero", length = 20)
    private String numero;

    @Column(name = "titular_cpf", nullable = false, length = 11)
    private String titularCpf;

    @Column(name = "saldo", nullable = false, precision = 15, scale = 2)
    private BigDecimal saldo;

    @Column(name = "limite", nullable = false, precision = 15, scale = 2)
    private BigDecimal limite;
    ...
}

public class ContaBancariaRepositorioHibernate implements ContaBancariaRepositorio {

    private final EntityManager em;

    public ContaBancariaRepositorioHibernate(EntityManager em) {
        this.em = em;
    }

    @Override
    public void adicionar(ContaBancaria conta) {
        em.getTransaction().begin();
        em.persist(paraJpa(conta));
        em.getTransaction().commit();
    }

    @Override
    public Optional<ContaBancaria> buscarPorNumero(String numero) {
        ContaBancariaJpa jpa = em.find(ContaBancariaJpa.class, numero);
        return Optional.ofNullable(jpa).map(this::paraDominio);
    }

    // busca de contas com saldo negativo
    @Override
    public List<ContaBancaria> buscarComSaldoNegativo() {
        return em.createQuery(
                        "SELECT c FROM ContaBancariaJpa c WHERE c.saldo < 0 ORDER BY c.saldo",
                        ContaBancariaJpa.class)
                .getResultList()
                .stream()
                .map(this::paraDominio)
                .toList();
    }

    private ContaBancariaJpa paraJpa(ContaBancaria c) {
        return new ContaBancariaJpa(c.getNumero(), c.getTitularCpf(), c.getSaldo(), c.getLimite());
    }

    private ContaBancaria paraDominio(ContaBancariaJpa j) {
        return new ContaBancaria(j.getNumero(), j.getTitularCpf(), j.getSaldo(), j.getLimite());
    }
    // atualizar() busca a ContaBancariaJpa pelo número e troca o saldo dentro de uma transação
}
```

O `persistence.xml` de exemplo (PostgreSQL) está em `codigo/questao7/META-INF/`.

Também fiz uma `ContaBancariaRepositorioMemoria`, que implementa a mesma interface com um `Map`. Ela foi usada no teste para rodar sem banco, e mostra a vantagem do padrão: o código que usa o repositório é o mesmo, só muda a implementação passada.

Saída do teste:

```
Contas com saldo negativo:
  Conta 0002-2 (titular 22222222222) saldo=-800
  Conta 0001-1 (titular 11111111111) saldo=-250
Busca por número: Conta 0003-3 (titular 33333333333) saldo=50
```

---

## Questão 8 - Atividade:: Mais sobre Repositório

**Enunciado:**
> 1. Implemente ProdutoRepositorio:
> - Interface: `List<Produto> buscarPorFaixaDePreço(BigDecimal min, BigDecimal max)`
> - Implementação 1: Hibernate com @NamedQuery
> - Implementação 2: Com recuperação dos objetos de um arquivo onde foram serializados.

**Resolução:**

**Interface (domínio):** escrevi o método como `buscarPorFaixaDePreco`, sem o "ç", para evitar problema de codificação no código. O `Produto` é um `record` e implementa `Serializable` para a implementação 2 conseguir gravar ele no arquivo.

```java
package dominio;

public record Produto(String codigo, String nome, BigDecimal preco) implements Serializable { ... }

public interface ProdutoRepositorio {

    void adicionar(Produto produto);

    List<Produto> buscarPorFaixaDePreco(BigDecimal min, BigDecimal max);
}
```

**Implementação 1 (Hibernate com @NamedQuery):** a consulta fica declarada com nome na entidade de persistência `ProdutoJpa`, e o repositório só chama ela pelo nome com `createNamedQuery`, passando os parâmetros `min` e `max`.

```java
@Entity
@Table(name = "produto")
@NamedQuery(
        name = "Produto.buscarPorFaixaDePreco",
        query = "SELECT p FROM ProdutoJpa p WHERE p.preco BETWEEN :min AND :max ORDER BY p.preco")
public class ProdutoJpa {
    @Id
    private String codigo;
    @Column(nullable = false)
    private String nome;
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal preco;
    ...
}

public class ProdutoRepositorioHibernate implements ProdutoRepositorio {

    private final EntityManager em;

    @Override
    public List<Produto> buscarPorFaixaDePreco(BigDecimal min, BigDecimal max) {
        return em.createNamedQuery("Produto.buscarPorFaixaDePreco", ProdutoJpa.class)
                .setParameter("min", min)
                .setParameter("max", max)
                .getResultList()
                .stream()
                .map(p -> new Produto(p.getCodigo(), p.getNome(), p.getPreco()))
                .toList();
    }
    ...
}
```

**Implementação 2 (arquivo serializado):** a lista de produtos é gravada num arquivo com `ObjectOutputStream`. Na busca, o arquivo é lido com `ObjectInputStream`, os objetos são recuperados e filtrados pela faixa de preço.

```java
public class ProdutoRepositorioArquivo implements ProdutoRepositorio {

    private final Path arquivo;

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
```

No teste, foram gravados caderno (25,90), mochila (149,90), caneta (3,50) e calculadora (89,00). Um segundo repositório, lendo o mesmo arquivo, buscou a faixa de 10 a 100 e recuperou só o caderno e a calculadora.

---

## Referências

- Slides da aula 6.2 — Design Tático e Padrões de Modelos de Domínio (Serviços, Eventos, Fábricas e Repositórios), Prof. Victor Sobreira
- Jakarta Persistence 3.1: https://jakarta.ee/specifications/persistence/3.1/
- Hibernate ORM: https://hibernate.org/orm/documentation/
