# Central de Comando de Elevador

Projeto da disciplina Padrões de Projeto de Software (Sistemas para Internet, IFPB, 5º período).

- Professor: Alex Sandro da Cunha Rêgo
- Equipe 5: Caio Mayan, Messias e Erick

O sistema simula a central de comando de um elevador. A configuração e o roteiro da simulação são lidos de arquivos CSV, e o resultado aparece no console no formato do painel pedido no enunciado.

## Como executar

É preciso ter o JDK 17 ou mais novo instalado. O projeto não usa bibliotecas externas.

No Windows, rode `executar.bat` (ou dê dois cliques nele). No Linux ou no macOS, rode `sh executar.sh`.

Os scripts compilam o código para a pasta `out` e executam a simulação. Também dá para fazer na mão, a partir da pasta do projeto:

```
javac --release 17 -encoding UTF-8 -d out -sourcepath src src/elevador/App.java
java -cp out elevador.App
```

Para rodar pela IDE, use a classe `elevador.App` com a pasta do projeto como diretório de trabalho (os CSVs ficam na pasta `dados`).

A simulação para entre uma etapa e outra: aperte Enter para ver a próxima. Depois da última etapa, o programa entra no modo interativo, em que dá para digitar comandos no mesmo formato do `cenario.csv` (por exemplo `CABINE;5`, `PAVIMENTO;3;SUBIR`, `ENTRA;Ana;70`, `ALGORITMO;SSTF`, `EXECUTAR`). Digite `SAIR` para terminar.

Para começar com outro algoritmo, troque o valor da linha `algoritmo` em `dados/configuracao.csv` (`FCFS`, `SSTF` ou `SCAN`). Não é preciso mexer no código.

## Como funciona

1. O `App` lê `dados/configuracao.csv` (número de andares, capacidade e algoritmo inicial) e monta o motor e o `Elevador`, que faz o papel da central de comando.
2. A `Simulacao` lê `dados/cenario.csv` e executa uma linha por vez, esperando um Enter entre as etapas. No fim, ela passa a ler os comandos digitados no teclado (modo interativo), com as mesmas regras do CSV. Os botões viram comandos; as outras linhas (trocar algoritmo, entrar e sair volumes, avançar a simulação) chamam o elevador direto.
3. O `Elevador` guarda as requisições numa `ListaDeRequisicoes` e repassa o trabalho para o seu estado atual (parado, subindo ou descendo). Cada passo da simulação move o elevador um andar.
4. Para saber a próxima parada, o elevador pede à lista de requisições um iterador, e a lista usa a estratégia de escalonamento para decidir qual iterador criar.
5. Tudo o que acontece é avisado ao painel, que é o único que escreve no console.

## Estrutura

O código fica em `src/elevador`, com uma pasta para cada padrão:

```
src/elevador/
├── App.java            lê a configuração e monta o elevador
├── Simulacao.java      lê o cenário e executa linha por linha
├── modelo/             Direcao, Requisicao, Carga (os volumes a bordo e o peso total) e ElevadorException
├── estado/             State: Elevador (o contexto), EstadoElevador, EstadoParado, EstadoSubindo e EstadoDescendo
├── estrategia/         Strategy: EstrategiaEscalonamento, EstrategiaFcfs, EstrategiaSstf e EstrategiaScan
├── iterador/           Iterator: Iterador (a interface), ListaDeRequisicoes (a coleção), IteradorFcfs, IteradorSstf e IteradorScan
├── comando/            Command: Comando, BotaoDaCabine, BotaoDoPavimento, BotaoAbrirPorta e BotaoFecharPorta
├── observador/         Observer: Publicadora, Assinante e Painel
└── proxy/              Proxy: Motor, MotorReal, MotorProxy e SobrecargaException
```

O `Elevador` fica junto dos estados porque é o contexto do State: assim os métodos que só os estados usam, como `parar()` e `moverUmAndar()`, não precisam ser públicos.

Fora do código: `dados/` tem os CSVs da simulação, `docs/` tem o diagrama de classes, e `executar.bat` e `executar.sh` compilam e rodam o projeto.

## Diagrama de classes

![Diagrama de classes](docs/diagrama-de-classes.png)

O diagrama foi feito em PlantUML (fonte em [docs/diagrama-de-classes.puml](docs/diagrama-de-classes.puml)). As classes estão agrupadas pelo padrão de projeto em que participam.

## Padrões de projeto

**State.** O elevador muda de comportamento conforme está parado ou em movimento, então cada situação é um estado: `EstadoParado`, `EstadoSubindo` e `EstadoDescendo`, que implementam `EstadoElevador`. O `Elevador` guarda o estado atual e repassa para ele as ações de passo, abrir porta e fechar porta. Parado significa porta aberta. Ao partir, o estado parado escolhe o sentido, a porta fecha e o elevador passa para subindo ou descendo; ao chegar ao destino, a porta abre e ele volta a ficar parado. Por isso a porta abre e fecha sozinha, e o botão de abrir não funciona com o elevador andando.

