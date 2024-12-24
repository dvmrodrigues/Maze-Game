# LDTS - MAZE GAME


### INTRODUÇÃO

Este projeto consiste num jogo de masmorra, onde o objetivo é atravessar labirintos, evitar inimigos e completar todos os três níveis.
Ao longo dos labirintos é possível encontrar itens que representam diferentes mecânicas presentes no jogo.
Este projeto foi desenvolvido por David Rodrigues (up202303572@up.pt), Tomás Sousa (up202303524@up.pt) e Gustavo Oliveira (up202205770@up.pt) no âmbito da unidade curricular de LDTS. Somos o grupo 3 da turma 13 de 2024⁄25.



### FUNCIONALIDADES


- **Movimento do jogador** - O jogador move-se de acordo com as arrow keys presentes no teclado.
- **Movimento do inimigo** - O inimigo move-se de duas formas. Inicialmente, quando o jogador está fora do seu alcance, o inimigo move-se de forma aleatória e, posteriormente, com base num algoritmo que faz com que este siga o jogador dentro de um alcance pré-definido. A velocidade do inimigo aumenta ao longo dos níveis.
- **Vidas** - O jogador, no início de cada nível, possui um máximo de três vidas. A cada colisão com os inimigos perde uma vida e pode recuperá-las a partir das vidas presentes ao longo do mapa.
- **Chaves e Portão** - Para passar para o nível seguinte, o jogador tem de atravessar um portão que inicialmente se encontra fechado. Para o abrir, o jogador deve apanhar todas as chaves presentes no mapa e, depois de as apanhar, deslocar-se para o portão e passar para o próximo nível.
- **Booster** - Em todos os níveis está presente um booster de velocidade, que aumenta a velocidade do jogador para o dobro. O jogador perde este efeito se entrar em contacto com uma vida, com uma chave ou se passar de nível.
- **Níveis** - Implementamos um sistema de níveis afim de acrescentar dificuldade ao nosso jogo. A cada nível aumenta o número de inimigos, a sua velocidade e o número de chaves necessárias para abrir o portão.
- **Efeitos de Som** - Implementamos sons para os vários eventos que ocorrem durante o jogo, como apanhar itens, colidir contra inimigos e movimentação dentro de menus, por exemplo.
- **Menus** - Implementamos menus que nos permitem estabelecer conexão entre vários eventos do jogo. Temos um menu inicial que é mostrado quando abrimos o jogo, e menus para o caso de passar de nível, perder um nível e completar todos os níveis.


- **Dentro do Jogo**

![gif](docs/screenshots/mazegame.gif)

- **Menu Inicial**

![menu](docs/screenshots/Menu.png)

- **Menu Após Passar de Nível**

![levelpassedmenu](docs/screenshots/LevelPassed_Menu.png)

- **Menu Após Perder Um Nível**

![gameovermenu](docs/screenshots/GameOver_Menu.png)

- **Menu Após Vencer O Jogo**

![gamewinmenu](docs/screenshots/GameWin_Menu.png)

-----

### DESIGN PATTERNS

**UML**

![umlclasses](docs/screenshots/UML_ClassDiagram_MazeGame.png)

**UML Mudança de Estado**

![umlstate](docs/screenshots/UML_Communication_ChangeState_MazeGame.png)

**UML Communication Game**

![umlgame](docs/screenshots/UML_Communication_Game_MazeGame.png)

**UML Communication Menu**

![umlmenu](docs/screenshots/UML_Communication_Menu_MazeGame.png)

#### MVC ARCHITECTURAL PATTERN

**Problema**

Inicialmente, precisávamos de escolher o design pattern sobre o qual iríamos começar a estruturar o nosso trabalho. Com base nesta premissa, escolhemos o padrão MVC, por ser um padrão com o qual nos sentíamos confortáveis em trabalhar e por ser simples de analisar e localizar as várias classes não só por parte de quem está a fazer o projeto mas também de quem está a analisar o projeto pela primeira vez.

**O Padrão**

Então, aplicamos o padrão **MVC**. Este padrão consiste na presença de um pacote Model (que gerencia os dados e lógica do jogo), um pacote View (responsável por apresentar as informações ao utilizador) e um pacote Controller (que trata de processar os inputs do usuário e atualizar o Model e o View). Escolhemos este padrão como base pois melhora muito a organização do projeto e facilita a manutenção e reutilização do código, ao permitir que sejam feitas alterações em certos componentes sem que estas alterações afetem o resto do código.

**Implementação**

A seguinte imagem mostra como é que o padrão foi implementado.

![img](docs/screenshots/MVC_Explanation.png)

Os pacotes que constituem este design pattern estão representados abaixo:

- [Controller](src/main/java/com/t13g03/labirinto/controller)
- [Gui](src/main/java/com/t13g03/labirinto/gui)
- [Model](src/main/java/com/t13g03/labirinto/model)
- [Viewer](src/main/java/com/t13g03/labirinto/viewer)

**Consequências**

O uso deste padrão trouxe-nos os seguintes benefícios:

- As classes estão muito mais organizadas, facilitando a localização de problemas e a resolução dos mesmos.
- O projeto como um todo está muito mais organizado e legível, facilitando a análise do projeto e das suas classes para quem estiver a ver o projeto pela primeira vez.

#### STATE DESIGN PATTERN

**Problema**

O nosso jogo, tanto em conceito como na prática, consiste numa série de estados, visto que precisamos de trocar constantemente entre níveis e menus. Para nos facilitar a implementação de todos os diferentes estados que compunham o nosso jogo, optamos pela utilização deste design pattern.

**O Padrão**

