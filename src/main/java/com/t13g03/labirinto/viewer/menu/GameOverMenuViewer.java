package com.t13g03.labirinto.viewer.menu;

import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.Position;
import com.t13g03.labirinto.model.menu.GameOverMenu;
import com.t13g03.labirinto.viewer.Viewer;

import java.io.IOException;

public class GameOverMenuViewer extends Viewer<GameOverMenu> {
    private final GameOverMenu gameOverMenu;
    public GameOverMenuViewer(GameOverMenu gameOverMenu) {
        this.gameOverMenu = gameOverMenu;
    }
    @Override
    public void render(GUI gui, GameOverMenu gameOverMenu) throws IOException {
        gui.clear();
        gui.drawGameOver(new Position(30, 40));
        gui.drawStartAgain(new Position(75, 180), gameOverMenu.isSelectedStartAgain());
        gui.drawExit(new Position(123, 215), gameOverMenu.isSelectedExit());
        gui.refresh();
    }
}
