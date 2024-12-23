package com.t13g03.labirinto.model.game.maze;

import com.t13g03.labirinto.model.Cell;
import com.t13g03.labirinto.model.game.GridManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class GridManagerTest {
    private GridManager gridManager;

    @BeforeEach
    void setUp() {
        gridManager = new GridManager(310, 310);
    }

    @Test
    void testGridInitialization() {
        assertNotNull(gridManager.getGrid());
        assertEquals(310 / Cell.CELL_SIZE, gridManager.getGrid().length);
    }

    @Test
    void testSetOccupied() {
        gridManager.setOccupied(1, 1);
        assertTrue(gridManager.isOccupied(1, 1));
    }

    @Test
    void testIsWall() {
        gridManager.readGridFromFile(1);
        assertTrue(gridManager.isWall(0, 0));
    }

    @Test
    void invalidLevel(){
        assertThrows(RuntimeException.class, () -> gridManager.readGridFromFile(4));
    }

}
