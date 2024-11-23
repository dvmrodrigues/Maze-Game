package com.t13g03.labirinto.viewer;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.t13g03.labirinto.model.Wall;

public class WallViewer extends ElementViewer<Wall> {
    @Override
    public void draw(Wall wall, TextGraphics graphics) {
        graphics.setForegroundColor(TextColor.Factory.fromString("#6B4947"));
        graphics.enableModifiers(SGR.BOLD);
        graphics.putString(new TerminalPosition(wall.getPosition().getPosX(), wall.getPosition().getPosY()), "░");
    }
}

