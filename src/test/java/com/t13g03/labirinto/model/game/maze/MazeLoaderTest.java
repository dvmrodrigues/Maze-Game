package com.t13g03.labirinto.model.game.maze;


import com.t13g03.labirinto.model.Cell;
import com.t13g03.labirinto.model.Position;
import com.t13g03.labirinto.model.game.GridManager;
import com.t13g03.labirinto.model.game.MazeLoader;
import com.t13g03.labirinto.model.game.elements.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MazeLoaderTest {
    private GridManager gridManager;
    private MazeLoader mazeLoader;

    @BeforeEach
    void setUp() {
        gridManager = mock(GridManager.class);
        mazeLoader = new MazeLoader(gridManager);
    }

    @Test
    void testCreatePlayer() {
        when(gridManager.getGrid()).thenReturn(new Cell[10][10]);
        Player player = mazeLoader.createPlayer();

        assertNotNull(player);
        assertEquals(Cell.CELL_SIZE, player.getPosition().getPosX());
        assertEquals(Cell.CELL_SIZE, player.getPosition().getPosY());
        verify(gridManager).setOccupied(1, 1);
    }

    @Test
    void testCreateBoost() {
        Cell[][] mockGrid = new Cell[10][10];
        when(gridManager.getGrid()).thenReturn(mockGrid);
        when(gridManager.isWall(anyInt(), anyInt())).thenReturn(false);
        when(gridManager.isOccupied(anyInt(), anyInt())).thenReturn(false);

        List<Boost> boosts = mazeLoader.createBoost();

        assertNotNull(boosts);
        assertEquals(1, boosts.size());
        verify(gridManager, atLeastOnce()).setOccupied(anyInt(), anyInt());
    }

    @Test
    void testCreateGate() {
        Gate gate = mazeLoader.createGate();

        assertNotNull(gate);
        assertEquals(Cell.CELL_SIZE * 15, gate.getPosition().getPosX());
        assertEquals(Cell.CELL_SIZE * 30, gate.getPosition().getPosY());
        verify(gridManager).setOccupied(15, 30);
    }

    @Test
    void testCreateEnemies() {
        Cell[][] mockGrid = new Cell[10][10];
        when(gridManager.getGrid()).thenReturn(mockGrid);
        when(gridManager.isWall(anyInt(), anyInt())).thenReturn(false);
        when(gridManager.isOccupied(anyInt(), anyInt())).thenReturn(false);

        List<Enemy> enemies = mazeLoader.createEnemies(3);

        assertNotNull(enemies);
        assertEquals(3, enemies.size());
        verify(gridManager, atLeast(3)).setOccupied(anyInt(), anyInt());
    }

    @Test
    void testCreateLives() {
        Cell[][] mockGrid = new Cell[10][10];
        when(gridManager.getGrid()).thenReturn(mockGrid);
        when(gridManager.isWall(anyInt(), anyInt())).thenReturn(false);
        when(gridManager.isOccupied(anyInt(), anyInt())).thenReturn(false);

        List<Life> lives = mazeLoader.createLives(2);

        assertNotNull(lives);
        assertEquals(2, lives.size());
        verify(gridManager, atLeast(2)).setOccupied(anyInt(), anyInt());
    }

    @Test
    void testCreateKeys() {
        Cell[][] mockGrid = new Cell[10][10];
        when(gridManager.getGrid()).thenReturn(mockGrid);
        when(gridManager.isWall(anyInt(), anyInt())).thenReturn(false);
        when(gridManager.isOccupied(anyInt(), anyInt())).thenReturn(false);

        List<Key> keys = mazeLoader.createKeys(2);

        assertNotNull(keys);
        assertEquals(2, keys.size());
        verify(gridManager, atLeast(2)).setOccupied(anyInt(), anyInt());
    }

    @Test
    void testCreateWalls() {
        Cell[][] mockGrid = new Cell[2][2];
        mockGrid[0][0] = new Cell(new Position(0, 0));
        mockGrid[0][0].setWall(true);
        mockGrid[0][1] = new Cell(new Position(1, 0));
        mockGrid[1][0] = new Cell(new Position(0, 1));
        mockGrid[1][1] = new Cell(new Position(1, 1));
        when(gridManager.getGrid()).thenReturn(mockGrid);

        List<Wall> walls = mazeLoader.createWalls();

        assertNotNull(walls);
        assertEquals(1, walls.size());
        assertEquals(new Position(0, 0), walls.get(0).getPosition());
    }
}
