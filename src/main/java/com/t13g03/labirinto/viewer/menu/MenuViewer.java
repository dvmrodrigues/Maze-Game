package com.t13g03.labirinto.viewer.menu;

import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.menu.Menu;
import com.t13g03.labirinto.model.Position;
import com.t13g03.labirinto.viewer.Viewer;

import java.io.IOException;

public class MenuViewer extends Viewer<Menu> {
    private final Menu menu;
    public MenuViewer(Menu menu) {
        this.menu = menu;
    }
    @Override
    public void render(GUI gui, Menu menu) throws IOException {
        gui.clear();
        if(menu.isShowingInstructions()) gui.drawHowToPlay(new Position(0,0));
        else{
        gui.drawLogo(new Position(110,40));
        gui.drawStart(new Position(150,180), menu.isSelectedStart());
        gui.drawInstructions(new Position(170, 205), menu.isSelectedInstructions());
        gui.drawExit(new Position(200,230), menu.isSelectedExit());
        }
        gui.refresh();
    }
}
