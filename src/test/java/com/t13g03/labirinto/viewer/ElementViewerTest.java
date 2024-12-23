package com.t13g03.labirinto.viewer;


import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.Cell;
import com.t13g03.labirinto.model.Position;
import com.t13g03.labirinto.model.game.elements.*;
import com.t13g03.labirinto.viewer.Sprite;
import com.t13g03.labirinto.viewer.game.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.mockito.Mockito.*;

class ElementViewerTest {

    private GUI gui;

    @BeforeEach
    void setUp() {
        gui = mock(GUI.class);
    }

    @Test
    void testSpriteDraw() throws IOException {
        Position position = new Position(0, 0);
        Sprite sprite = new Sprite("src/test/resources/enemy_icon.png");

        sprite.draw(gui, position);

        // Verify GUI interactions for a small sample
        verify(gui, atLeastOnce()).fillCell(anyInt(), anyInt(), anyString());
    }

    @Test
    void testBoostViewer() throws IOException {
        Position position = new Position(5, 5);
        Boost boost = mock(Boost.class);
        when(boost.getPosition()).thenReturn(position);

        BoostViewer boostViewer = new BoostViewer();
        boostViewer.draw(boost, gui);

        verify(gui).drawBoost(position);
    }

    @Test
    void testEnemyViewer() throws IOException {
        Position position = new Position(2, 2);
        Enemy enemy = mock(Enemy.class);
        when(enemy.getPosition()).thenReturn(position);

        EnemyViewer enemyViewer = new EnemyViewer();
        enemyViewer.draw(enemy, gui);

        verify(gui).drawEnemy(position);
    }

    @Test
    void testGateViewer() throws IOException {
        Position position = new Position(3, 3);
        Gate gate = mock(Gate.class);
        when(gate.getPosition()).thenReturn(position);
        when(gate.isOpen()).thenReturn(true);

        GateViewer gateViewer = new GateViewer();
        gateViewer.draw(gate, gui);

        verify(gui).drawGate(position, true);
    }

    @Test
    void testKeyViewer() throws IOException {
        Position position = new Position(10, 10);
        Key key = mock(Key.class);
        when(key.getPosition()).thenReturn(position);

        KeyViewer keyViewer = new KeyViewer();
        keyViewer.draw(key, gui);

        verify(gui).drawKey(position);
    }

    @Test
    void testLifeViewer() throws IOException {
        Position position = new Position(15, 15);
        Life life = mock(Life.class);
        when(life.getPosition()).thenReturn(position);

        LifeViewer lifeViewer = new LifeViewer();
        lifeViewer.draw(life, gui);

        verify(gui).drawLife(position);
    }

    @Test
    void testPlayerViewer() throws IOException {
        Position position = new Position(20, 20);
        Player player = mock(Player.class);
        when(player.getPosition()).thenReturn(position);
        when(player.getLifeCounter()).thenReturn(3);

        PlayerViewer playerViewer = new PlayerViewer();
        playerViewer.draw(player, gui);

        verify(gui).drawPlayer(position);
        verify(gui).drawLifeCounter(new Position(30, 315), 3);
    }


    @Test
    void testWallViewer() throws IOException {
        List<Cell> cells = List.of(new Cell(new Position(1,1)), new Cell(new Position(1, 2)));
        Wall wall = mock(Wall.class);
        when(wall.getCells()).thenReturn(cells);

        WallViewer wallViewer = new WallViewer();
        wallViewer.draw(wall, gui);

        verify(gui).drawWall(cells);
    }


}

