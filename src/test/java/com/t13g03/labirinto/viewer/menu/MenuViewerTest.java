package com.t13g03.labirinto.viewer.menu;

import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.menu.Menu;
import com.t13g03.labirinto.viewer.menu.MenuViewer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.mockito.Mockito.*;

public class MenuViewerTest {
    private GUI gui;
    private Menu menu;
    private MenuViewer menuViewer;

    @BeforeEach
    void setUp() {
        gui = mock(GUI.class);
        menu = mock(Menu.class);
        menuViewer = new MenuViewer(menu);
    }

    @Test
    void renderMenu() throws IOException {
        when(menu.isShowingInstructions()).thenReturn(false);
        when(menu.isSelectedStart()).thenReturn(true);
        when(menu.isSelectedInstructions()).thenReturn(false);
        when(menu.isSelectedExit()).thenReturn(false);

        menuViewer.render(gui, menu);

        verify(gui).clear();
        verify(gui).drawLogo(any());
        verify(gui).drawStart(any(), eq(true));
        verify(gui).drawInstructions(any(), eq(false));
        verify(gui).drawExit(any(), eq(false));
        verify(gui).refresh();
    }

    @Test
    void renderInstructions() throws IOException {
        when(menu.isShowingInstructions()).thenReturn(true);

        menuViewer.render(gui, menu);
        verify(gui).clear();
        verify(gui).drawHowToPlay(any());
        verify(gui).refresh();
    }

}
