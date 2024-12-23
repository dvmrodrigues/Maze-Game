package controller.game;

import com.t13g03.labirinto.Game;
import com.t13g03.labirinto.controller.game.EnemyController;
import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.Position;
import com.t13g03.labirinto.model.game.Maze;
import com.t13g03.labirinto.model.game.elements.Enemy;
import com.t13g03.labirinto.model.game.elements.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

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

}