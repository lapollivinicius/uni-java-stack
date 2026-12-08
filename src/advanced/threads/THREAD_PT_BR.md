# Threads

Thread é uma unidade de execução num processo. 
Ela representa um fluxo de execução independente, com o seu próprio 
estado de execução, pilha e registradores, mas compartilha recursos do 
processo, como heap e objetos.

Multithreading pode melhorar throughput, responsividade e utilização de 
recursos, mas também pode adicionar overhead e até prejudicar o desempenho.

### Tipos de Execução MultiThreading

| Conceito         | 	Definição                                                                                             |
|------------------|--------------------------------------------------------------------------------------------------------|
| Concorrência     | 	Múltiplas tarefas progridem durante um mesmo intervalo de tempo, sem exigir execução simultânea.      |
| Paralelismo      | 	Múltiplas tarefas executam literalmente ao mesmo tempo, em diferentes unidades de processamento.      |
| Time-sharing     | 	O processador alterna entre tarefas, distribuindo intervalos de execução.                             |
| Assincronicidade | 	Uma operação pode ser iniciada sem que o fluxo chamador precise aguardar sua conclusão imediatamente. |

### Como Funciona no Java o RunTime e MultiThreading?

`CLASS > JVM > SO > RAM > CPU`

No java por padrão, o fluxo funciona da seguinte forma: A classe é compilada gerando assim o byte code, 
o qual pode ser executado pela JVM com o SO e a máquina e máquina executa o programa assim como processos que 
já são executados, levando a memória RAM e assim sendo processados pelo processador.

Já em casos de multithreading via Platform Thread, a máquina é responsável por gerênciar a execução simultânea
das threads, usando o escalonador como controle, o qual é responsável por Bloquear, Executar e finalizar execuções
das Threads.

Por conta do controle e gestão de execução de threads ser feito pela máquina e o escalonador, isso trás
pouco controle e previsibilidade na execução das threads em momento de desenvolvimento, sendo necessário o
uso de alguns artifícios para contornar certos problemas ou até alterando a construção de determinada 
funcionalidade para se adaptar a execução simultânea.

### Principais problemas de concorrencia

| Problema       | 	Definição                                                                                                  |
|----------------|-------------------------------------------------------------------------------------------------------------|
| Race Condition | O resultado depende da ordem ou do interleaving de execuções concorrentes que acessam estado compartilhado. |
| Starvation     | Uma thread fica continuamente sem acesso aos recursos necessários para progredir.                           |
| Deadlock	      | Duas ou mais threads ficam bloqueadas esperando recursos umas das outras, sem conseguir progredir.          |
| Livelock       | Threads continuam executando e reagindo umas às outras, mas não conseguem avançar efetivamente.             |

### Troca de contexto (Context Switching)

Troca de contexto consiste na troca de uma thread pela outra a nível de execução no processador, junto
aos processos. Ao trocar um thread por outra é necessário realizar algumas tarefas como, alterar ponteiros e
registradores, alterar estado de threads e outros. Essa execução gera certo custo de processamento e 
assim tempo. Contudo, esse foi um dilema "corrigido" nas novas versões de thread, as virtuais threads, 
java +21.


### Como java resolve esses problemas?

Um dos maiores problemas na concorrencia é o compartilhamento de memória de forma sincronizada. Pensando
nisso java tem recursos como:

- `synchronized`: Podendo ser usado como um bloco junto ao um `MONITOR` para permitir acesso
controlado aos dados entre as threads (POSSIVELMENTE LEGADO) ou como definição para um método ou atributo.
Essa keyword torna sincronizado o método, bloco ou atributo entre as threads, garantindo assim uma certa 
consistência de dados.
- `volatile`: Similar a `synchronized`, porém para garantir uma certa visibilidade de 
dados e garantir uma ordem de execução.
- Classes Atomicas: São classes para objetos no java que provem nativamente recursos que sincronizam
os dados entre as threads.
- Threads.PRIORITY: Podemos definir prioridades na execução de algumas threads.
- Thread.yield: Podemos definir uma thread para ser executada na sequência, sendo isso umas sugestão.

Java também dispoe de recursos como `ExecutorService` que abstrai a implementação de threads de uma 
forma mais eficiente, separando tasks e gerando mais controle na concorrencia. `Thread Pools`, conjunto 
de threads com filas e pré-criadas podendo ser reutilizadas. `Callable` que permite o retorno de algum dado,
diferente de `Runnable`.


