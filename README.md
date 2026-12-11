# Central de Comando de Elevador

| | |
|---|---|
| Curso | Sistemas para Internet (IFPB) |
| Disciplina | Padrões de Projeto de Software |
| Período | 5º |
| Professor | Alex Sandro da Cunha Rêgo |
| Equipe 5 | Caio Mayan, Messias dos Santos e Erick Felipe |

## Sobre o projeto

É a simulação da central de comando de um elevador, feita em Java. O elevador recebe chamadas da cabine e dos andares, decide a ordem de atendimento com um dos três algoritmos do enunciado (FCFS, SSTF ou SCAN), abre e fecha a porta sozinho e mostra tudo num painel no console.

Os dados vêm de dois arquivos CSV na pasta `dados`: um com a configuração do elevador e outro com o roteiro da simulação, dividido em etapas. No fim do roteiro dá para continuar testando digitando comandos.

## Como rodar

Precisa do JDK 17 ou mais novo. Não tem biblioteca externa nem Maven.

- Windows: dê dois cliques em `executar.bat`.
- Linux ou macOS: `sh executar.sh`.

Os dois scripts compilam e rodam o projeto. Pelo terminal, de dentro da pasta do projeto, os comandos são estes:

```
javac --release 17 -encoding UTF-8 -d out -sourcepath src src/elevador/App.java
java -cp out elevador.App
```

Pela IDE, rode a classe `elevador.App` usando a pasta do projeto como diretório de trabalho, senão ela não acha a pasta `dados`.

Quando rodar:

1. A simulação mostra uma etapa por vez. Aperte Enter para ir para a próxima.
2. Depois da etapa 9 começa o modo interativo. Digite comandos no mesmo formato do CSV, por exemplo `CABINE;5`, `PAVIMENTO;3;SUBIR`, `ENTRA;Ana;70`, `ALGORITMO;SSTF` ou `EXECUTAR`.
3. Digite `SAIR` para terminar.

Para começar com outro algoritmo, troque `SCAN` por `FCFS` ou `SSTF` na linha `algoritmo` do `dados/configuracao.csv`. Não precisa mexer no código.

## Arquivos CSV

`dados/configuracao.csv`:

| Parâmetro | Valor | Significado |
|---|---|---|
| `andares` | 10 | quantidade de andares (0 a 9) |
| `capacidade_kg` | 600 | peso máximo que o elevador leva |
| `algoritmo` | SCAN | algoritmo inicial |

`dados/cenario.csv` tem um comando por linha:

| Comando | O que faz |
|---|---|
| `ETAPA;título;descrição` | começa uma nova etapa |
| `CABINE;andar` | aperta um botão de andar dentro da cabine |
| `PAVIMENTO;andar;SUBIR` ou `DESCER` | chama o elevador de um andar |
| `ABRIR_PORTA` e `FECHAR_PORTA` | botões de porta da cabine |
| `ENTRA;nome;peso` e `SAI;nome` | uma pessoa ou objeto entra ou sai |
| `ALGORITMO;nome` | troca o algoritmo |
| `PASSO;n` | anda n passos (um andar por passo) |
| `EXECUTAR` | anda até atender todas as chamadas |
| `PAINEL` | mostra o painel |

No painel, `3^` é uma chamada do botão de subir do 3º andar e `7v` é do botão de descer do 7º. Usamos `^` e `v` no lugar das setas porque alguns terminais do Windows mostravam `?` no lugar delas.

## Etapas da simulação

| Etapa | O que mostra | Requisitos |
|---|---|---|
| 1 | Elevador parado no térreo com a porta aberta | 1, 4 e 5 |
| 2 | Primeira viagem com chamadas da cabine e de um andar | 2, 3, 6 a 12 e 15 |
| 3 | Cenário do enunciado com FCFS: 5 -> 8 -> 3 -> 1 -> 7 | 13 e 14 |
| 4 | Mesmo cenário com SSTF: 5 -> 7 -> 8 -> 3 -> 1 | 13 e 14 |
| 5 | Mesmo cenário com SCAN: 5 -> 7 -> 8 -> 9 -> 3 -> 1 | 12, 13 e 14 |
| 6 | Troca de FCFS para SCAN com o elevador andando | 14 |
| 7 | Botões de abrir e fechar porta | 3, 5, 7 e 8 |
| 8 | Sobrecarga: entra um piano e o elevador não sai | 16 |
| 9 | Comandos errados mostram o erro e a simulação continua | exceções |

## Classes