**Strategy.** Os algoritmos de escalonamento são as classes `EstrategiaFcfs`, `EstrategiaSstf` e `EstrategiaScan`, que herdam da classe abstrata `EstrategiaEscalonamento`. O `Elevador` só conhece a classe abstrata. O algoritmo inicial vem da configuração e pode ser trocado durante a simulação com `setEstrategia`. O método `EstrategiaEscalonamento.criar` transforma o nome escrito no CSV no objeto certo. O SCAN sobrescreve `alvoDoDeslocamento` para ir até o último andar antes de inverter; os outros usam o da classe abstrata.

**Iterator.** A coleção do padrão é a `ListaDeRequisicoes`, que guarda as requisições em ordem de chegada e sem repetidas (um `ArrayList` que não aceita requisição igual). Criamos a nossa própria interface `Iterador`, com `temProximo()` e `proximo()`, em vez de usar a do Java. O método `criarIterador` devolve um iterador que percorre as requisições na ordem do algoritmo atual, e cada estratégia diz qual é o seu: `IteradorFcfs` segue a ordem de chegada, `IteradorSstf` vai sempre para a mais próxima e `IteradorScan` atende primeiro tudo o que está no sentido atual. O iterador só percorre a lista; quem remove requisições e move o elevador é o `Elevador`. Como o andar, o sentido e a lista mudam durante a viagem, o elevador cria um iterador novo a cada andar e usa o primeiro elemento como próxima parada. O iterador percorre uma cópia, então a lista pode mudar durante a viagem sem afetar quem está percorrendo.

**Command.** Os botões da cabine (andar, abrir porta e fechar porta) e os botões dos pavimentos (subir e descer) são comandos: `BotaoDaCabine`, `BotaoAbrirPorta`, `BotaoFecharPorta` e `BotaoDoPavimento`, que implementam `Comando`. A `Simulacao` cria o botão a partir da linha do CSV e chama `executar()`, sem saber o que cada botão faz no elevador.

**Observer.** Seguimos a estrutura do padrão com os nomes do Refactoring Guru. A **publicadora** é a classe abstrata `Publicadora`: ela guarda a lista de assinantes e tem `inscrever`, `desinscrever` e `notificarAssinantes`. O `Elevador` herda de `Publicadora` e, em vez de escrever no console, notifica os assinantes sempre que algo acontece (passando a mensagem ou os dados do painel). O **assinante** é a interface `Assinante`, com `atualizar` e `atualizarPainel`, e o `Painel` é o assinante concreto: o `main` (cliente) inscreve o painel no elevador, e ele mostra as mensagens e o quadro com a lista de requisições, a situação e o andar. Assim não há `System.out.println` nos métodos das classes do sistema.

**Proxy.** É o padrão do requisito novo (16). O `MotorProxy` tem a mesma interface do `MotorReal` e fica na frente dele. Antes de cada partida, o `Elevador` passa o peso total da `Carga` e o proxy compara com a capacidade: com sobrecarga, não liga o motor e lança `SobrecargaException`. Quem decide o que fazer é o estado parado: o elevador não parte, a porta continua aberta e o último a entrar sai.

## Requisitos funcionais

| Req. | Como foi resolvido |
|---|---|
| 1 | O número de andares vem da configuração e não muda depois. A simulação começa com o elevador parado no térreo. |
| 2 | Linha `CABINE` (botão da cabine). Vários andares podem ser marcados. |
| 3 | Térreo é o andar 0. Os botões de abrir e fechar porta são comandos. |
| 4 | Parado e sem requisições, o elevador só espera. |
| 5 | No estado parado a porta fica aberta. |
| 6 | O estado parado define o sentido comparando o andar atual com o destino. |
| 7 | A porta fecha antes de partir, e o elevador não se move com a porta aberta. |
| 8 | A porta abre e fecha nas trocas de estado (partida e chegada). |
| 9 | A cada andar o painel mostra a lista de requisições e `subindo [andar]` ou `descendo [andar]`. |
| 10 | Na chegada o painel mostra `Atual [andar]`, com a porta aberta e a lista atualizada. |
| 11 | Linha `PAVIMENTO` com `SUBIR` ou `DESCER`. O térreo não tem botão de descer e o último andar não tem botão de subir. |
| 12 | Comportamento do SCAN, que é o algoritmo inicial na configuração. |
| 13 | FCFS, SSTF e SCAN, testados com o cenário base do enunciado. |
| 14 | O algoritmo vem da configuração e pode ser trocado durante a simulação (etapa 6), sem mudar o código do `Elevador` (a central de comando), que só conhece a classe abstrata `EstrategiaEscalonamento`. |
| 15 | Quando as requisições acabam, o elevador fica parado no andar em que está. |
| 16 | Requisito novo, descrito logo abaixo: capacidade máxima de carga (Proxy, etapa 8). |

