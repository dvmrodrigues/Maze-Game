# LDTS_T13_G03 - Maze Escape

## Descrição do Jogo

O Maze Game é um jogo desafiante que desenvolvemos com o objetivo de proporcionar uma experiência imersiva e estratégica.

O jogador deve explorar um labirinto, recolher chaves para abrir portões e escapar enquanto evita inimigos.

Este projeto foi desenvolvido por David Rodrigues (up202303572@fe.up.pt), Tomás Sousa (up202303524@fe.up.pt) e Gustavo Oliveira (up202205770@fe.up.pt).

Este jogo foi inteiramente concebido e implementado por nós, utilizando os conhecimentos adquiridos na disciplina de Laboratório de Desenho e Teste de Software.

## Funcionalidades Implementadas

### Menus

Implementamos um sistema de menus utilizando controlos específicos, como MenuController, GameOverMenuController ou LevelPassedMenuController.

O utilizador movimenta-se através das setas do teclado.

### Controlo do Jogador

Desenvolvemos o PlayerController para gerir o movimento e as interações do jogador no labirinto.

Este controlo utiliza métodos como movePlayerUp e movePlayerDown, que verificam se o movimento é permitido (evitando paredes ou portões fechados) antes de atualizar a posição do jogador.

### Inimigos

Os inimigos foram implementados com o controlo EnemyController.

Este controlo utiliza métodos como chasePlayer e patrol para gerir o movimento dos inimigos.

A classe MazeController é responsável por coordenar e sincronizar as ações do jogador e dos inimigos durante o jogo.

### Colisões

Criámos um sistema robusto de deteção de colisões que impede movimentos não permitidos e verifica interações com itens e inimigos.

No PlayerController, as colisões são verificadas antes de cada movimento, garantindo que o jogador só interage com elementos válidos no labirinto.

### Níveis Gerados Automaticamente

A classe Maze contém as células e os tipos de objetos (paredes, portões, itens) distribuídos aleatoriamente.

O método generateMaze assegura layouts únicos e ajusta a dificuldade de acordo com o nível.

### Sistema de Vidas e Tentativas

O Player inclui métodos para gerir vidas e tentativas.

Implementamos lógica para reduzir o número de vidas ao colidir com inimigos e restaurá-las ao recolher itens de cura.

### Implementação de Sons

Desenvolvemos o SoundManager como um singleton para simplificar a gestão de sons no jogo, garantindo eficiência e consistência.

Cada evento, tais como recolha de itens ou perda de vida, aciona um som específico.

## Funcionalidades Planeadas

### Modo Tutorial

Pretendemos implementar um tutorial inicial que ensina as  regras básicas do jogo, com instruções guiadas.

### Sistema de Pontuação

Adicionamos um sistema de pontuação baseado no tempo e itens recolhidos.

## Design

### Estrutura Geral

Problem in Context:

Desde o início, optámos por utilizar padrões de design para organizar o código e facilitar a adição de novas funcionalidades.

A estrutura é baseada no padrão Model-View-Controller (MVC).

The Pattern:

Separámos os dados, a lógica e a interface em:

* Modelos: Representam elementos como o Player, Enemy e Maze.

* Controlos: Gerem lógica e eventos (ex.: PlayerController, EnemyController).

* Interface: Apresentam o estado atual do jogo e os menus na interface gráfica.

Implementação:

O controlo MazeController é um exemplo claro de integração MVC.

Ele combina os modelos (Maze, Player, Enemy) e a interface para atualizar e apresentar o estado atual do jogo com base nas interações do jogador.

Consequências:

* Conseguimos adicionar novos níveis e elementos facilmente.

* Mantivemos o código sempre organizado.

### Criação do Labirinto

Problem in Context:

Queríamos garantir que cada nível tivesse um layout único e ajustado à dificuldade.

Implementação:

Criamos a classe Maze para gerar e armazenar a estrutura do labirinto.

Esta classe utiliza métodos como isOccupied para verificar a ocupação de células por itens ou paredes.

Consequências:

* O sistema gerado permite jogar quantas vezes o utilizador quiser e ajusta-se bem ao aumento de dificuldade.

## Known-code Smells

Corrigimos todos os erros que iamos encontrando ao longo do tempo.

## Autoavaliação

Implementámos conceitos complexos como criação de labirintos e deteção de colisões, e aplicámos padrões de design que aumentaram a qualidade do nosso código.

Cada membro contribuiu com ideias e implementações que resultaram num produto final sólido.



