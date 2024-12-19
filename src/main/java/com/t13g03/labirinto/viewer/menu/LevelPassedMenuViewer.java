package com.t13g03.labirinto.viewer.menu;

import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.Position;
import com.t13g03.labirinto.model.menu.LevelPassedMenu;
import com.t13g03.labirinto.viewer.Viewer;

import java.io.IOException;

public class LevelPassedMenuViewer extends Viewer<LevelPassedMenu> {
    private final LevelPassedMenu levelPassedMenu;
    public LevelPassedMenuViewer(LevelPassedMenu levelPassedMenu) {
        this.levelPassedMenu = levelPassedMenu;
    }
    @Override
    public void render(GUI gui, LevelPassedMenu levelPassedMenu) throws IOException {
        gui.clear();
        gui.drawLevelPassed(new Position(30, 40));
        gui.drawContinue(new Position(75, 180), levelPassedMenu.isSelectedContinue());
        gui.drawExit(new Position(123, 215), levelPassedMenu.isSelectedExit());
        gui.refresh();
    }
}