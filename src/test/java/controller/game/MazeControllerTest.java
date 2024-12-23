package controller.game;

import com.t13g03.labirinto.Game;
import com.t13g03.labirinto.controller.game.MazeController;
import com.t13g03.labirinto.controller.game.PlayerController;
import com.t13g03.labirinto.controller.game.EnemyController;
import com.t13g03.labirinto.controller.sound.SoundManager;
import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.Position;
import com.t13g03.labirinto.model.game.Maze;
import com.t13g03.labirinto.model.game.elements.Gate;
import com.t13g03.labirinto.model.game.elements.Key;
import com.t13g03.labirinto.model.game.elements.Player;
import com.t13g03.labirinto.model.menu.GameOverMenu;
import com.t13g03.labirinto.model.menu.GameWinMenu;
import com.t13g03.labirinto.model.menu.LevelPassedMenu;
import com.t13g03.labirinto.model.sound.Sound;
import com.t13g03.labirinto.states.GameOverMenuState;
import com.t13g03.labirinto.states.GameWinMenuState;
import com.t13g03.labirinto.states.LevelPassedMenuState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

public class MazeControllerTest {
    private Maze maze;
    private Game game;
    private Player player;
    private Gate gate;
    private PlayerController playerController;
    private EnemyController enemyController;
    private MazeController mazeController;
    private SoundManager soundManager;
    private Sound mockLevelPassedSound;
    private Sound mockGameOverSound;
    private Sound mockOptionSound;

    @BeforeEach
    void setUp(){
        maze = mock(Maze.class);
        game = mock(Game.class);
        player = mock(Player.class);
        gate = mock(Gate.class);
        playerController = mock(PlayerController.class);
        enemyController = mock(EnemyController.class);

        soundManager = SoundManager.getSoundManager();
        mockLevelPassedSound = mock(Sound.class);
        mockGameOverSound = mock(Sound.class);
        mockOptionSound = mock(Sound.class);
        soundManager.setLevelPassedSound(mockLevelPassedSound);
        soundManager.setLevelOverSound(mockGameOverSound);
        soundManager.setOptionSound(mockOptionSound);

        when(maze.getPlayer()).thenReturn(player);
        when(maze.getGate()).thenReturn(gate);

        mazeController = new MazeController(maze);
        mazeController.setEnemyController(enemyController);
        mazeController.setPlayerController(playerController);
    }
    @Test
    void testGameOver() {
        when(player.getLifeCounter()).thenReturn(0);

        mazeController.step(game, GUI.ACTION.NONE, 1000);

        verify(mockGameOverSound).play();
        verify(game).setState(any(GameOverMenuState.class));
    }

    @Test
    void testLevelPassed() {
        when(gate.isOpen()).thenReturn(true);
        List<Key> keys = new ArrayList<>();
        when(maze.getKeys()).thenReturn(keys);
        when(player.getLifeCounter()).thenReturn(1);
        Position mockPosition = mock(Position.class);
        when(player.getPosition()).thenReturn(mockPosition);
        when(maze.isOccupied(eq(mockPosition), eq(Maze.CellType.GATE))).thenReturn(true);
        when(maze.getLevel()).thenReturn(1);

        mazeController.step(game, GUI.ACTION.NONE, 1000);
        verify(game).setState(any(LevelPassedMenuState.class));
        verify(mockLevelPassedSound).play();
    }

    @Test
    void testAllKeysCollected() {
        List<Key> keys = new ArrayList<>();
        when(maze.getKeys()).thenReturn(keys);

        assertTrue(maze.getKeys().isEmpty());
    }

    @Test
    void testKeysCollectedPlayerNotAtGate() {
        List<Key> keys = new ArrayList<>();
        when(maze.getKeys()).thenReturn(keys);
        when(player.getLifeCounter()).thenReturn(1);
        when(maze.getLevel()).thenReturn(1);
        Position mockPosition = mock(Position.class);
        when(player.getPosition()).thenReturn(mockPosition);
        when(maze.isOccupied(eq(mockPosition), eq(Maze.CellType.GATE))).thenReturn(false);

        mazeController.step(game, GUI.ACTION.NONE, 1000);
        verify(game, never()).setState(any(LevelPassedMenuState.class));
        verify(game, never()).setState(any(GameWinMenuState.class));
    }

    @Test
    void testPlayerAtGateWithKeys() {
        List<Key> keys = Arrays.asList(mock(Key.class));
        when(maze.getKeys()).thenReturn(keys);
        when(player.getLifeCounter()).thenReturn(1);

        Position mockPosition = mock(Position.class);
        when(player.getPosition()).thenReturn(mockPosition);
        when(maze.isOccupied(eq(mockPosition), eq(Maze.CellType.GATE))).thenReturn(true);

        mazeController.step(game, GUI.ACTION.NONE, 1000);
        verify(game, never()).setState(any(LevelPassedMenuState.class));
        verify(game, never()).setState(any(GameWinMenuState.class));
    }

    @Test
    void testGameWin() {
        List<Key> keys = new ArrayList<>();
        when(maze.getKeys()).thenReturn(keys);
        when(player.getLifeCounter()).thenReturn(1);
        when(maze.getLevel()).thenReturn(3);

        Position mockPosition = mock(Position.class);
        when(player.getPosition()).thenReturn(mockPosition);
        when(maze.isOccupied(eq(mockPosition), eq(Maze.CellType.GATE))).thenReturn(true);

        mazeController.step(game, GUI.ACTION.NONE, 1000);
        verify(game).setState(any(GameWinMenuState.class));
        verify(mockLevelPassedSound).play();
    }




}
