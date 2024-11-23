package com.t13g03.labirinto.viewer;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.t13g03.labirinto.model.Enemy;

public class EnemyViewer extends ElementViewer<Enemy> {
    @Override
    public void draw(Enemy enemy, TextGraphics graphics) {
        graphics.setForegroundColor(TextColor.Factory.fromString("#FE019A"));
        graphics.enableModifiers(SGR.BOLD);
        graphics.putString(new TerminalPosition(enemy.getPosition().getPosX(), enemy.getPosition().getPosY()), "E");
    }
}

