package com.t13g03.labirinto.viewer;

import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.Menu;
import com.t13g03.labirinto.model.Position;

import java.io.IOException;

public class MenuViewer extends Viewer<Menu> {
    private final Menu menu;
    public MenuViewer(Menu menu) {
        this.menu = menu;
    }
    @Override
    public void render(GUI gui, Menu menu) throws IOException {
        gui.clear();

        gui.drawMenu(new Position(40,40));


        gui.refresh();
    }
}
