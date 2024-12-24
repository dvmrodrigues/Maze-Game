package com.t13g03.labirinto.controller.game;

import com.t13g03.labirinto.Game;
import com.t13g03.labirinto.controller.sound.SoundManager;
import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.Position;
import com.t13g03.labirinto.model.game.Maze;
import com.t13g03.labirinto.model.game.elements.Enemy;
import com.t13g03.labirinto.model.game.elements.Player;
import com.t13g03.labirinto.model.sound.Sound;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;

public class EnemyControllerTest {
    private Maze maze;
    private Player player;
    private Position playerPosition;
    private Enemy enemy;
    private Position enemyPosition;
    private EnemyController enemyController;
    private Game game;

    @BeforeEach
    void setUp() {
        maze = mock(Maze.class);
        game = mock(Game.class);
        player = mock(Player.class);
        playerPosition = mock(Position.class);
        when(player.getPosition()).thenReturn(playerPosition);
        when(maze.getPlayer()).thenReturn(player);
        enemy = mock(Enemy.class);
        enemyPosition = mock(Position.class);
        when(enemy.getPosition()).thenReturn(enemyPosition);

        enemyController = new EnemyController(maze);
    }
    @Test
    void testEnemyPatrolsWhenFarFromPlayer() {
        Position nextPosition = mock(Position.class);
        when(enemy.getDir()).thenReturn(0);
        doNothing().when(enemy).setDir(anyInt());
        when(enemyPosition.getNextPosition(anyInt())).thenReturn(nextPosition);
        when(maze.isOccupied(any(Position.class), eq(Maze.CellType.WALL))).thenReturn(false);
        when(maze.getEnemies()).thenReturn(List.of(enemy));
        when(enemyPosition.manhattanDistance(playerPosition)).thenReturn(200);

        enemyController.step(game, GUI.ACTION.NONE, 1000);
        verify(enemy).setPosition(nextPosition);
    }

    @Test
    void testEnemyPatrolsAvoidsWalls() {
        Position invalidNextPosition = mock(Position.class);
        Position validNextPosition = mock(Position.class);
        when(enemy.getDir()).thenReturn(0);
        doNothing().when(enemy).setDir(anyInt());
        when(enemyPosition.getNextPosition(anyInt())).thenReturn(invalidNextPosition).thenReturn(validNextPosition);
        when(maze.isOccupied(invalidNextPosition, Maze.CellType.WALL)).thenReturn(true);
        when(maze.isOccupied(validNextPosition, Maze.CellType.WALL)).thenReturn(false);
        when(maze.getEnemies()).thenReturn(List.of(enemy));
        when(enemyPosition.manhattanDistance(playerPosition)).thenReturn(200);

        enemyController.step(game, GUI.ACTION.NONE, 1000);
        verify(enemy, never()).setPosition(invalidNextPosition);
        verify(enemy).setPosition(validNextPosition);
    }

    @Test
    void testEnemyChasesPlayer() {
        Position closerToPlayer = mock(Position.class);
        Enemy enemy = mock(Enemy.class);
        when(enemy.getPosition()).thenReturn(enemyPosition);
        when(maze.getPlayer()).thenReturn(player);
        when(player.getPosition()).thenReturn(playerPosition);
        when(enemyPosition.getUp()).thenReturn(closerToPlayer);
        when(maze.isOccupied(closerToPlayer, Maze.CellType.WALL)).thenReturn(false);
        when(enemyPosition.manhattanDistance(playerPosition)).thenReturn(100);
        when(maze.getEnemies()).thenReturn(List.of(enemy));

        enemyController.step(game, GUI.ACTION.NONE, 1000);
        verify(enemy).setPosition(closerToPlayer);
    }

    @Test
    void testEnemyChoosesBestMove() {
        Position move1 = mock(Position.class);
        Position move2 = mock(Position.class);
        when(enemyPosition.manhattanDistance(playerPosition)).thenReturn(100);
        when(move1.manhattanDistance(playerPosition)).thenReturn(50);
        when(move2.manhattanDistance(playerPosition)).thenReturn(100);
        when(maze.isOccupied(any(Position.class), eq(Maze.CellType.WALL))).thenReturn(false);
        List<Position> possibleMoves = List.of(move1, move2);

        Position bestMove = enemyController.getBestMove(enemy, possibleMoves);
        assertEquals(move1, bestMove);
    }

    @Test
    void testCollisionWithPlayer() {
        Position enemyPosition = new Position(5, 5);
        Position playerPosition = new Position(5, 10);
        when(enemy.getPosition()).thenReturn(enemyPosition);
        when(player.getPosition()).thenReturn(playerPosition);
        when(maze.getEnemies()).thenReturn(List.of(enemy));
        when(maze.getPlayer()).thenReturn(player);
        SoundManager soundManager = SoundManager.getSoundManager();
        Sound mockPlayerHit = mock(Sound.class);
        soundManager.setPlayerHit(mockPlayerHit);

        enemyController.step(game, GUI.ACTION.NONE, 1000);
        verify(player).decreaseLifeCounter();
        verify(mockPlayerHit).play();
    }