**Requisito 16 (novo): capacidade máxima de carga.** O elevador tem uma capacidade em kg, definida na configuração (`capacidade_kg`). Qualquer volume pode entrar com o elevador parado (uma pessoa, um piano, uma caixa), com nome e peso. Antes de partir, o peso total é verificado: se passar da capacidade, o elevador não parte, a porta continua aberta e o último volume que entrou sai. Esse controle de acesso ao motor é o papel do padrão Proxy, que ainda não era usado no projeto: o `MotorProxy` fica na frente do `MotorReal` com a mesma interface e só deixa partir dentro da capacidade.

Com o cenário base do enunciado (10 andares, elevador no 5, requisições 8, 3↑, 1 e 7↓), o elevador faz o mesmo caminho das tabelas (etapas 3, 4 e 5 da simulação): FCFS 5→8→3→1→7, SSTF 5→7→8→3→1 e SCAN 5→7→8→9→3→1, invertendo o sentido no 9.

## Requisitos não funcionais

- **SOLID.** Cada classe tem uma responsabilidade (o `Painel` só mostra, a `Carga` só soma o peso, a `Simulacao` só lê o roteiro). As partes que variam ficam atrás de abstrações (`EstrategiaEscalonamento`, `Iterador`, `EstadoElevador`, `Motor`, `Assinante`, `Comando`), então dá para criar um algoritmo, um estado ou uma tela nova sem mexer no `Elevador` (aberto/fechado). O `Elevador` depende dessas abstrações, não das classes concretas de algoritmo, motor ou tela.
- **Encapsulamento.** Os atributos são privados. Os métodos que só os estados usam (`parar()`, `moverUmAndar()`, `iniciarMovimento()`) não são públicos: ficam visíveis só no pacote `estado`.
- **Exceções.** Os erros do sistema são `ElevadorException`: andar que não existe, botão que não existe (descer no térreo, subir no último andar), volume que não está no elevador. A `SobrecargaException` herda dela e é tratada pelo estado parado. Na simulação, um erro é mostrado e a simulação continua; uma linha errada no CSV mostra "linha N inválida".
- **Reuso.** A `Publicadora` serve para qualquer classe que precise avisar assinantes. Os botões, as estratégias e os iteradores são intercambiáveis porque implementam a mesma interface.
- **Baixo acoplamento.** O `Elevador` não conhece o console, nem os algoritmos concretos, nem o motor real. A `Simulacao` só cria botões e chama `executar()`.
- **Padrões.** Seis: State, Strategy, Iterator, Command, Observer e Proxy (o mínimo é cinco).
- **Sem `System.out.println`.** Nenhuma classe do sistema escreve no console. Tudo passa pela `Publicadora` e chega ao `Painel`, que recebe a saída no `main`.
- **Cenário fácil de entender.** A simulação é dividida em etapas com título e descrição, e cada comando aparece antes do seu resultado (`> CABINE 5`).

## Requisitos de execução

- E1: a configuração e o cenário são carregados de `dados/configuracao.csv` e `dados/cenario.csv`.
- E2: basta o JDK 17+, sem bibliotecas nem Maven, e os scripts compilam e executam com um comando.
- E3: a simulação é dividida em 9 etapas numeradas, cada uma com os requisitos que demonstra, e para entre elas para dar tempo de ler. Depois, o modo interativo permite testar outros casos sem editar o CSV.

## Decisões que tomamos

- O enunciado lista o estado inicial como [1, 8, 3↑, 7↓], mas os exemplos usam a ordem de chegada 8, 3↑, 1, 7↓. Usamos 8, 3↑, 1, 7↓, que é a que bate com a tabela do FCFS.
- No SSTF, quando duas requisições estão à mesma distância, o elevador prefere subir. O enunciado não define isso, e é o que reproduz a tabela.
- No console, o botão de subir aparece como `^` e o de descer como `v` (por exemplo, `3^` e `7v`). Com as setas ↑ e ↓, alguns terminais do Windows e algumas IDEs mostravam `?` no lugar delas.
- O SCAN vai até o último andar antes de inverter, como na tabela do enunciado, e atende as chamadas do caminho mesmo que a seta seja do outro sentido (para no 7↓ subindo). Parado e sem sentido, ele começa subindo se houver chamada acima.
- A carga do elevador é qualquer volume (uma pessoa, um piano, uma caixa), com nome e peso. Os volumes entram e saem com o elevador parado, e na sobrecarga sai o último que entrou.

## Arquivos do cenário

`configuracao.csv` tem os parâmetros `andares`, `capacidade_kg` e `algoritmo`. Em `cenario.csv`, cada linha é um comando: `ETAPA;título;descrição`, `CABINE;andar`, `PAVIMENTO;andar;SUBIR|DESCER`, `ABRIR_PORTA`, `FECHAR_PORTA`, `ENTRA;nome;peso`, `SAI;nome`, `ALGORITMO;nome`, `PASSO;quantidade`, `EXECUTAR` (anda até atender tudo) e `PAINEL`.

## Divisão da equipe

- Caio: State e Proxy (`Elevador`, estados, `Carga` e motor com proxy).
- Messias: Strategy e Iterator (algoritmos, iteradores, arquivos CSV e diagrama).
- Erick: Command e Observer (botões, painel, simulação, scripts e README).
