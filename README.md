# Relatório de Atividades e Autoavaliação: Modelagem de Domínio

**Aluna:** Geovanna de Oliveira Xavier
**Matrícula:** 32421BSI006
**Curso:** Bacharelado em Sistemas de Informação (BSI), UFU
**Disciplina:** Modelagem de Domínio
**Professor:** Victor Sobreira
**Repositório:** https://github.com/GeovannaOliveiraXavier/AtividadesModelagem
**Vídeo de apresentação:** https://youtu.be/xyziMsJh4XY

---

## Sumário

- [Como o repositório está organizado](#como-o-repositório-está-organizado)
- [Tabela de autoavaliação](#tabela-de-autoavaliação)
- [Resumo da nota por aula](#resumo-da-nota-por-aula)
- [Aula 1.1: Introdução à Modelagem de Domínio](#aula-11-introdução-à-modelagem-de-domínio)
- [Aula 1.2: Modelos Mentais](#aula-12-modelos-mentais)
- [Aula 1.3: Histórico da Modelagem](#aula-13-histórico-da-modelagem)
- [Aula 2.1: Introdução ao DDD](#aula-21-introdução-ao-ddd)
- [Aula 4.1: Contextos Delimitados e Subdomínios](#aula-41-contextos-delimitados-e-subdomínios)
- [Aula 5.1: Mapa de Contextos](#aula-51-mapa-de-contextos)
- [Aula 6.1: Design Tático (Objetos de Valor, Entidades e Agregados)](#aula-61-design-tático-objetos-de-valor-entidades-e-agregados)
- [Aula 6.2: Design Tático (Serviços, Eventos, Fábricas e Repositórios)](#aula-62-design-tático-serviços-eventos-fábricas-e-repositórios)
- [Aula 7.2: Arquitetura e Modelos de Domínio](#aula-72-arquitetura-e-modelos-de-domínio)
- [Aulas sem atividades](#aulas-sem-atividades)

---

## Como o repositório está organizado

Há uma pasta para cada aula. Dentro de cada uma:

```
AULA X.Y/
├── resolucao.md      respostas, com uma seção para cada atividade
├── imagens/          diagramas e prints usados nas respostas
├── modelos/          arquivos .cml do ContextMapper (aula 5.1)
└── codigo/           código Java, uma subpasta por questão (aulas 6.1 e 6.2)
```

Nas aulas 6.1 e 6.2, cada pasta `codigo/questaoN` tem uma classe `TesteQuestaoN` com um `main` que roda os casos válidos e os inválidos. Para executar (Java 17), a partir da pasta da aula:

```
javac -encoding UTF-8 -d out codigo/questao6/*.java
java -cp out TesteQuestao6
```

**Critério da autoavaliação (definido pelo professor):** 5 = 100% das atividades da aula; 4 = 80% ou mais; 3 = 50% ou mais; 2 = 30% ou mais; 1 = 10% ou mais; 0 = não realizada ou menos de 10%.

As datas e horários da tabela são os dos commits em que cada aula foi enviada ao repositório.

---

## Tabela de autoavaliação

| Aula | Atividade | Autoavaliação | Justificativa | Data/Hora completada | Link para o registro |
|---|---|:---:|---|---|---|
| 1.1 | Conceito de Modelos | 5 | Modelos com propósito, utilidade e características específicas e comuns (DER e Google Maps registrados no .md). | 03/09/2026 22:09 | [Atividade 1](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%201.1/resolucao.md#atividade-1--conceito-de-modelos) |
| 1.1 | Exemplos de Modelos | 5 | Três modelos (mapa da cidade, rotas de avião, fluxograma) com propósito, vantagens e desvantagens. | 03/09/2026 22:09 | [Atividade 2](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%201.1/resolucao.md#atividade-2--exemplos-de-modelos-gerais) |
| 1.1 | Representando Modelos Computacionais | 5 | Quick Sort explicado nas quatro perspectivas, com tabela comparativa. | 03/09/2026 22:09 | [Atividade 3](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%201.1/resolucao.md#atividade-3--representando-modelos-computacionais) |
| 1.1 | Por que Modelar? | 5 | Três modelos analisados pelos propósitos da modelagem, com uma alternativa para cada. | 03/09/2026 22:09 | [Atividade 4](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%201.1/resolucao.md#atividade-4--por-que-modelar) |
| 1.1 | Conceitos Básicos (app de entrega) | 5 | Cenário de uso, elementos do domínio e diagrama do modelo mental. | 03/09/2026 22:09 | [Atividade 5](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%201.1/resolucao.md#atividade-5--conceitos-básicos-app-de-entrega-de-comida) |
| 1.2 | Como funciona a Netflix? (1) | 5 | Modelo em papel da Netflix registrado como imagem. | 15/09/2026 21:33 | [Questão 1](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%201.2/resolucao.md#questão-1) |
| 1.2 | Como funciona a Netflix? (2) | 5 | Atividade em colaboração: comparação com os modelos dos colegas, discussão de semelhanças e diferenças e modelo combinado, feitos em sala de aula. | 15/09/2026 21:33 | [Questão 2](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%201.2/resolucao.md#questão-2) |
| 1.2 | Como funciona a Netflix? (3) | 5 | Comparativo dos modelos apresentados e qual é o melhor para cada público. | 15/09/2026 21:33 | [Questão 2](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%201.2/resolucao.md#questão-2) |
| 1.2 | Como funciona o Uber? (1) | 5 | Modelo em papel do Uber registrado como imagem. | 15/09/2026 21:33 | [Questão 3](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%201.2/resolucao.md#questão-3) |
| 1.2 | Como funciona o Uber? (2) | 5 | Atividade em colaboração: comparação com os modelos dos colegas e modelo combinado, feitos em sala de aula. | 15/09/2026 21:33 | [Questão 3](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%201.2/resolucao.md#questão-3) |
| 1.2 | Modelos Mentais (1) | 5 | Netflix e Uber recriados no Draw.io (item 1). O refinamento dos esboços discutidos com os colegas (item 2) foi feito em sala de aula. | 15/09/2026 21:33 | [Questão 4](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%201.2/resolucao.md#questão-4) |
| 1.2 | Modelos Mentais (2) | 5 | Exercício repetido com o Spotify, com texto e diagrama. | 15/09/2026 21:33 | [Questão 4](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%201.2/resolucao.md#questão-4) |
| 1.3 | Origens e Evolução (itens 1 a 4) | 5 | Técnicas por década, recursos de referência, propósito e relevância atual, e ilustração dos modelos. | 23/09/2026 15:40 | [Resolução](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%201.3/resolucao-atividade-AULA1.3.md) |
| 2.1 | Analogia | 5 | Os três itens respondidos (estrada antiga x estrada planejada). | 02/10/2026 15:27 | [Questão 1](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%202.1/resolucao.md#questão-1--ddd-por-quê-atividade-analogia) |
| 2.1 | Exemplos práticos | 5 | Resumo dos casos, conceitos de DDD identificados e dois casos de sucesso (iFood e The Guardian). | 02/10/2026 15:27 | [Questão 2](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%202.1/resolucao.md#questão-2--atividade-exemplos-práticos) |
| 2.1 | Limitações | 5 | Casos de falha, causas e alternativas adotadas. | 02/10/2026 15:27 | [Questão 3](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%202.1/resolucao.md#questão-3--atividade-limitações) |
| 2.1 | Domínio Central | 5 | Conceitos do domínio central de um e-commerce, justificativa e o que fica de fora. | 02/10/2026 15:27 | [Questão 4](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%202.1/resolucao.md#questão-4--atividade-domínio-central) |
| 2.1 | Linguagem Ubíqua | 5 | Termo "Voo" em quatro áreas diferentes e os domínios onde se aplica. | 02/10/2026 15:27 | [Questão 5](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%202.1/resolucao.md#questão-5--atividade-linguagem-ubíqua) |
| 2.1 | Reflexão (1) e (2) | 5 | Os seis itens respondidos, incluindo a Grande Bola de Lama e como lidar com ela. | 02/10/2026 15:27 | [Questão 6](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%202.1/resolucao.md#questão-6--atividade-reflexão-1) |
| 2.1 | Aplicando DDD (1) e (2) | 5 | Os cinco itens para transporte de passageiros e repetição para entrega de comida. | 02/10/2026 15:27 | [Questão 7](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%202.1/resolucao.md#questão-7--atividade-aplicando-ddd) |
| 4.1 | Diferencial Competitivo | 5 | Diferencial e subdomínio principal de Petrobras, Nubank, Tesla e Netflix. | 02/10/2026 15:58 | [Questão 1](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%204.1/resolucao.md#questão-1---atividade-diferencial-competitivo) |
| 4.1 | Identificar e Classificar Subdomínios (1) | 5 | Gigmaster: domínio, subdomínios classificados e decisões de design. | 02/10/2026 15:58 | [Questão 2](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%204.1/resolucao.md#questão-2---atividade-identificar-e-classificar-subdomínios) |
| 4.1 | Identificar e Classificar Subdomínios (2) | 5 | BusVNext: domínio, subdomínios classificados e decisões de design. | 02/10/2026 15:58 | [Questão 3](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%204.1/resolucao.md#questão-3---atividade-identificar-e-classificar-subdomínios-2) |
| 5.1 | ContextMapper | 5 | Plugin instalado no Eclipse, exemplo da seguradora carregado e mapa gerado (com prints). | 25/11/2026 20:53 | [Questão 1](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%205.1/resolucao.md#questão-1---atividade-contextmapper) |
| 5.1 | Parceria e Núcleo Compartilhado (1) | 5 | Diferença, situações de uso, benefícios e riscos, e exemplos. | 25/11/2026 20:53 | [Questão 2](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%205.1/resolucao.md#questão-2---atividade-parceria-e-núcleo-compartilhado-1) |
| 5.1 | Parceria e Núcleo Compartilhado (2) | 5 | Parceria entre Pedidos e Logística, com o fluxo passo a passo. | 25/11/2026 20:53 | [Questão 3](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%205.1/resolucao.md#questão-3---atividade-parceria-e-núcleo-compartilhado-2) |
| 5.1 | Parceria e Núcleo Compartilhado (3) | 5 | Plano do Núcleo Compartilhado e diagrama gerado de `modelos/questao4.cml`. | 25/11/2026 20:53 | [Questão 4](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%205.1/resolucao.md#questão-4---atividade-parceria-e-núcleo-compartilhado-3) |
| 5.1 | CF e ACL (1) | 5 | Diferença, situações de uso, benefícios e riscos. | 25/11/2026 20:53 | [Questão 5](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%205.1/resolucao.md#questão-5---atividade-cf-e-acl-1) |
| 5.1 | CF e ACL (2) | 5 | Conformista e ACL para Frotas, Rotas e Pedágios, com diagrama de `modelos/questao6.cml`. | 25/11/2026 20:53 | [Questão 6](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%205.1/resolucao.md#questão-6---atividade-cf-e-acl-2) |
| 5.1 | ACL, OHS e PL (1) | 5 | Diferença entre PL e OHS, uso junto com ACL, benefícios e riscos. | 25/11/2026 20:53 | [Questão 7](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%205.1/resolucao.md#questão-7---atividade-acl-ohs-e-pl-1) |
| 5.1 | ACL, OHS e PL (2) | 5 | API do Catálogo (OHS + PL em JSON) e ACL para o estoque legado, com diagrama de `modelos/questao8.cml`. | 25/11/2026 20:53 | [Questão 8](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%205.1/resolucao.md#questão-8---atividade-acl-ohs-e-pl-2) |
| 5.1 | C/S, SW e SK (1) | 5 | Diferença, situações de uso e combinação no mesmo mapa. | 25/11/2026 20:53 | [Questão 9](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%205.1/resolucao.md#questão-9---atividade-cs-sw-e-sk-1) |
| 5.1 | C/S, SW e SK (2) | 5 | Plano de SK para a clínica, contextos em SW e diagrama de `modelos/questao10.cml`. | 25/11/2026 20:53 | [Questão 10](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%205.1/resolucao.md#questão-10---atividade-cs-sw-e-sk-2) |
| 6.1 | Implementando um Value Object | 5 | CPF como classe imutável e como `record`, com teste. | 07/12/2026 19:14 | [Questão 1](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%206.1/resolucao.md#questão-1---atividade-implementando-um-value-object) |
| 6.1 | Mais sobre Objetos de Valor (1) | 5 | CoordenadaGPS com `distanceTo`, Senha com hash e E-mail, com testes. | 07/12/2026 19:14 | [Questão 2](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%206.1/resolucao.md#questão-2---atividade-mais-sobre-objetos-de-valor-1) |
| 6.1 | Mais sobre Objetos de Valor (2) | 5 | Temperatura com validação do zero absoluto e `toFahrenheit`, com teste. | 07/12/2026 19:14 | [Questão 3](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%206.1/resolucao.md#questão-3---atividade-mais-sobre-objetos-de-valor-2) |
| 6.1 | Implementando uma Entidade | 5 | Livro identificado pelo ISBN (com dígito verificador) e citação ABNT, com teste. | 07/12/2026 19:14 | [Questão 4](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%206.1/resolucao.md#questão-4---atividade-implementando-uma-entidade) |
| 6.1 | Mais sobre Entidades | 5 | ReservaHotel com UUID e regra de cancelamento, e análise de ISBN, ISSN e DOI. | 07/12/2026 19:14 | [Questão 5](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%206.1/resolucao.md#questão-5---atividade-mais-sobre-entidades) |
| 6.1 | Implementando um Agregado | 5 | Agregado Voo/Reserva/Passageiro com a regra de lotação, com teste. | 07/12/2026 19:14 | [Questão 6](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%206.1/resolucao.md#questão-6---atividade-implementando-um-agregado) |
| 6.1 | Mais sobre Agregados | 5 | ContaBancaria (saldo nunca negativo) e Biblioteca/Livro/ISBN, com testes. | 07/12/2026 19:14 | [Questão 7](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%206.1/resolucao.md#questão-7---atividade-mais-sobre-agregados) |
| 6.2 | Implementando um Serviço | 5 | ServicoEmprestimo sem estado, com as quatro regras e exceções próprias, com teste. | 07/12/2026 19:14 | [Questão 1](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%206.2/resolucao.md#questão-1---atividade-implementando-um-serviço) |
| 6.2 | Mais sobre serviços | 5 | ConversorMoeda e AnaliseCredito, com testes. | 07/12/2026 19:14 | [Questão 2](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%206.2/resolucao.md#questão-2---atividade-mais-sobre-serviços) |
| 6.2 | Implementando um Evento | 5 | Evento ReservaConfirmada gerado pelo agregado Reserva, com teste. | 07/12/2026 19:14 | [Questão 3](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%206.2/resolucao.md#questão-3---atividade-implementando-um-evento) |
| 6.2 | Mais sobre Evento | 5 | EstoqueAbaixoDoMinimo disparado só na passagem para abaixo do mínimo, com teste. | 07/12/2026 19:14 | [Questão 4](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%206.2/resolucao.md#questão-4---atividade-mais-sobre-evento) |
| 6.2 | Implementando uma Fábrica | 5 | FolhaPagamentoFabrica com horas extras, INSS e IR, com conferência dos valores. | 07/12/2026 19:14 | [Questão 5](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%206.2/resolucao.md#questão-5---atividade-implementando-uma-fábrica) |
| 6.2 | Mais sobre Fábricas | 5 | NotaFiscalFabrica que recusa nota sem itens e calcula ICMS e ISS, com teste. | 07/12/2026 19:14 | [Questão 6](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%206.2/resolucao.md#questão-6---atividade-mais-sobre-fábricas) |
| 6.2 | Implementando um Repositório | 5 | Interface no domínio, implementação Hibernate com busca de saldo negativo e versão em memória para o teste. | 07/12/2026 19:14 | [Questão 7](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%206.2/resolucao.md#questão-7---atividade-implementando-um-repositório) |
| 6.2 | Mais sobre Repositório | 5 | ProdutoRepositorio com @NamedQuery e com arquivo serializado, com teste. | 07/12/2026 19:14 | [Questão 8](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%206.2/resolucao.md#questão-8---atividade-mais-sobre-repositório) |
| 7.2 | Arquitetura (1) | 5 | Estilos e padrões de quatro artigos, com vantagens e desvantagens citadas pelos autores. | 07/12/2026 19:14 | [Questão 1](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%207.2/resolucao.md#questão-1---atividade-arquitetura-1) |
| 7.2 | Arquitetura (2) | 5 | Análise de dois projetos próprios e propostas de melhoria com camadas, Repository e Hexagonal. | 07/12/2026 19:14 | [Questão 2](https://github.com/GeovannaOliveiraXavier/AtividadesModelagem/blob/master/AULA%207.2/resolucao.md#questão-2---atividade-arquitetura-2) |

---

## Resumo da nota por aula

| Aula | Tema | Atividades | Feitas | % | Nota |
|---|---|:---:|:---:|:---:|:---:|
| 1.1 | Introdução à Modelagem de Domínio | 5 | 5 | 100% | **5** |
| 1.2 | Modelos Mentais | 7 | 7 (3 em colaboração, em sala) | 100% | **5** |
| 1.3 | Histórico da Modelagem | 1 (4 itens) | 1 | 100% | **5** |
| 2.1 | Introdução ao DDD | 7 | 7 | 100% | **5** |
| 4.1 | Contextos Delimitados e Subdomínios | 3 | 3 | 100% | **5** |
| 5.1 | Mapa de Contextos | 10 | 10 | 100% | **5** |
| 6.1 | Design Tático I | 7 | 7 | 100% | **5** |
| 6.2 | Design Tático II | 8 | 8 | 100% | **5** |
| 7.2 | Arquitetura (Estilos e Padrões) | 2 | 2 | 100% | **5** |

---

## Aula 1.1: Introdução à Modelagem de Domínio

Pasta: [`AULA 1.1`](AULA%201.1/) · Resolução: [`resolucao.md`](AULA%201.1/resolucao.md)

### 1.1.1 Conceito de Modelos
**Solução:** escolhi o Diagrama Entidade-Relacionamento (usado em Banco de Dados) e o Google Maps, descrevendo o propósito e as características de cada um (simplicidade, abstração e formalidade).
**Anotações:** os modelos escondem detalhes para destacar o que importa: o DER mostra só a estrutura dos dados e o Maps mostra só ruas, distâncias e sentido.

### 1.1.2 Exemplos de Modelos
**Solução:** mapa de uma cidade, mapa de rotas de avião e fluxograma, cada um com propósito, como ajudou a entender, vantagens e desvantagens.
**Anotações:** todo modelo tem uma desvantagem ligada ao que ele deixa de fora. O fluxograma, por exemplo, fica difícil de ler quando o processo tem muitas decisões.

### 1.1.3 Representando Modelos Computacionais
**Solução:** Quick Sort em linguagem natural, em diagrama livre, em pseudocódigo e em diagrama formal, com uma tabela comparando clareza, público, curva de aprendizado, recursos e contexto.
**Anotações:** não existe uma representação melhor em tudo. A linguagem natural serve para leigos mas é ambígua, e o pseudocódigo é preciso mas só programadores leem. A escolha depende de quem vai ler o modelo.

### 1.1.4 Por que Modelar?
**Solução:** Merge Sort, Diagrama de Classes UML e DER analisados pelos propósitos (entendimento, comunicação, análise, projeto e documentação), cada um com uma representação alternativa.
**Anotações:** um modelo pode complementar outro. O diagrama de classes mostra a estrutura, e o de sequência mostra a interação que o de classes não mostra.

### 1.1.5 Conceitos Básicos (app de entrega)
**Solução:** cenário do pedido até a entrega, com atores, artefatos, ações e relacionamentos, e diagrama do modelo mental.
**Anotações:** foi o primeiro contato com a ideia de domínio: identificar atores (cliente, restaurante, entregador) e o objeto central que passa entre eles (o pedido).

---

## Aula 1.2: Modelos Mentais

Pasta: [`AULA 1.2`](AULA%201.2/) · Resolução: [`resolucao.md`](AULA%201.2/resolucao.md)

### 1.2.1 Como funciona a Netflix? (1)
**Solução:** desenho em papel de como eu entendo o funcionamento da Netflix.

### 1.2.2 Como funciona a Netflix? (2)
**Solução:** atividade feita em colaboração, em sala de aula: comparei meu modelo com os dos colegas, discutimos semelhanças e diferenças e se seria possível montar um modelo combinado e melhor. Por ser uma discussão em grupo, não foi descrita no `resolucao.md`.

### 1.2.3 Como funciona a Netflix? (3)
**Solução:** comparação entre o infográfico, a arquitetura do sistema e o modelo de negócios.
**Anotações:** o melhor modelo depende de quem vai usar: o infográfico serve para o usuário comum, a arquitetura para o desenvolvedor e o modelo de negócios para quem quer entender a empresa.

### 1.2.4 Como funciona o Uber? (1)
**Solução:** desenho em papel do funcionamento do Uber.

### 1.2.5 Como funciona o Uber? (2)
**Solução:** atividade feita em colaboração, em sala de aula: comparação com os modelos dos colegas, discussão de semelhanças e diferenças e definição de um modelo combinado. Por ser uma discussão em grupo, não foi descrita no `resolucao.md`.

### 1.2.6 Modelos Mentais (1)
**Solução:** Netflix e Uber recriados no Draw.io.
**Anotações:** na ferramenta o diagrama fica mais organizado e fácil de corrigir, mas no papel eu consigo pensar mais rápido. O item 2, refinar os esboços discutidos com os colegas, foi feito junto com a discussão em sala.

### 1.2.7 Modelos Mentais (2)
**Solução:** exercício repetido com o Spotify, com explicação e diagrama.
**Anotações:** o Spotify tem uma parte parecida com a Netflix (catálogo e streaming) e uma parte própria (recomendação pelo histórico e pelas playlists).

---

## Aula 1.3: Histórico da Modelagem

Pasta: [`AULA 1.3`](AULA%201.3/) · Resolução: [`resolucao-atividade-AULA1.3.md`](AULA%201.3/resolucao-atividade-AULA1.3.md)

### 1.3.1 Origens e Evolução
**Solução:** técnicas por década (DFD e DER nos anos 70; orientação a objetos nos anos 80; Booch, OMT, OOSE e UML nos anos 90; ágil, DDD, C4 e ArchiMate depois de 2000), livros e recursos de referência, propósito e relevância atual, e imagem com exemplos de modelos.
**Anotações:** cada técnica nasceu para resolver um problema da época. O DER continua sendo a base de bancos relacionais, enquanto a UML hoje é usada de forma mais enxuta, só com os diagramas essenciais.

---

## Aula 2.1: Introdução ao DDD

Pasta: [`AULA 2.1`](AULA%202.1/) · Resolução: [`resolucao.md`](AULA%202.1/resolucao.md)

### 2.1.1 Analogia
**Solução:** comparação entre estrada feita sobre caminho de carroça e estrada planejada.
**Anotações:** a estrada planejada é como modelar o sistema a partir do domínio: dá mais trabalho no começo, mas evita problemas depois.

### 2.1.2 Exemplos práticos
**Solução:** resumo dos casos, conceitos de DDD presentes (domínio, linguagem ubíqua, contextos delimitados, eventos) e dois casos de sucesso: iFood e The Guardian.

### 2.1.3 Limitações
**Solução:** casos em que o DDD não deu certo (MVP de startup e sistema CRUD simples), causas e alternativas.
**Anotações:** DDD não serve para tudo. Em sistema simples ou com regras mudando toda semana ele vira excesso de engenharia.

### 2.1.4 Domínio Central
**Solução:** domínio central de um e-commerce (produtos, pedidos e entregas), justificativa e o que fica de fora (mapas e pagamentos).

### 2.1.5 Linguagem Ubíqua
**Solução:** o termo "Voo" em Controle de Tráfego, Passagens, Faturamento e Manutenção, e os domínios onde se aplica.
**Anotações:** a mesma palavra pode ter significados diferentes em cada área, e isso é o que justifica separar em contextos.

### 2.1.6 Reflexão (1) e (2)
**Solução:** análise do sistema Scrum que foi acumulando pagamentos, suporte, RH e fóruns no mesmo modelo.
**Anotações:** é o caminho para a Grande Bola de Lama. A saída é separar em contextos delimitados, isolar domínios de suporte e genéricos, ter uma linguagem por contexto e usar um mapa de contextos.

### 2.1.7 Aplicando DDD (1) e (2)
**Solução:** domínio central de transporte de passageiros (corrida, pareamento, preço dinâmico), domínios do entorno, ligações entre eles e termos com sentidos diferentes ("Motorista" e "Tarifa"). Depois, o mesmo exercício para entrega de comida.

---

## Aula 4.1: Contextos Delimitados e Subdomínios

Pasta: [`AULA 4.1`](AULA%204.1/) · Resolução: [`resolucao.md`](AULA%204.1/resolucao.md)

### 4.1.1 Diferencial Competitivo
**Solução:** diferencial e subdomínio principal de Petrobras, Nubank, Tesla e Netflix.

### 4.1.2 Identificar e Classificar Subdomínios (1): Gigmaster
**Solução:** domínio de venda de ingressos. Principal: recomendação com dados anônimos. Genéricos: criptografia e pagamentos. Suporte: histórico de shows.
**Anotações:** a classificação define a decisão de design: o principal é feito dentro da empresa, o genérico é comprado ou integrado e o de suporte pode ser simples ou terceirizado.

### 4.1.3 Identificar e Classificar Subdomínios (2): BusVNext
**Solução:** domínio de transporte por ônibus sob demanda. Principal: roteamento em tempo real. Genérico: dados de trânsito. Suporte: promoções e agendamento.

---

## Aula 5.1: Mapa de Contextos

Pasta: [`AULA 5.1`](AULA%205.1/) · Resolução: [`resolucao.md`](AULA%205.1/resolucao.md) · Modelos: [`modelos/`](AULA%205.1/modelos/)

### 5.1.1 ContextMapper
**Solução:** plugin instalado no Eclipse, Graphviz configurado e mapa gerado a partir do exemplo da seguradora (prints em `imagens/`).

### 5.1.2 a 5.1.4 Parceria e Núcleo Compartilhado
**Solução:** diferença entre os padrões, benefícios e riscos, Parceria entre Pedidos e Logística e Núcleo Compartilhado com os Dados de Entrega. Diagrama gerado de `modelos/questao4.cml`.
**Anotações:** a Parceria é só coordenação entre as equipes. No Núcleo Compartilhado elas dividem código, então ele precisa ser pequeno.

### 5.1.5 e 5.1.6 Conformista e ACL
**Solução:** Rotas é Conformista com a Frota e usa uma ACL com o legado de pedágios. Diagrama de `modelos/questao6.cml`.
**Anotações:** vale se conformar quando o modelo do outro é bom. Quando o modelo é legado ou confuso, vale se proteger com a ACL.

### 5.1.7 e 5.1.8 ACL, OHS e PL
**Solução:** o Catálogo expõe uma API (OHS) com um esquema JSON (PL) para a Loja e a Análise de Vendas. A Loja usa uma ACL com o estoque legado. Diagrama de `modelos/questao8.cml`.
**Anotações:** o OHS define por onde os contextos se comunicam e a PL define em qual formato.

### 5.1.9 e 5.1.10 Cliente-Fornecedor, Caminhos Separados e Núcleo Compartilhado
**Solução:** clínica com SK entre Pacientes e Medicamentos, C/S entre Pacientes e Consultas, e Caminhos Separados entre Consultas e Medicamentos. Diagrama de `modelos/questao10.cml`.
**Anotações:** o ContextMapper não tem símbolo para Caminhos Separados, então a falta de ligação no mapa é o que representa esse padrão.

---

## Aula 6.1: Design Tático (Objetos de Valor, Entidades e Agregados)

Pasta: [`AULA 6.1`](AULA%206.1/) · Resolução: [`resolucao.md`](AULA%206.1/resolucao.md) · Código: [`codigo/`](AULA%206.1/codigo/)

### 6.1.1 Implementando um Value Object
**Solução:** CPF como classe `final` com atributo `final` e validação no construtor, e depois como `record`.
**Anotações:** um Objeto de Valor é comparado pelos valores e não muda depois de criado. Se for inválido, ele não chega a existir.

### 6.1.2 Mais sobre Objetos de Valor (1)
**Solução:** CoordenadaGPS com distância por Haversine, Senha que guarda só o hash e E-mail validado por expressão regular.
**Anotações:** usei longitude de -180 a +180 em vez de 0 a 180, porque longitudes a oeste de Greenwich (como Uberlândia, -48) são negativas.

### 6.1.3 Mais sobre Objetos de Valor (2)
**Solução:** Temperatura que rejeita valores abaixo de -273,15 °C e converte para Fahrenheit. O método `somar` devolve um objeto novo.

### 6.1.4 Implementando uma Entidade
**Solução:** Livro identificado pelo ISBN (10 ou 13 dígitos, com dígito verificador) e citação no formato ABNT.
**Anotações:** a Entidade é comparada pelo id. Os dados podem mudar e ela continua sendo o mesmo livro.

### 6.1.5 Mais sobre Entidades
**Solução:** ReservaHotel com UUID e regra de não cancelar depois do check-in, e análise de ISBN, ISSN e DOI como identidades.

### 6.1.6 Implementando um Agregado
**Solução:** Voo como raiz, Reserva como entidade interna e Passageiro como objeto de valor. A regra de lotação fica no Voo.
**Anotações:** a raiz é o Voo porque a regra precisa enxergar todas as reservas juntas.

### 6.1.7 Mais sobre Agregados
**Solução:** ContaBancaria em que o saldo nunca fica negativo e Biblioteca em que o Livro só é emprestado pela raiz.

---

## Aula 6.2: Design Tático (Serviços, Eventos, Fábricas e Repositórios)

Pasta: [`AULA 6.2`](AULA%206.2/) · Resolução: [`resolucao.md`](AULA%206.2/resolucao.md) · Código: [`codigo/`](AULA%206.2/codigo/)

### 6.2.1 e 6.2.2 Serviços
**Solução:** ServicoEmprestimo, ConversorMoeda e AnaliseCredito, todos sem estado.
**Anotações:** a operação vira serviço quando não pertence a uma entidade só. No conversor, a cotação vem por parâmetro para o serviço continuar sem estado.

### 6.2.3 e 6.2.4 Eventos
**Solução:** ReservaConfirmada gerado pelo agregado Reserva e EstoqueAbaixoDoMinimo disparado pelo ItemEstoque.
**Anotações:** o evento é imutável e tem nome no passado. Ele só deve ser criado quando o fato aconteceu de verdade, por isso o aviso de estoque não se repete a cada venda.

### 6.2.5 e 6.2.6 Fábricas
**Solução:** FolhaPagamentoFabrica (horas extras, INSS e IR) e NotaFiscalFabrica (recusa nota sem itens, calcula ICMS e ISS).
**Anotações:** a fábrica garante que o objeto já nasce completo e consistente quando a criação tem muitos passos.

### 6.2.7 e 6.2.8 Repositórios
**Solução:** interfaces no domínio, implementações com Hibernate (JPQL e @NamedQuery) na infraestrutura e versões em memória e em arquivo serializado.
**Anotações:** como a interface não depende do Hibernate, consegui testar com a versão em memória sem banco de dados. As classes Hibernate foram compiladas com a API do Jakarta Persistence, mas não foram executadas contra um banco real.

---

## Aula 7.2: Arquitetura e Modelos de Domínio

Pasta: [`AULA 7.2`](AULA%207.2/) · Resolução: [`resolucao.md`](AULA%207.2/resolucao.md)

### 7.2.1 Arquitetura (1)
**Solução:** estilos e padrões dos artigos da aula 7.1 (Netflix Hexagonal, Netflix GraphQL Federation, Uber Riblets e plataforma de insônia na nuvem), com as vantagens e desvantagens citadas pelos autores.

### 7.2.2 Arquitetura (2)
**Solução:** análise do AppGUIEmpregados (POO) e da API de Tarefas (Programação Web 2), com propostas de melhoria.
**Anotações:** reconheci nos meus projetos problemas vistos na disciplina: tela, dados e regra misturados numa classe só, e validação repetida por falta de uma camada de serviço. Como melhoria, eu separaria em camadas e usaria um Repositório como porta, como no artigo da Netflix.

---

## Aulas sem atividades

As aulas **3.2** e **4.2** (EventStorming, partes 1 e 2) e **7.1** (Introdução à Arquitetura de Software) não têm atividades do tipo "Atividade::" nos slides. O conteúdo da 7.1 foi usado na atividade da aula 7.2.

---

## Referências

- Slides das aulas 1.1 a 7.2 de Modelagem de Domínio, Prof. Victor Sobreira.
- Referências específicas de cada atividade estão no final de cada `resolucao.md`.
