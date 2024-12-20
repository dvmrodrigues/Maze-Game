package com.t13g03.labirinto.viewer.menu;

import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.Position;
import com.t13g03.labirinto.model.menu.GameOverMenu;
import com.t13g03.labirinto.model.menu.GameWinMenu;
import com.t13g03.labirinto.viewer.Viewer;

import java.io.IOException;

public class GameWinMenuViewer extends Viewer<GameWinMenu> {
    private final GameWinMenu gameWinMenu;
    public GameWinMenuViewer(GameWinMenu gameWinMenu) {
        this.gameWinMenu = gameWinMenu;
    }

    @Override
    public void render(GUI gui, GameWinMenu gameWinMenu) throws IOException {
        gui.clear();
        gui.drawYouWin(new Position(55, 40));
        gui.drawReturnToMenu(new Position(56, 215));
        gui.refresh();
    }
}