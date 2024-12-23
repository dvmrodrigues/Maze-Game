package com.t13g03.labirinto.model.game.maze;

import com.t13g03.labirinto.model.Cell;
import com.t13g03.labirinto.model.Position;
import com.t13g03.labirinto.model.game.GridManager;
import com.t13g03.labirinto.model.game.Maze;
import com.t13g03.labirinto.model.game.MazeLoader;
import com.t13g03.labirinto.model.game.elements.Gate;
import com.t13g03.labirinto.model.game.elements.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class MazeTest {
    private Maze maze;
    private MazeLoader mazeLoader;
    private GridManager gridManager;

    @BeforeEach
    public void setUp() {
        mazeLoader = mock(MazeLoader.class);
        gridManager = mock(GridManager.class);

        when(mazeLoader.createPlayer()).thenReturn(new Player(0, 0));
        when(mazeLoader.createGate()).thenReturn(new Gate(0, 0));
        when(mazeLoader.createBoost()).thenReturn(new ArrayList<>());
        when(mazeLoader.createEnemies(anyInt())).thenReturn(new ArrayList<>());
        when(mazeLoader.createKeys(anyInt())).thenReturn(new ArrayList<>());
        when(mazeLoader.createLives(anyInt())).thenReturn(new ArrayList<>());
        when(mazeLoader.createWalls()).thenReturn(new ArrayList<>());
        when(gridManager.getGrid()).thenReturn(new Cell[31][31]);
        maze = new Maze(310, 310, 1);
    }

    @Test
    void testInitialization() {
        assertNotNull(maze.getPlayer());
        assertNotNull(maze.getGate());
        assertNotNull(maze.getBoost());
        assertNotNull(maze.getEnemies());
        assertNotNull(maze.getKeys());
        assertNotNull(maze.getLives());
        assertNotNull(maze.getWalls());
    }

    @Test
    void testIsOccupied() {
        assertFalse(maze.isOccupied(maze.getPlayer().getPosition(), Maze.CellType.WALL));
        assertFalse(maze.isOccupied(maze.getPlayer().getPosition(), Maze.CellType.ENEMY));
        assertFalse(maze.isOccupied(maze.getPlayer().getPosition(), Maze.CellType.GATE));
    }

    @Test
    void testGetLevel(){
        assertEquals(1, maze.getLevel());
    }
}