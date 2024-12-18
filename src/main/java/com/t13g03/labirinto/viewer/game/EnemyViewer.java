package com.t13g03.labirinto.viewer.game;

import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.game.elements.Enemy;

import java.io.IOException;

public class EnemyViewer extends ElementViewer<Enemy> {
    @Override
    public void draw(Enemy enemy, GUI gui) throws IOException {
        gui.drawEnemy(enemy.getPosition());
    }
}

