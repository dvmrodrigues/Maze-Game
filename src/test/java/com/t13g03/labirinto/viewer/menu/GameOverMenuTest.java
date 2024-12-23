package com.t13g03.labirinto.viewer.menu;

import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.menu.GameOverMenu;
import com.t13g03.labirinto.viewer.menu.GameOverMenuViewer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.mockito.Mockito.*;

public class GameOverMenuTest {
    private GUI gui;
    private GameOverMenu gameOverMenu;
    private GameOverMenuViewer gameOverMenuViewer;

    @BeforeEach
    void setUp() {
        gui = mock(GUI.class);
        gameOverMenu = mock(GameOverMenu.class);
        gameOverMenuViewer = new GameOverMenuViewer(gameOverMenu);
    }

    @Test
    void renderMenu() throws IOException {
        when(gameOverMenu.isSelectedStartAgain()).thenReturn(true);
        when(gameOverMenu.isSelectedExit()).thenReturn(false);

        gameOverMenuViewer.render(gui, gameOverMenu);
        verify(gui).clear();
        verify(gui).drawGameOver(any());
        verify(gui).drawStartAgain(any(), eq(true));
        verify(gui).drawExit(any(), eq(false));
        verify(gui).refresh();
    }
}
