package com.t13g03.labirinto.viewer;

import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.Wall;

public class WallViewer{
    public void draw(Wall wall, GUI gui) {
        gui.drawWall(wall.getStartingPos(),wall.getEndingPos());
    }
}

