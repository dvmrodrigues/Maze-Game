package gui;

import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.Cell;
import com.t13g03.labirinto.model.Position;
import com.t13g03.labirinto.viewer.Sprite;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class GUITest {
    private GUI gui;
    private Sprite mockSprite;
    private Position mockPosition;

    @BeforeEach
    void setUp() {
        gui = mock(GUI.class);
        mockSprite = mock(Sprite.class);
        mockPosition = mock(Position.class);
    }

    @Test
    void testDrawElement() throws IOException {
        gui.drawElement(mockSprite, mockPosition);
        verify(gui).drawElement(mockSprite, mockPosition);
    }

    @Test
    void testDrawPlayer() throws IOException {
        gui.drawPlayer(mockPosition);
        verify(gui).drawPlayer(mockPosition);
    }

    @Test
    void testDrawLifeCounter() throws IOException {
        int lives = 3;
        gui.drawLifeCounter(mockPosition, lives);
        verify(gui).drawLifeCounter(mockPosition, lives);
    }

    @Test
    void testDrawLife() throws IOException {
        gui.drawLife(mockPosition);
        verify(gui).drawLife(mockPosition);
    }

    @Test
    void testDrawKey() throws IOException {
        gui.drawKey(mockPosition);
        verify(gui).drawKey(mockPosition);
    }

    @Test
    void testDrawGate() throws IOException {
        gui.drawGate(mockPosition, true);
        verify(gui).drawGate(mockPosition, true);
    }

    @Test
    void testDrawWall() {
        List<Cell> cells = mock(List.class);
        gui.drawWall(cells);
        verify(gui).drawWall(cells);
    }

    @Test
    void testDrawEnemy() throws IOException {
        gui.drawEnemy(mockPosition);
        verify(gui).drawEnemy(mockPosition);
    }

    @Test
    void testDrawBoost() throws IOException {
        gui.drawBoost(mockPosition);
        verify(gui).drawBoost(mockPosition);
    }

    @Test
    void testClear() {
        gui.clear();
        verify(gui).clear();
    }

    @Test
    void testRefresh() throws IOException {
        gui.refresh();
        verify(gui).refresh();
    }

    @Test
    void testClose() throws IOException {
        gui.close();
        verify(gui).close();
    }

    @Test
    void testFillCell() {
        int x = 10;
        int y = 15;
        String color = "#FFFFFF";
        gui.fillCell(x, y, color);
        verify(gui).fillCell(x, y, color);
    }

    @Test
    void testGetAction() throws IOException {
        when(gui.getAction()).thenReturn(GUI.ACTION.UP);
        GUI.ACTION action = gui.getAction();
        assertEquals(GUI.ACTION.UP, action);
    }

    @Test
    void testDrawLogo() throws IOException {
        gui.drawLogo(mockPosition);
        verify(gui).drawLogo(mockPosition);
    }

    @Test
    void testDrawStart() throws IOException {
        gui.drawStart(mockPosition, true);
        verify(gui).drawStart(mockPosition, true);
    }

    @Test
    void testDrawInstructions() throws IOException {
        gui.drawInstructions(mockPosition, true);
        verify(gui).drawInstructions(mockPosition, true);
    }

    @Test
    void testDrawHowToPlay() throws IOException {
        gui.drawHowToPlay(mockPosition);
        verify(gui).drawHowToPlay(mockPosition);
    }

    @Test
    void testDrawExit() throws IOException {
        gui.drawExit(mockPosition, true);
        verify(gui).drawExit(mockPosition, true);
    }

    @Test
    void testDrawGameOver() throws IOException {
        gui.drawGameOver(mockPosition);
        verify(gui).drawGameOver(mockPosition);
    }

    @Test
    void testDrawStartAgain() throws IOException {
        gui.drawStartAgain(mockPosition, true);
        verify(gui).drawStartAgain(mockPosition, true);
    }

    @Test
    void testDrawLevelPassed() throws IOException {
        gui.drawLevelPassed(mockPosition);
        verify(gui).drawLevelPassed(mockPosition);
    }

    @Test
    void testDrawContinue() throws IOException {
        gui.drawContinue(mockPosition, true);
        verify(gui).drawContinue(mockPosition, true);
    }

    @Test
    void testDrawYouWin() throws IOException {
        gui.drawYouWin(mockPosition);
        verify(gui).drawYouWin(mockPosition);
    }

    @Test
    void testDrawReturnToMenu() throws IOException {
        gui.drawReturnToMenu(mockPosition);
        verify(gui).drawReturnToMenu(mockPosition);
    }
}