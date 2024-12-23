package com.t13g03.labirinto.viewer.menu;

import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.menu.GameWinMenu;
import com.t13g03.labirinto.viewer.menu.GameWinMenuViewer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;


public class GameWinMenuViewerTest {
    private GUI gui;
    private GameWinMenu gameWinMenu;
    private GameWinMenuViewer gameWinMenuViewer;

    @BeforeEach
    void setUp() {
        gui = mock(GUI.class);
        gameWinMenu = mock(GameWinMenu.class);
        gameWinMenuViewer = new GameWinMenuViewer(gameWinMenu);
    }

    @Test
    void showGameWinMenu() throws IOException {
        gameWinMenuViewer.render(gui, gameWinMenu);
        verify(gui).clear();
        verify(gui).drawYouWin(any());
        verify(gui).drawReturnToMenu(any());
        verify(gui).refresh();
    }

}