    @Test
    void noDirection(){
        Position currentPosition = new Position(5, 5);
        when(enemy.getPosition()).thenReturn(currentPosition);
        when(enemy.getDir()).thenReturn(0);
        when(maze.isOccupied(eq(currentPosition.getUp()), eq(Maze.CellType.WALL))).thenReturn(true);
        when(maze.isOccupied(eq(currentPosition.getDown()), eq(Maze.CellType.WALL))).thenReturn(true);
        when(maze.isOccupied(eq(currentPosition.getLeft()), eq(Maze.CellType.WALL))).thenReturn(true);
        when(maze.isOccupied(eq(currentPosition.getRight()), eq(Maze.CellType.WALL))).thenReturn(true);
        when(maze.getEnemies()).thenReturn(List.of(enemy));

        enemyController.step(game, GUI.ACTION.NONE, 500);
        verify(enemy, never()).setDir(anyInt());
    }

    @Test
    void testCondition(){
        List<Enemy> enemies = List.of(enemy);
        when(maze.getEnemies()).thenReturn(enemies);
        when(enemy.getSpeed()).thenReturn(100);

        enemyController.step(game, GUI.ACTION.NONE, 50);
        verify(enemy, never()).getPosition();
    }

    @Test
    void testNegativeCondition(){
        List<Enemy> enemies = List.of(enemy);
        when(maze.getEnemies()).thenReturn(enemies);
        when(enemy.getSpeed()).thenReturn(-1);
        enemyController.step(game, GUI.ACTION.NONE, 50);
    }

    @Test
    void testEnemyPatrolsAvoidsGates() {
        Position invalidNextPosition = mock(Position.class);
        Position validNextPosition = mock(Position.class);
        when(enemy.getDir()).thenReturn(0);
        doNothing().when(enemy).setDir(anyInt());
        when(enemyPosition.getNextPosition(anyInt())).thenReturn(invalidNextPosition).thenReturn(validNextPosition);
        when(maze.isOccupied(invalidNextPosition, Maze.CellType.WALL)).thenReturn(false);
        when(maze.isOccupied(invalidNextPosition, Maze.CellType.GATE)).thenReturn(true);
        when(maze.isOccupied(validNextPosition, Maze.CellType.WALL)).thenReturn(false);
        when(maze.isOccupied(validNextPosition, Maze.CellType.GATE)).thenReturn(false);
        when(maze.getEnemies()).thenReturn(List.of(enemy));
        when(enemyPosition.manhattanDistance(playerPosition)).thenReturn(200);

        enemyController.step(game, GUI.ACTION.NONE, 1000);
        verify(enemy, never()).setPosition(invalidNextPosition);
        verify(enemy).setPosition(validNextPosition);
    }

    @Test
    void testEnemyChaseAvoidsGates() {
        Position gatePosition = mock(Position.class);
        Position validPosition = mock(Position.class);
        when(enemyPosition.getUp()).thenReturn(gatePosition);
        when(enemyPosition.getDown()).thenReturn(validPosition);
        when(maze.isOccupied(gatePosition, Maze.CellType.GATE)).thenReturn(true);
        when(maze.isOccupied(validPosition, Maze.CellType.GATE)).thenReturn(false);
        when(maze.isOccupied(any(Position.class), eq(Maze.CellType.WALL))).thenReturn(false);
        when(enemyPosition.manhattanDistance(playerPosition)).thenReturn(100);
        when(gatePosition.manhattanDistance(playerPosition)).thenReturn(50);
        when(validPosition.manhattanDistance(playerPosition)).thenReturn(30);
        when(maze.getEnemies()).thenReturn(List.of(enemy));

        enemyController.step(game, GUI.ACTION.NONE, 1000);
        verify(enemy, never()).setPosition(gatePosition);
        verify(enemy).setPosition(validPosition);
    }

    @Test
    void testBestMoveAvoidsGates() {
        Position gatePosition = mock(Position.class);
        Position validPosition = mock(Position.class);
        when(gatePosition.manhattanDistance(playerPosition)).thenReturn(30);
        when(validPosition.manhattanDistance(playerPosition)).thenReturn(20);
        when(maze.isOccupied(gatePosition, Maze.CellType.GATE)).thenReturn(true);
        when(maze.isOccupied(validPosition, Maze.CellType.GATE)).thenReturn(false);
        when(maze.isOccupied(any(Position.class), eq(Maze.CellType.WALL))).thenReturn(false);
        List<Position> possibleMoves = List.of(gatePosition, validPosition);

        Position bestMove = enemyController.getBestMove(enemy, possibleMoves);
        assertEquals(validPosition, bestMove);
    }
}