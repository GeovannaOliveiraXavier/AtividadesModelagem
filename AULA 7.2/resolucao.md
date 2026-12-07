# Modelagem — Resolução da Atividade Aula 7.2

**Aluno(a):** Geovanna
**Matrícula:** 32421BSI006
**Curso:** Bacharelado em Sistemas de Informação (BSI) — UFU
**Data de entrega:** [07/12/2026]
**Professor(a):** Victor Sobreira

---

## Sumário

- [Atividade:: Arquitetura (1)](#questão-1---atividade-arquitetura-1)
- [Atividade:: Arquitetura (2)](#questão-2---atividade-arquitetura-2)

---

## Questão 1 - Atividade:: Arquitetura (1)

**Enunciado:**
> 1. Revise os artigos apresentados durante o curso e identifique os estilos e padrões arquiteturais citados em cada um.

**Resolução:**

Os artigos considerados foram os apresentados como exemplos práticos na aula 7.1.

**Netflix: Ready for changes with Hexagonal Architecture**
Estilo: Hexagonal (Portas e Adaptadores), dentro de um ambiente de microsserviços, já que os dados da aplicação vinham de vários serviços diferentes. Padrões: Repository (repositórios como interfaces que escondem de onde vêm os dados), Entidades do domínio e Interactors, que são os casos de uso que orquestram a lógica de negócio, parecido com a Camada de Serviço. As fontes de dados ficam nos adaptadores.

**Netflix: How Netflix Scales its API with GraphQL Federation (Part 1)**
Estilo: Microsserviços. Começou com uma API única (Studio API) apoiada num monólito e depois passou para uma arquitetura federada. Padrões: API Gateway, que junta os pedaços e mostra um grafo só para o cliente, e a federação, em que cada domínio tem seu próprio serviço de grafo mantido pela equipe daquele domínio.

**Uber: Engineering the Architecture Behind Uber's New Rider App**
O aplicativo de passageiros saiu do MVC, passou pela avaliação do VIPER e chegou nos Riblets (RIBs): unidades com Router, Interactor e Builder (mais Presenter e View quando têm tela), organizadas em árvore. Eles citam como base a Clean Architecture, o princípio de responsabilidade única e um fluxo de dados reativo, com modelos imutáveis.

**Requirements and Architecture of a Cloud Based Insomnia Therapy and Diagnosis Platform: A Smart Cities Approach**
Estilos: Cliente-Servidor com API REST e arquitetura em nuvem, com processamento Serverless (funções na nuvem). Padrões e decisões: arquitetura baseada em componentes descrita com diagramas UML de componentes e de implantação, um servidor FHIR central como fonte única dos dados de saúde, e um pipeline de processamento dos dados dividido em fases. É o exemplo de descrição de arquitetura com UML mostrado na aula.

---

**Enunciado:**
> 2. Comente as vantagens e desvantagens citadas pelos autores em função do uso desses modelos arquiteturais em seus trabalhos.

**Resolução:**

**Netflix: Arquitetura Hexagonal**
Vantagens: a lógica de negócio não depende de onde os dados estão. Como as fontes de dados ficam atrás dos repositórios, a equipe conseguiu trocar a fonte de dados de uma parte do sistema por outra sem mexer nos casos de uso. Os testes também ficam separados: os interactors são testados com repositórios falsos (mocks) e as fontes de dados são testadas à parte.
Desvantagens: o texto quase não fala de desvantagens. O custo que aparece é ter mais camadas e interfaces para escrever desde o começo, antes de precisar trocar alguma coisa.

**Netflix: GraphQL Federation**
Vantagens: cada equipe de domínio passa a cuidar da sua parte do grafo, então a equipe central deixa de ser gargalo, e o cliente continua vendo uma API só.
Desvantagens: o motivo da mudança foram os problemas do modelo anterior. O monólito por trás da Studio API não acompanhou o crescimento, com cerca de 40 equipes colocando dados nele, e a camada de gateway também virou um monólito difícil de manter por uma equipe só. Na federação, o custo é coordenar o esquema entre várias equipes e manter o gateway que junta tudo.

**Uber: Riblets**
Vantagens: cada unidade pode ser testada de forma independente, o código principal fica separado das funcionalidades opcionais (que podem ser desligadas por feature flag) e a mesma arquitetura é usada no iOS e no Android. A meta era deixar o fluxo principal de pedir uma corrida com 99,99% de disponibilidade.
Desvantagens (do que tinham antes): no MVC os controllers ficaram enormes. Um deles passou de 300 para mais de 3.000 linhas, e cheio de if-else de experimentos, o que deixava as mudanças arriscadas. O VIPER era específico do iOS, deixava a lógica guiada pela tela e a lógica de negócio vazava pelo Presenter.

**Plataforma de insônia na nuvem**
Vantagens: menos custo com infraestrutura e manutenção, acesso mais rápido aos dados, escalabilidade e mais interoperabilidade por usar padrões como o FHIR.
Desvantagens: depende de investimento em nuvem, a parte de privacidade e de adequação à GDPR (lei de proteção de dados europeia) ainda precisa ser resolvida, e os sistemas médicos usam formatos próprios, o que exige muito trabalho de integração. Os autores também admitem que a escolha do provedor de nuvem não passou por uma análise de mercado e que o trabalho é um conceito, não um protótipo pronto.

---

## Questão 2 - Atividade:: Arquitetura (2)

**Enunciado:**
> 3. Retorne a projetos que tenha desenvolvido anteriormente e comente: que tipo de estilo e/ou padrão arquitetural foi utilizado? Quais dificuldades você encontrou no desenvolvimento e manutenção do projeto?

**Resolução:**

**AppGUIEmpregados (POO, 3º período)**
Aplicação desktop em Java Swing para cadastrar empregados CLT e horistas. É monolítica e praticamente sem camadas: a classe `Main` é a tela (JFrame) e ao mesmo tempo guarda os dados num vetor `Empregado[10]` e decide o que fazer em cada botão. Em ponto pequeno, é o que a aula chama de Grande Bola de Lama.
Dificuldades: o código gerado pelo NetBeans para a tela fica misturado com a lógica, então era difícil achar onde mexer. Os dados sumiam quando fechava o programa, o limite de 10 empregados estava fixo no código e só dava para testar clicando na tela. Também ficou na `EmpregadoHorista` um método que lia os dados com `Scanner` pelo console, sobra da versão anterior, ou seja, a classe do modelo dependia da forma de entrada de dados.

**API de Tarefas + front em React (Programação Web 2, atividades 3 e 4)**
Estilo Cliente-Servidor em três camadas (3-tier): o front em React roda no navegador, a API em Node.js com Express fica no servidor e os dados ficam no SQLite. No back-end, o `index.js` tem as rotas e o `repositorio.js` tem a classe `Tarefas`, que faz todo o SQL, parecido com o padrão Repository. No front, deixei as chamadas `fetch` separadas em `services/api.js`, fora dos componentes.
Dificuldades: não existe uma camada de negócio. As regras ficaram nas rotas, por exemplo a validação de "descrição obrigatória" está repetida no POST e no PUT. A classe `Tarefas` cria o banco SQLite direto no construtor, então para testar as rotas sem banco ou trocar de banco teria que mexer nela.

---

**Enunciado:**
> 4. Dando sequência à análise da última questão... como o projeto poderia ser melhorado? Quais estilos ou padrões poderiam ser empregados para isso? Explique.

**Resolução:**

**AppGUIEmpregados**
Separar em Camadas:
- Apresentação: a `Main` só lê os campos e mostra o resultado, como no MVC, em que a tela não decide regra.
- Lógica de negócio: as classes `Empregado`, `EmpregadoCLT` e `EmpregadoHorista` com as regras de cálculo, sem `Scanner` nem nada de tela.
- Acesso a dados: uma interface `EmpregadoRepositorio` (padrão Repository) com uma implementação que grava em arquivo, como fizemos no `GUIArquivoBinario`. Assim os dados não se perdem e o limite de 10 deixa de existir.

Com isso cada camada só conhece a de baixo, e a regra de cálculo pode ser testada sem abrir a tela.

**API de Tarefas**
Incluir a Camada de Serviço entre as rotas e o repositório. Um `TarefaServico` concentraria as regras, como a validação da descrição, e as rotas só receberiam a requisição e devolveriam a resposta. A validação deixaria de ficar repetida.

O repositório poderia virar uma porta (interface) com o SQLite como adaptador, seguindo a ideia da Arquitetura Hexagonal do artigo da Netflix. Isso ajuda no projeto final de Web 2, o sistema de chamados de suporte, que vai usar PostgreSQL com Prisma: a lógica dos chamados (abrir, mudar prioridade, mudar status) ficaria no serviço, e trocar o SQLite pelo PostgreSQL mexeria só no adaptador. Também dava para testar o serviço com um repositório em memória, sem precisar de banco.

---

## Referências

- Slides da aula 7.2 — Arquitetura e Modelos de Domínio: Estilos e Padrões de Arquitetura de Software, Prof. Victor Sobreira
- Slides da aula 7.1 — Arquitetura e Modelos de Domínio: Introdução à Arquitetura de Software, Prof. Victor Sobreira
- NETFLIX TECHNOLOGY BLOG. Ready for changes with Hexagonal Architecture. Disponível em: https://netflixtechblog.com/ready-for-changes-with-hexagonal-architecture-b315ec967749
- NETFLIX TECHNOLOGY BLOG. How Netflix Scales its API with GraphQL Federation (Part 1). Disponível em: https://netflixtechblog.com/how-netflix-scales-its-api-with-graphql-federation-part-1-ae3557c187e2
- UBER ENGINEERING. Engineering the Architecture Behind Uber's New Rider App. 2016. Disponível em: https://www.uber.com/blog/new-rider-app-architecture/
- REICHENPFADER, Daniel; HANKE, Sten. Requirements and Architecture of a Cloud Based Insomnia Therapy and Diagnosis Platform: A Smart Cities Approach. Smart Cities, v. 4, n. 4, p. 1316-1336, 2021. Disponível em: https://www.mdpi.com/2624-6511/4/4/70
- InfoQ. Netflix GraphQL Federation: https://www.infoq.com/news/2020/12/netflix-graphql-federation
