package com.t13g03.labirinto.viewer.game;

import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.game.elements.Wall;

import java.io.IOException;

public class WallViewer extends ElementViewer<Wall> {
    @Override
    public void draw(Wall wall, GUI gui) throws IOException {
        gui.drawWall(wall.getCells());
    }
}

