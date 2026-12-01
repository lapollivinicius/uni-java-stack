# Java Core — Lista de Exercícios

> Objetivo: consolidar Java Core com prática aplicada antes de avançar para Spring Boot.
>
> **Como usar:** implemente os exercícios sem consultar soluções. Priorize código legível, boas responsabilidades, validação e tratamento correto de erros. Não é necessário buscar perfeição em todos os detalhes da API: consulte a documentação quando necessário.

## Sumário

1. [Generics](#1-generics)
2. [Comparable e Comparator](#2-comparable-e-comparator)
3. [Collections](#3-collections)
4. [Exception Handling](#4-exception-handling)
5. [IO e NIO.2](#5-io-e-nio2)
6. [Reflection API](#6-reflection-api)
7. [Custom Annotations](#7-custom-annotations)
8. [Internationalization (I18N)](#8-internationalization-i18n)
9. [Serialization e JSON](#9-serialization-e-json)
10. [Logging](#10-logging)
11. [Date and Time API](#11-date-and-time-api)
12. [Java Platform e APIs](#12-java-platform-e-apis)
13. [Modules (JPMS)](#13-modules-jpms)

---

## 1. Generics

### 1.1 — Fundamental: Generic Repository

Crie uma classe `Repository<T>` que armazene objetos de qualquer tipo.

Requisitos:
- Armazenar os elementos internamente em uma coleção.
- Implementar `save(T item)`, `findAll()`, `findById(int index)`, `delete(int index)` e `count()`.
- Evitar expor diretamente a coleção interna.
- Testar com pelo menos duas entidades diferentes, como `Product` e `Customer`.
- Decidir como tratar índices inválidos e documentar essa decisão.

**Objetivo:** praticar classes genéricas, métodos genéricos e reutilização de código.

### 1.2 — Intermediário: Generic Data Transfer

Crie uma classe utilitária `DataTransfer` com métodos genéricos para transferir e consultar dados.

Requisitos:
- Implementar `copy(List<? extends T> source, List<? super T> destination)`.
- Implementar um método que receba `List<? extends Number>` e retorne a soma dos valores.
- Implementar um método que adicione números inteiros a uma `List<? super Integer>`.
- Implementar `printAll(List<?>)` para imprimir elementos de qualquer tipo.
- Explicar, em comentários ou em um README curto, por que cada wildcard foi escolhido e como se aplica PECS (*Producer Extends, Consumer Super*).

**Objetivo:** compreender limites de tipos, wildcards e variância de leitura/escrita.

### 1.3 — Desafiante: Generic Processing Engine

Desenvolva uma pequena engine que execute processamentos genéricos.

Requisitos:
- Crie uma interface funcional `Processor<T, R>` com um método que receba `T` e produza `R`.
- Crie uma engine que receba uma coleção de dados e um ou mais processors.
- Permita transformar uma lista de objetos em uma lista de resultados de outro tipo.
- Use wildcards nos parâmetros quando isso tornar a API mais flexível.
- Crie uma implementação que encontre o maior elemento de uma coleção de tipos comparáveis.
- Teste com diferentes combinações de entrada e saída, por exemplo `Product -> String` e `String -> Integer`.

**Objetivo:** combinar parâmetros genéricos, limites, wildcards, interfaces funcionais e APIs flexíveis.

---

## 2. Comparable e Comparator

### 2.1 — Fundamental: Employee Ordering

Crie uma classe `Employee` com `id`, `name`, `age` e `salary`.

Requisitos:
- Implemente `Comparable<Employee>` para definir uma ordenação natural por nome.
- Crie uma lista com funcionários e ordene-a usando `Collections.sort()` ou `List.sort()`.
- Exiba a lista ordenada.
- Garanta que a comparação trate nomes de forma consistente.

**Objetivo:** entender ordenação natural e o contrato de `compareTo`.

### 2.2 — Intermediário: Product Ranking

Crie uma classe `Product` com `name`, `price`, `rating` e `sales`.

Requisitos:
- Ordene produtos por preço, avaliação e quantidade vendida.
- Use `Comparator.comparing()`, `thenComparing()` e `reversed()`.
- Encontre o produto mais bem avaliado e o mais caro.
- Crie ordenações compostas, por exemplo avaliação decrescente e, em caso de empate, preço crescente.
- Evite implementar manualmente comparações que possam ser expressas com os métodos da API.

**Objetivo:** dominar composição de comparators e operações de máximo/mínimo.

### 2.3 — Desafiante: Dynamic Ranking Engine

Implemente um mecanismo genérico de ranking.

Requisitos:
- Crie uma classe ou serviço que receba uma lista de elementos e um `Comparator<T>`.
- Permita retornar os primeiros `N` elementos.
- Permita combinar critérios de ordenação dinamicamente.
- Implemente critérios de desempate.
- Teste a solução com `Employee`, `Product` e pelo menos uma terceira classe.
- Considere entradas vazias e valores de `N` inválidos.

**Objetivo:** criar uma API reutilizável baseada em comparators e tipos genéricos.

---

## 3. Collections

### 3.1 — Fundamental: Inventory Manager

Crie um gerenciador simples de estoque.

Requisitos:
- Use `ArrayList` para manter os produtos cadastrados.
- Use `HashSet` para controlar categorias únicas.
- Use `HashMap` para localizar produtos pelo ID.
- Implemente cadastro, remoção, busca e listagem.
- Evite duplicidade de IDs e trate buscas sem resultado.

**Objetivo:** escolher e utilizar as principais estruturas de coleção.

### 3.2 — Intermediário: Data Organization

Crie um programa que organize dados de diferentes maneiras.

Requisitos:
- Use `TreeSet` para manter elementos ordenados e sem duplicidade.
- Use `LinkedHashMap` para preservar a ordem de inserção.
- Use `PriorityQueue` para processar tarefas por prioridade.
- Compare o comportamento dessas estruturas com alternativas como `HashSet`, `HashMap` e `ArrayList`.
- Registre a complexidade aproximada das operações principais (busca, inserção e remoção).

**Objetivo:** compreender diferenças práticas entre implementações de Collections.

### 3.3 — Desafiante: Event Processing System

Implemente um sistema de processamento de eventos.

Cada evento deve ter ID, tipo, descrição, prioridade e data/hora.

Requisitos:
- Use `PriorityQueue` para processar primeiro os eventos de maior prioridade.
- Use uma estrutura de conjunto para impedir eventos duplicados.
- Use um mapa para localizar eventos pelo ID.
- Mantenha um histórico dos eventos processados.
- Permita consultar os últimos eventos e buscar eventos por ID.
- Defina como tratar eventos com a mesma prioridade.

**Objetivo:** combinar diferentes coleções em uma solução coerente.

---

## 4. Exception Handling

### 4.1 — Fundamental: Banking Operations

Crie um sistema bancário simples com operações de depósito, saque e transferência.

Requisitos:
- Valide valores negativos ou iguais a zero.
- Impeça saques acima do saldo disponível.
- Crie exceções customizadas, como `InsufficientFundsException` e `InvalidAmountException`.
- Defina quais exceções devem ser checked ou unchecked e justifique a escolha.
- Garanta que uma operação inválida não altere o saldo.

**Objetivo:** praticar validação, exceções customizadas e consistência do estado.

### 4.2 — Intermediário: CSV Importer

Crie um importador de dados de um arquivo CSV.

Requisitos:
- Leia um arquivo CSV e converta cada linha em um objeto.
- Trate linhas malformadas, campos ausentes e valores numéricos inválidos.
- Utilize `try-with-resources`.
- Diferencie erros que impedem a importação inteira daqueles que afetam apenas uma linha.
- Preserve a causa original ao encapsular exceções (*exception chaining*).
- Gere um resumo com quantidade de registros importados e rejeitados.

**Objetivo:** combinar IO, parsing, checked/unchecked exceptions e tratamento granular de falhas.

### 4.3 — Desafiante: Transaction Processing

Desenvolva um processador de transações em lote.

Requisitos:
- Receba uma lista de transações para processar.
- Valide cada transação antes de aplicá-la.
- Permita que uma falha individual não interrompa todo o lote quando for seguro continuar.
- Simule rollback quando uma operação composta falhar.
- Diferencie erros recuperáveis de erros que exigem interromper o processamento.
- Registre quais transações foram concluídas, rejeitadas ou revertidas.

**Objetivo:** projetar uma estratégia consistente de falhas e recuperação.

---

## 5. IO e NIO.2

### 5.1 — Fundamental: File Manager

Crie um gerenciador de arquivos usando `Path` e `Files`.

Requisitos:
- Criar diretórios e arquivos.
- Verificar existência, tipo e propriedades básicas de um caminho.
- Copiar, mover e excluir arquivos.
- Listar o conteúdo de um diretório.
- Tratar caminhos inexistentes e erros de permissão.

**Objetivo:** praticar a API moderna de arquivos do Java (NIO.2).

### 5.2 — Intermediário: CSV Data Processor

Crie um processador de arquivos CSV.

Requisitos:
- Ler dados com `BufferedReader` e escrever resultados com `BufferedWriter`.
- Converter linhas em objetos Java.
- Filtrar e transformar os dados usando Streams quando apropriado.
- Gerar um novo CSV com os resultados.
- Utilizar `try-with-resources`.
- Considere arquivos grandes: evite carregar todo o conteúdo na memória sem necessidade.
- Trate linhas inválidas sem perder o processamento completo, quando possível.

**Objetivo:** combinar IO, buffers, Streams e processamento de dados.

### 5.3 — Desafiante: Log Analyzer

Desenvolva um analisador de arquivos de log.

Requisitos:
- Percorra recursivamente um diretório usando `Files`/`Path`.
- Encontre arquivos com extensão `.log`.
- Leia os arquivos e conte ocorrências de `INFO`, `WARN` e `ERROR`.
- Gere um relatório consolidado em arquivo.
- Inclua totais por arquivo e total geral.
- Trate arquivos inacessíveis ou com falha de leitura sem interromper toda a análise.
- Pense em eficiência para diretórios com muitos arquivos.

**Objetivo:** aplicar NIO.2 em uma tarefa próxima de um cenário real.

---

## 6. Reflection API

### 6.1 — Fundamental: Class Inspector

Crie um programa que inspecione uma classe em tempo de execução.

Requisitos:
- Obtenha informações usando `Class`.
- Exiba nome, superclasse e interfaces implementadas.
- Liste atributos, métodos e construtores.
- Exiba modificadores de acesso e tipos de retorno/parâmetros.
- Teste com uma classe própria que possua herança e interfaces.

**Objetivo:** conhecer a estrutura de classes disponível via Reflection.

### 6.2 — Intermediário: Dynamic Object Manipulator

Crie uma ferramenta capaz de manipular objetos dinamicamente.

Requisitos:
- Instancie uma classe a partir de seu objeto `Class`.
- Localize e invoque construtores e métodos.
- Leia e altere atributos, incluindo um atributo privado.
- Trate métodos ou construtores inexistentes e incompatibilidade de tipos.
- Diferencie acesso público de acesso que exige alteração de acessibilidade.
- Evite esconder exceções importantes durante a execução.

**Objetivo:** praticar criação de objetos, acesso a membros e invocação dinâmica.

### 6.3 — Desafiante: Mini Dependency Injector

Implemente um injetor de dependências mínimo usando Reflection.

Requisitos:
- Crie uma annotation `@Inject`.
- Identifique atributos anotados e injete instâncias das dependências.
- Permita resolver dependências que também possuam dependências.
- Detecte dependências ausentes e dependências circulares.
- Defina como as instâncias são criadas e reutilizadas.
- Faça um pequeno exemplo com serviços e repositórios.

**Objetivo:** entender um dos mecanismos conceituais por trás de frameworks de injeção de dependência.

---

## 7. Custom Annotations

### 7.1 — Fundamental: @NotEmpty Validator

Crie uma annotation `@NotEmpty`.

Requisitos:
- A annotation deve poder ser aplicada a atributos.
- Configure sua retenção para que possa ser lida em tempo de execução.
- Crie um validador que percorra os atributos de um objeto usando Reflection.
- Verifique se os campos anotados não são `null` nem vazios (para Strings).
- Teste com uma classe `User`.

**Objetivo:** criar annotations e processá-las com Reflection.

### 7.2 — Intermediário: @LogExecution

Crie uma annotation `@LogExecution` para marcar métodos que devem ter sua execução registrada.

Requisitos:
- A annotation deve aceitar parâmetros opcionais, como uma mensagem ou nível de log.
- Crie um mecanismo que localize métodos anotados.
- Execute o método e registre nome, parâmetros, duração e eventual exceção.
- Como não haverá AOP/framework, implemente explicitamente o mecanismo de interceptação ou invocação.
- Explique a limitação: uma annotation sozinha não intercepta automaticamente chamadas de métodos.

**Objetivo:** entender metadados e o papel de ferramentas que processam annotations.

### 7.3 — Desafiante: Mini Validation Framework

Desenvolva um pequeno framework de validação.

Requisitos:
- Crie annotations como `@NotNull`, `@NotBlank`, `@Min`, `@Max` e `@Email`.
- Defina os alvos e a retenção adequados para cada annotation.
- Crie um validador genérico que inspecione objetos.
- Retorne uma lista de erros contendo campo, regra violada e mensagem.
- Permita adicionar novas regras sem reescrever o núcleo do validador.
- Teste com diferentes tipos de objetos.

**Objetivo:** combinar annotations, Reflection, validação extensível e organização de código.

---

## 8. Internationalization (I18N)

### 8.1 — Fundamental: Multilingual Application

Crie uma aplicação simples que apresente mensagens em diferentes idiomas.

Requisitos:
- Utilize `Locale` e `ResourceBundle`.
- Crie arquivos de propriedades para pelo menos português e inglês.
- Selecione o idioma com base em uma configuração ou entrada do usuário.
- Utilize `MessageFormat` para mensagens com parâmetros.
- Defina um idioma padrão caso não exista um bundle específico.

**Objetivo:** praticar localização de mensagens e fallback.

### 8.2 — Intermediário: Internationalized Data Formatter

Crie um formatador de valores dependente de localidade.

Requisitos:
- Formate números, moedas e datas de acordo com diferentes `Locale`.
- Utilize `NumberFormat`, `DateTimeFormatter` e APIs apropriadas.
- Compare a apresentação de um mesmo valor em português do Brasil, inglês dos Estados Unidos e pelo menos outra localidade.
- Considere separadores decimais, agrupamento de milhares e símbolos monetários.
- Não confunda formatação de apresentação com armazenamento do valor.

**Objetivo:** entender como a localidade afeta a apresentação de dados.

### 8.3 — Desafiante: Multilingual Reporting System

Crie um gerador de relatórios multilíngue.

Requisitos:
- Gere um relatório com título, seções, datas, números e valores monetários.
- Utilize `ResourceBundle` para textos e mensagens.
- Formate dados conforme a localidade selecionada.
- Permita exportar o relatório para um arquivo.
- Defina fallback para traduções ausentes.
- Evite misturar regras de negócio com textos específicos de um idioma.

**Objetivo:** integrar I18N, formatação e IO em uma aplicação pequena.

---

## 9. Serialization e JSON

### 9.1 — Fundamental: Binary Serialization

Crie uma aplicação que salve e recupere objetos por serialização binária.

Requisitos:
- Crie uma classe `User` que implemente `Serializable`.
- Salve e leia um objeto e uma coleção de usuários usando `ObjectOutputStream` e `ObjectInputStream`.
- Utilize `serialVersionUID`.
- Inclua um atributo `transient` e observe seu comportamento após a leitura.
- Trate erros de IO e incompatibilidade de serialização.
- Não desserialize dados de origem desconhecida ou não confiável.

**Objetivo:** compreender o mecanismo de serialização nativo do Java e suas limitações.

### 9.2 — Intermediário: JSON Data Manager

Implemente um gerenciador de dados JSON usando Jackson e Gson.

Requisitos:
- Converta objetos Java para JSON e JSON para objetos.
- Trabalhe com listas e objetos aninhados.
- Renomeie propriedades e ignore campos quando necessário.
- Faça a serialização e desserialização de datas.
- Compare como Jackson e Gson configuram essas operações.
- Documente brevemente diferenças de API e configuração.

**Objetivo:** praticar JSON com bibliotecas comuns no ecossistema Java.

### 9.3 — Desafiante: Generic Import/Export Framework

Desenvolva um mecanismo genérico de importação e exportação JSON.

Requisitos:
- Crie uma API genérica para ler e gravar objetos e coleções.
- Lide com tipos genéricos em tempo de execução usando `TypeReference` (Jackson) ou `TypeToken` (Gson).
- Explore árvores JSON com `JsonNode` ou `JsonElement`.
- Implemente ao menos um conversor/serializer customizado.
- Defina o comportamento para propriedades ausentes, valores `null` e propriedades desconhecidas.
- Utilize IO corretamente e trate erros de parsing.
- Conheça conceitualmente JSON-B e JSON-P, além de Jackson e Gson.

**Objetivo:** construir uma camada reutilizável de integração com JSON e compreender diferentes abordagens de processamento.

---

## 10. Logging

### 10.1 — Fundamental: Application Logging

Crie uma aplicação CRUD simples e adicione logging usando SLF4J com Logback.

Requisitos:
- Configure logs no console e em arquivo.
- Utilize níveis `TRACE`, `DEBUG`, `INFO`, `WARN` e `ERROR` de forma coerente.
- Crie um logger por classe.
- Registre operações relevantes e exceções.
- Utilize placeholders do SLF4J em vez de concatenar Strings.
- Evite registrar senhas, tokens ou dados sensíveis.

**Objetivo:** aplicar logging estruturado no fluxo de uma aplicação.

### 10.2 — Intermediário: Logging Environments

Configure o logging para diferentes ambientes.

Requisitos:
- Crie configurações para desenvolvimento e produção.
- Utilize appenders apropriados.
- Configure `RollingFileAppender`, política de rotação e retenção de arquivos.
- Defina patterns com data, nível, thread e logger.
- Separe, se fizer sentido, logs gerais e logs de erro.
- Utilize MDC para adicionar informações contextuais às mensagens.

**Objetivo:** entender configuração e gerenciamento de logs em aplicações reais.

### 10.3 — Desafiante: Request Tracking

Implemente rastreamento de operações com MDC.

Requisitos:
- Gere ou receba um identificador de correlação para cada operação.
- Registre início, conclusão, duração e falhas.
- Inclua o identificador em todas as mensagens relacionadas à operação.
- Garanta que o contexto seja limpo ao final, inclusive em caso de exceção.
- Simule operações concorrentes para verificar se os contextos não se misturam.
- Registre stack traces quando necessário, sem duplicar informações inúteis.

**Objetivo:** aplicar logging contextual em fluxos concorrentes.

---

## 11. Date and Time API

### 11.1 — Fundamental: Time Zone Converter

Crie um conversor de datas e horários entre fusos.

Requisitos:
- Trabalhe com `LocalDate`, `LocalTime`, `LocalDateTime`, `OffsetDateTime` e `ZonedDateTime`.
- Converta um horário de uma zona para outra usando `ZoneId`.
- Compare o comportamento de horário local, offset e zona.
- Considere transições de horário de verão (DST), incluindo horários inexistentes ou ambíguos.
- Formate o resultado para exibição.

**Objetivo:** compreender os principais tipos da API moderna de data e hora.

### 11.2 — Intermediário: Scheduling System

Crie um sistema simples de agendamento.

Requisitos:
- Cadastre eventos com início, fim e zona.
- Detecte conflitos entre eventos.
- Calcule duração e intervalos usando `Duration` e `Period` quando apropriado.
- Permita buscar eventos futuros e passados.
- Ordene os eventos cronologicamente.
- Considere eventos em fusos diferentes.

**Objetivo:** aplicar operações temporais em regras de negócio.

### 11.3 — Desafiante: Recurring Events

Implemente um sistema de eventos recorrentes.

Requisitos:
- Permita recorrências diárias, semanais e mensais.
- Defina data inicial, término ou quantidade de ocorrências.
- Permita exceções, como datas canceladas ou alteradas.
- Considere fusos e transições de horário de verão.
- Gere as próximas ocorrências dentro de um intervalo informado.
- Explique como sua solução trata casos como “todo dia às 9h” em uma zona específica.

**Objetivo:** lidar com recorrência sem assumir que todo dia ou mês possui duração fixa.

---

## 12. Java Platform e APIs

### 12.1 — Fundamental: Runtime Environment Inspector

Crie um programa que inspecione o ambiente Java em execução.

Requisitos:
- Exiba versão do Java, versão da VM e informações do sistema operacional.
- Consulte propriedades com `System.getProperty()`.
- Consulte variáveis de ambiente com `System.getenv()`.
- Utilize `Runtime` para consultar memória disponível e informações básicas da JVM.
- Diferencie propriedades do sistema de variáveis de ambiente.

**Objetivo:** conhecer APIs que permitem interagir com o ambiente de execução.

### 12.2 — Intermediário: Process Builder

Crie um programa que execute processos externos usando `ProcessBuilder`.

Requisitos:
- Execute um comando do sistema operacional com argumentos separados.
- Capture `stdout` e `stderr`.
- Aguarde o término e obtenha o código de saída.
- Trate comandos inexistentes e falhas de execução.
- Implemente um limite de tempo e encerre o processo caso excedido.
- Não dependa de comandos exclusivos de um único sistema sem documentar essa limitação.

**Objetivo:** entender como uma aplicação Java pode iniciar e controlar processos externos.

### 12.3 — Desafiante: Dynamic Java Compiler

Crie uma ferramenta que compile e execute código Java em tempo de execução.

Requisitos:
- Utilize `JavaCompiler` para compilar um arquivo-fonte Java.
- Capture e apresente diagnósticos de compilação.
- Configure o diretório de saída dos arquivos compilados.
- Carregue a classe compilada com um `ClassLoader`.
- Utilize Reflection para localizar e invocar um método.
- Trate erros de compilação, carregamento e execução.
- Restrinja o escopo: não execute código desconhecido ou não confiável.

**Objetivo:** explorar compilação programática, class loading e Reflection.

---

## 13. Modules (JPMS)

### 13.1 — Fundamental: Modular Application

Divida uma aplicação simples em três módulos: `app.core`, `app.services` e `app.main`.

Requisitos:
- Crie um `module-info.java` para cada módulo.
- Utilize `requires` para declarar dependências.
- Utilize `exports` para expor apenas os pacotes necessários.
- Mantenha detalhes internos encapsulados.
- Compile e execute a aplicação no Module Path.
- Observe a diferença entre classpath e module path.

**Objetivo:** praticar a estrutura básica do Java Platform Module System.

### 13.2 — Intermediário: Plugin/Provider System

Crie um sistema de notificações extensível por providers.

Requisitos:
- Defina uma interface `NotificationService`.
- Crie pelo menos duas implementações, por exemplo e-mail e console.
- Declare providers com `provides ... with` nos módulos correspondentes.
- Declare o consumo com `uses` no módulo da aplicação.
- Descubra e carregue implementações usando `ServiceLoader`.
- Permita adicionar uma implementação sem alterar a lógica principal da aplicação.

**Objetivo:** compreender serviços e descoberta de implementações no JPMS.

### 13.3 — Desafiante: Custom Runtime and Distribution

Prepare uma aplicação modular para distribuição.

Requisitos:
- Utilize `jdeps` para analisar dependências.
- Identifique os módulos necessários para a aplicação.
- Utilize `jlink` para criar uma imagem de runtime customizada.
- Explore opções como remoção de informações de debug, compressão e exclusão de manuais.
- Execute a aplicação usando o runtime gerado, sem depender de uma instalação Java externa.
- Pesquise como `jpackage` pode gerar um instalador para o sistema operacional.
- Documente o processo de build e distribuição.

**Objetivo:** compreender o fluxo de análise de dependências, criação de runtime e empacotamento de aplicações Java.

---

## Critério de conclusão

Para cada tema, avalie seu domínio de forma honesta:

- **Fundamental:** consigo implementar sem depender de exemplos prontos.
- **Intermediário:** consigo combinar os recursos e explicar as decisões principais.
- **Desafiante:** consigo resolver a maior parte, mesmo que precise consultar documentação ou ajustar a abordagem.

Não é necessário dominar todos os detalhes antes de avançar. Se os fundamentos estiverem sólidos e você conseguir resolver boa parte dos exercícios intermediários, avance para os próximos assuntos e retome lacunas conforme surgirem em projetos.

## Observações gerais

- Utilize Java moderno e evite APIs obsoletas quando houver alternativas atuais.
- Prefira pequenas classes com responsabilidades claras.
- Não adicione bibliotecas externas quando o exercício tiver como foco uma API nativa, exceto quando solicitado.
- Escreva testes ou, no mínimo, cenários de execução que cubram casos válidos e inválidos.
- Faça commits separados por tema ou exercício para acompanhar sua evolução.
