package com.t13g03.labirinto.viewer;

import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.game.Maze;
import com.t13g03.labirinto.model.game.elements.*;
import com.t13g03.labirinto.viewer.game.MazeViewer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.mockito.Mockito.*;

public class MazeViewerTest {

    private GUI gui;
    private Maze maze;

    @BeforeEach
    void setUp() {
        gui = mock(GUI.class);
        maze = mock(Maze.class);
    }

    @Test
    void testMazeViewerRender() throws IOException, IOException {
        Player player = mock(Player.class);
        Wall wall = mock(Wall.class);
        Gate gate = mock(Gate.class);
        Enemy enemy = mock(Enemy.class);
        Key key = mock(Key.class);
        Life life = mock(Life.class);
        Boost boost = mock(Boost.class);

        when(maze.getPlayer()).thenReturn(player);
        when(maze.getWalls()).thenReturn(List.of(wall));
        when(maze.getGate()).thenReturn(gate);
        when(maze.getEnemies()).thenReturn(List.of(enemy));
        when(maze.getKeys()).thenReturn(List.of(key));
        when(maze.getLives()).thenReturn(List.of(life));
        when(maze.getBoost()).thenReturn(List.of(boost));

        MazeViewer mazeViewer = new MazeViewer();

        mazeViewer.render(gui, maze);

        verify(gui).clear();
        verify(gui).refresh();

        verify(wall, times(1)).getCells();
        verify(gate, times(1)).getPosition();
        verify(gate, times(1)).isOpen();
        verify(enemy, times(1)).getPosition();
        verify(key, times(1)).getPosition();
        verify(life, times(1)).getPosition();
        verify(boost, times(1)).getPosition();
        verify(player, times(1)).getPosition();
        verify(player, times(1)).getLifeCounter();
    }
}