Então, aplicamos o padrão **State**. Este padrão consiste na declaração dos diferentes estados que compõe o jogo, como os estados que representam os diferentes menus existentes e o estado de jogo.

**Implementação**

A seguinte imagem mostra como é que o padrão foi implementado.

![img](docs/screenshots/State_Explanation.png)

As classes onde foram representados os diferentes estados que fazem parte do jogo estão declaradas abaixo:

- [State](src/main/java/com/t13g03/labirinto/states/State.java)
- [GameState](src/main/java/com/t13g03/labirinto/states/GameState.java)
- [MenuState](src/main/java/com/t13g03/labirinto/states/MenuState.java)
- [LevelPassedMenuState](src/main/java/com/t13g03/labirinto/states/LevelPassedMenuState.java)
- [GameOverMenuState](src/main/java/com/t13g03/labirinto/states/GameOverMenuState.java)
- [GameWinMenuState](src/main/java/com/t13g03/labirinto/states/GameWinMenuState.java)

**Consequências**

O uso deste padrão trouxe-nos os seguintes benefícios:

- Maior facilidade na declaração dos menus, que foi o principal motivo que nos levou a utilizar este padrão.
- Permitiu-nos dividir esta parte do código mais modular, facilitando a sua manutenção em geral.

Mas também forneceu algumas dificuldades:
- Dificultou a realização de testes, sem a utilização de mocks estáticos ou Override de getters, por exemplo.

#### FACTORY METHOD DESIGN PATTERN

**Problema**

Este design pattern resolveu o nosso problema na criação de objetos, no que toca às classes referidas abaixo.

**O Padrão**

Então, aplicamos o padrão **Factory Method**. Este padrão delega a criação de objetos a métodos específicos, aumentando a flexibilidade do código.

**Implementação**

A seguinte imagem mostra como é que o padrão foi implementado.

![img](docs/screenshots/FactoryMethod_Explanation.png) 

As classes onde este padrão foi implementado estão declaradas abaixo:

- [State](src/main/java/com/t13g03/labirinto/states/State.java)
- [GameState](src/main/java/com/t13g03/labirinto/states/GameState.java)
- [MenuState](src/main/java/com/t13g03/labirinto/states/MenuState.java)
- [LevelPassedMenuState](src/main/java/com/t13g03/labirinto/states/LevelPassedMenuState.java)
- [GameOverMenuState](src/main/java/com/t13g03/labirinto/states/GameOverMenuState.java)
- [GameWinMenuState](src/main/java/com/t13g03/labirinto/states/GameWinMenuState.java)

**Consequências**

O uso deste padrão trouxe-nos os seguintes benefícios:

- Delegar a construção de objetos em certas classes e evitar redundância de métodos, que leva a uma simplificação do código.

#### GAME LOOP DESIGN PATTERN

**Problema**

Precisavamos de um padrão que nos permitisse atualizar os vários estados do jogo de forma eficiente. 

**O Padrão**

Então, aplicamos o padrão **Game Loop**. Este padrão consiste em atualizar o estado do jogo constantemente, com base num tempo, fazendo com que o jogo rode em loop e os gráficos sejam constantemente atualizados.

**Implementação**

A seguinte imagem mostra como é que o padrão foi implementado.

![img](docs/screenshots/Gameloop_Explanation.png) 

As classes onde este padrão foi implementado estão declaradas abaixo:

- [Game](src/main/java/com/t13g03/labirinto/Game.java)

**Consequências**

O uso deste padrão trouxe-nos os seguintes benefícios:

- Permitiu-nos controlar a taxa de atualização do jogo
- Dividiu o jogo em etapas claras, tornado o código mais legível

Mas também nos trouxe as seguintes dificuldades:
- Com a implementação deste padrão, um mesmo pedaço de código corre muitas vezes, o que leva a que tenhamos de investir bastante na sua eficiência.

#### SINGLETON DESIGN PATTERN

**Problema**

Há classes que não podem ser inicializadas mais do que uma vez, porque poderiam causar vários problemas.

**O Padrão**

Então, aplicamos o padrão **Singleton**. Este padrão consiste em instanciar a classe uma única vez e permitir o seu acesso a partir de todas as outras classes.

**Implementação**

A seguinte imagem mostra um exemplo de como o padrão está a ser implementado.

![img](docs/screenshots/Singleton_Explanation.png)

As classes onde este padrão foi implementado estão declaradas abaixo:

- [SoundManager](src/main/java/com/t13g03/labirinto/controller/sound/SoundManager.java)

**Consequências**

O uso deste padrão trouxe-nos os seguintes benefícios:

- Evitou a instanciações desnecessárias.
- Tornou mais simples a implementação dos sons

Mas também nos trouxe as seguintes dificuldades:

- Foi mais difícil testar esta classe, visto que o Mockito não permite fazer Mock de Singletons, então tivemos de fazer injeção de dependências.


-----

### TESTING

- Screenshot of coverage report.

![Coverage Report](docs/screenshots/Coverage_Report_MazeGame.png)

- Screenshot of mutation testing report:

![Mutation Testing Report](docs/screenshots/PITest_Report_MazeGame.png)

-----

### AUTO-AVALIAÇÃO

O trabalho não foi dividido de forma específica ou pré-delimitada. O objetivo era determinar o objetivo de tarefas a realizar no dia e tentar distribuí-las de forma mais ou menos igual, focando também nos pontos mais fortes de cada um dos membros do grupo.

**Percentagem de trabalho realizada por cada um dos membros do grupo**:

- David Rodrigues: 55%
- Gustavo: 2%
- Tomás: 43%