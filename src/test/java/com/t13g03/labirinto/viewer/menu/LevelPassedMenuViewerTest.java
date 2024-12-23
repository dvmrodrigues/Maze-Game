package com.t13g03.labirinto.viewer.menu;

import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.menu.LevelPassedMenu;
import com.t13g03.labirinto.viewer.menu.LevelPassedMenuViewer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.mockito.Mockito.*;

public class LevelPassedMenuViewerTest {
    private GUI gui;
    private LevelPassedMenu levelPassedMenu;
    private LevelPassedMenuViewer levelPassedMenuViewer;

    @BeforeEach
    public void setUp() {
        gui = mock(GUI.class);
        levelPassedMenu = mock(LevelPassedMenu.class);
        levelPassedMenuViewer = new LevelPassedMenuViewer(levelPassedMenu);
    }

    @Test
    void testRenderLevelPassedMenu() throws IOException {
        when(levelPassedMenu.isSelectedContinue()).thenReturn(true);
        when(levelPassedMenu.isSelectedExit()).thenReturn(false);

        levelPassedMenuViewer.render(gui, levelPassedMenu);

        verify(gui).clear();
        verify(gui).drawLevelPassed(any());
        verify(gui).drawContinue(any(), eq(true));
        verify(gui).drawExit(any(), eq(false));
        verify(gui).refresh();
    }
}