| Pasta | Classe | O que faz |
|---|---|---|
| `elevador` | `App` | lê a configuração, monta o elevador e começa a simulação |
| | `Simulacao` | lê o `cenario.csv` e depois os comandos digitados |
| `modelo` | `Requisicao` | uma chamada: o andar e o botão (subir, descer ou da cabine) |
| | `Direcao` | subir, descer ou nenhuma |
| | `Carga` | o que está dentro do elevador (nome e peso) |
| | `ElevadorException` | erro do sistema, como andar que não existe |
| `estado` | `Elevador` | o elevador, que é a central de comando |
| | `EstadoElevador`, `EstadoParado`, `EstadoSubindo`, `EstadoDescendo` | o que o elevador faz em cada situação |
| `estrategia` | `EstrategiaEscalonamento`, `EstrategiaFcfs`, `EstrategiaSstf`, `EstrategiaScan` | os algoritmos de escalonamento |
| `iterador` | `ListaDeRequisicoes` | a lista de chamadas pendentes |
| | `Iterador`, `IteradorFcfs`, `IteradorSstf`, `IteradorScan` | percorrem a lista na ordem de cada algoritmo |
| `comando` | `Comando`, `BotaoDaCabine`, `BotaoDoPavimento`, `BotaoAbrirPorta`, `BotaoFecharPorta` | os botões |
| `observador` | `Publicadora`, `Assinante`, `Painel` | avisam o que acontece e mostram no console |
| `proxy` | `Motor`, `MotorReal`, `MotorProxy`, `SobrecargaException` | o motor e o controle de peso |

## Padrões de projeto

Usamos seis padrões, cada um numa pasta com o nome dele.

| Padrão | Onde | Para quê |
|---|---|---|
| State | `estado/` | parado, subindo e descendo |
| Strategy | `estrategia/` | trocar o algoritmo de escalonamento |
| Iterator | `iterador/` | percorrer as chamadas na ordem do algoritmo |
| Command | `comando/` | os botões da cabine e dos andares |
| Observer | `observador/` | mostrar no painel o que o elevador faz |
| Proxy | `proxy/` | barrar a partida com excesso de peso (requisito 16) |

### State

O elevador age diferente quando está parado e quando está andando. Por exemplo, o botão de abrir porta só funciona parado. Por isso cada situação virou uma classe que implementa `EstadoElevador`: `EstadoParado`, `EstadoSubindo` e `EstadoDescendo`. O `Elevador` guarda o estado atual e repassa para ele o passo e os botões de porta.

Quando sai, o estado parado escolhe o sentido, fecha a porta e troca o estado para subindo ou descendo. Quando chega, o estado subindo ou descendo abre a porta e volta para parado. É assim que a porta abre e fecha sozinha.

O `Elevador` fica na mesma pasta dos estados para que os métodos que só eles usam, como `parar()` e `moverUmAndar()`, não precisem ser públicos.

### Strategy

Cada algoritmo é uma classe filha de `EstrategiaEscalonamento`: `EstrategiaFcfs`, `EstrategiaSstf` e `EstrategiaScan`. O `Elevador` só conhece a classe mãe, então trocar o algoritmo é só chamar `setEstrategia`, mesmo com o elevador andando. O método `EstrategiaEscalonamento.criar` pega o nome escrito no CSV e devolve o algoritmo certo.

O SCAN tem uma regra a mais: vai até o último andar antes de voltar. Para isso ele sobrescreve o método `alvoDoDeslocamento`.

### Iterator

A `ListaDeRequisicoes` guarda as chamadas na ordem em que chegaram, sem repetir. Para saber a próxima parada, o elevador pede um iterador a ela, e cada algoritmo cria o seu:

- `IteradorFcfs` percorre na ordem de chegada;
- `IteradorSstf` vai sempre para a chamada mais próxima;
- `IteradorScan` pega primeiro tudo o que está no sentido em que o elevador vai e depois o resto.

Criamos a nossa própria interface `Iterador`, com `temProximo()` e `proximo()`. Como o andar e as chamadas mudam a cada andar, o elevador cria um iterador novo a cada passo e pega só o primeiro.

### Command

Cada botão é uma classe que implementa `Comando`, com o método `executar()`: `BotaoDaCabine`, `BotaoDoPavimento`, `BotaoAbrirPorta` e `BotaoFecharPorta`. A `Simulacao` lê a linha do CSV, cria o botão e chama `executar()`, sem precisar saber o que o botão faz.

### Observer

Usamos os nomes do Refactoring Guru. A `Publicadora` é a classe que guarda os assinantes e avisa todos eles (`inscrever`, `desinscrever` e `notificarAssinantes`). O `Elevador` herda dela. `Assinante` é a interface de quem quer ser avisado, e o `Painel` é o assinante que mostra as mensagens e o quadro do painel no console.

Assim nenhuma classe do sistema usa `System.out.println`. O `main` cria o `Painel` passando o `System.out` e inscreve ele no elevador.

### Proxy

O `MotorProxy` implementa a mesma interface `Motor` que o `MotorReal` e fica na frente dele. Antes de cada partida, o `Elevador` passa o peso que está levando. Se passar da capacidade, o proxy não liga o motor e lança `SobrecargaException`. O estado parado trata o erro: o elevador não sai, a porta continua aberta e o último que entrou sai.

## Diagrama de classes

![Diagrama de classes](docs/diagrama-de-classes.png)

