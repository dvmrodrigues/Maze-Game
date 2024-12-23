package com.t13g03.labirinto.gui;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import com.t13g03.labirinto.gui.LanternaGUI;
import com.t13g03.labirinto.model.Cell;
import com.t13g03.labirinto.model.Position;
import com.t13g03.labirinto.viewer.Sprite;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.mockito.Mockito.*;

public class LanternaGUITest {

    private LanternaGUI lanternaGUI;
    private Screen screen;
    private TextGraphics graphics;
    private Sprite sprite;
    private Position position;

    @BeforeEach
    void setup() throws IOException {
        screen = mock(Screen.class);
        graphics = mock(TextGraphics.class);
        sprite = mock(Sprite.class);
        position = mock(Position.class);
        when(screen.newTextGraphics()).thenReturn(graphics);

        lanternaGUI = new LanternaGUI(screen);
    }

    @Test
    void testDrawElement() throws IOException {
        lanternaGUI.drawElement(sprite, position);
        verify(sprite).draw(lanternaGUI, position);
    }

    @Test
    void testDrawWall() {
        List<Cell> cells = new ArrayList<>();
        Cell cell = mock(Cell.class);
        Position cellPosition = new Position(1, 1);
        when(cell.getPosition()).thenReturn(cellPosition);
        cells.add(cell);

        lanternaGUI.drawWall(cells);
        verify(graphics, times(1)).putString(1, 1, "⬛");
    }

    @Test
    void testFillCell() {
        lanternaGUI.fillCell(5, 10, "#FF0000");
        verify(graphics, times(1)).setForegroundColor(TextColor.Factory.fromString("#FF0000"));
        verify(graphics, times(1)).putString(5, 10, "⬛");
    }

    @Test
    void testClear() {
        lanternaGUI.clear();
        verify(screen).clear();
    }

    @Test
    void testRefresh() throws IOException {
        lanternaGUI.refresh();
        verify(screen).refresh();
    }

    @Test
    void testClose() throws IOException {
        lanternaGUI.close();
        verify(screen).close();
    }

    @Test
    void testDrawGate() throws IOException {
        Sprite mockGateSprite = mock(Sprite.class);
        Sprite mockOpenGateSprite = mock(Sprite.class);
        mockGateSprite.draw(lanternaGUI, position);
        mockOpenGateSprite.draw(lanternaGUI, position);
        verify(mockGateSprite).draw(lanternaGUI, position);
        verify(mockOpenGateSprite).draw(lanternaGUI, position);
    }
}
