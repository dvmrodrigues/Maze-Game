# Maze Game
Unidade Curricular: Laboratório de Desenho e Teste de Software (LEIC014)

Ano Letivo: 2024/2025

Professor da Componente Prática: José Carlos Medeiros de Campos

Turma: 2LEIC13

Grupo: 3

Projeto desenvolvido por:

* David Rodrigues up202303572@fe.up.pt

* Tomás Sousa up202303524@fe.up.pt

* Gustavo Oliveira up202205770@fe.up.pt

## Introdução
Este relatório descreve o projeto de um jogo desenvolvido em Java no âmbito da disciplina de Laboratório de Desenho e Teste de Software.

O objetivo principal do jogo é desafiar o jogador a superar três níveis distintos, recolhendo chaves para abrir portas enquanto escapa de inimigos e mantém a sua vida.

O jogo utiliza um sistema de geração automática de labirintos e implementa mecânicas que incentivam a exploração e a estratégia.

Com o propósito de concretizar o projeto, o grupo procedeu à distribuição das tarefas solicitadas entre os membros.

## Regras do Jogo
1. Objetivo

   O objetivo do jogo é completar os três níveis, recolhendo as chaves necessárias para abrir a porta e avançar para o próximo nível. 

   O jogador deve evitar ser apanhado pelos inimigos e manter a sua barra de vida em cada nível.

2. Estrutura do Jogo
    1. Níveis
        * O jogo é dividido em três níveis: nível 1, nível 2 e nível 3.
        * Cada nível é gerado automaticamente com um novo labirinto, garantindo que a experiência seja única em cada tentativa.
        * Os níveis terão temas diferentes.

    2. Labirinto
        * O labirinto contém paredes, caminhos, itens (chaves e comida), inimigos e a porta de saída.
        * A posição inicial dos inimigos e dos itens é gerada aleatoriamente.
3. Mecânicas
    1. Movimento
        * O jogador movimenta-se através das setas do teclado.
        * Apenas caminhos abertos são acessíveis; o jogador não pode atravessar paredes.
    2. Chaves e portas
        * Cada nível contém um certo número de chaves.
        * Quando o jogador recolhe todas as chaves, a porta de saída é desbloqueada.
        * Ao alcançar a porta desbloqueada, o jogador avança para o nível seguinte.
    3. Inimigos
        * Os inimigos movem-se aleatoriamente ou podem seguir o jogador dependendo do nível de dificuldade:
            1. Nível 1: Movimento aleatório;
            2. Nível 2: Movimento semiestratégico (seguem o jogador intermitentemente);
            3. Nível 3: Movimento estratégico (seguem o jogador de forma eficiente).
        * Se um inimigo apanhar o jogador, o jogo reinicia no nível onde se encontra.
    4. Vida e itens de cura
        * A vida do jogador diminui gradualmente enquanto ele explora o labirinto.
        * Itens de cura estão espalhadas pelo labirinto.
        * Quando o jogador apanha um item de cura, a barra de vida é restaurada parcialmente.
        * Se a barra de vida chegar a zero, o jogo reinicia no nível onde se encontra.
    5. Tentativas

        * O jogador começa com 3 tentativas disponíveis ao iniciar o jogo.
       * Caso o jogador seja apanhado por um inimigo, ele perde uma tentativa e reinicia o nível atual.
       * Se o jogador perder todas as tentativas, ele é considerado derrotado e é redirecionado para o menu inicial.
       * Sempre que o jogador sobe de nível (ao abrir a porta e avançar), ele ganha uma tentativa adicional, que será somada às tentativas restantes.
    6. Fim do jogo

        * O jogo termina se o jogador completar os três níveis com sucesso.
4. Design Patterns

   Nós seguimos o padrão arquitetural MVC e utilizamos design patterns como, factory method(por exemplo, o método mazeGenerator), composite(os elementos são considerados componentes do labirinto), entre outros.

5. Mockups
![Screenshot](screenshots/MOCKUPMENUINICIAL.png)
![Screenshot](screenshots/MOCKUPNIVEL1.png)

6. UML
![Screenshot](screenshots/UML_Maze_Game.png)