As classes estão agrupadas pelo padrão de que fazem parte. O diagrama foi feito em PlantUML, e o código dele está em [docs/diagrama-de-classes.puml](docs/diagrama-de-classes.puml).

## Requisitos funcionais

| Req. | Como fizemos | Etapa |
|---|---|---|
| 1 | O número de andares vem do `configuracao.csv` e não muda depois. O elevador começa parado no térreo. | 1 |
| 2 | Comando `CABINE`. Dá para marcar vários andares. | 2 |
| 3 | O térreo é o andar 0. Abrir e fechar porta são botões (`BotaoAbrirPorta` e `BotaoFecharPorta`). | 2 e 7 |
| 4 | Parado e sem chamadas, o elevador só espera. | 1 |
| 5 | No estado parado a porta fica aberta. | 1 e 7 |
| 6 | O estado parado compara o andar atual com o destino para saber se sobe ou desce. | 2 |
| 7 | A porta fecha antes de sair, e o elevador não anda com a porta aberta. | 2 e 7 |
| 8 | A porta fecha na saída e abre na chegada, nas trocas de estado. | 2 e 7 |
| 9 | A cada andar o painel mostra a lista de chamadas e `subindo [ andar ]` ou `descendo [ andar ]`. | 2 |
| 10 | Na chegada o painel mostra `Atual [ andar ]` com a lista atualizada. | 2 |
| 11 | Comando `PAVIMENTO` com `SUBIR` ou `DESCER`. O térreo não tem botão de descer e o último andar não tem de subir. | 2 e 9 |
| 12 | É o SCAN, que é o algoritmo inicial. | 2 e 5 |
| 13 | FCFS, SSTF e SCAN fazem o mesmo caminho das tabelas do enunciado. | 3, 4 e 5 |
| 14 | O algoritmo vem do `configuracao.csv` e pode ser trocado durante a simulação sem mudar o código do `Elevador`. | 3 a 6 |
| 15 | Atendidas todas as chamadas, o elevador fica parado onde está. | 2 |
| 16 | Requisito novo: capacidade máxima de peso (explicado abaixo). | 8 |

### Requisito 16: capacidade máxima de peso

O requisito que criamos foi o limite de peso. Pessoas e objetos entram com nome e peso (`ENTRA;Piano;480`), e o elevador tem uma capacidade em kg definida no `configuracao.csv`. Se o peso passar do limite, o elevador não sai, a porta fica aberta e o último que entrou tem que sair.

Isso pedia um padrão que ainda não usávamos: o Proxy. O `MotorProxy` controla o acesso ao motor e só deixa ele ligar dentro da capacidade.

## Requisitos não funcionais

- **SOLID:** cada classe tem uma função só. O `Elevador` depende de abstrações (`EstrategiaEscalonamento`, `EstadoElevador`, `Motor`, `Assinante`), então dá para criar um algoritmo ou um estado novo sem mexer nele.
- **Encapsulamento:** todos os atributos são privados, e os métodos que só os estados usam não são públicos.
- **Exceções:** erros como andar que não existe, botão que não existe ou sobrecarga lançam `ElevadorException`. A simulação mostra o erro e continua (etapa 9).
- **Reuso e baixo acoplamento:** a `Publicadora` serve para qualquer classe que precise avisar alguém. O `Elevador` não sabe que existe console nem quais algoritmos existem.
- **Padrões:** seis, quando o mínimo é cinco.
- **Sem `System.out.println` nos métodos:** a saída passa pelo Observer e só o `Painel` escreve no console.
- **Fácil de entender:** a simulação vai etapa por etapa, e cada comando aparece antes do resultado (`> CABINE 5`).

## Requisitos de execução

- **E1:** a configuração e o roteiro vêm de `dados/configuracao.csv` e `dados/cenario.csv`.
- **E2:** só precisa do JDK. Os scripts `executar.bat` e `executar.sh` compilam e rodam com um clique ou um comando.
- **E3:** o roteiro tem 9 etapas, cada uma com os requisitos que mostra, e para entre elas. Depois dá para testar outros casos no modo interativo.

## Decisões que tomamos

- O enunciado lista as chamadas como [1, 8, 3↑, 7↓], mas as tabelas usam a ordem 8, 3↑, 1, 7↓. Usamos a das tabelas, que é a que dá o caminho do FCFS.
- No SSTF, se duas chamadas estão à mesma distância, o elevador prefere subir. O enunciado não fala disso, e é o que dá o caminho da tabela.
- O SCAN para em chamadas do caminho mesmo que o botão seja do outro sentido, como o 7↓ na tabela do enunciado.

## Divisão da equipe

| Integrante | Padrões | Partes |
|---|---|---|
| Caio Mayan | State e Proxy | `Elevador`, estados, `Carga` e motor |
| Messias dos Santos | Strategy e Iterator | algoritmos, iteradores, CSVs e diagrama |
| Erick Felipe | Command e Observer | botões, painel, simulação, scripts e README |
