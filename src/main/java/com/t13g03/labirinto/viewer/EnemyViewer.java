package com.t13g03.labirinto.viewer;

import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.Enemy;

public class EnemyViewer extends ElementViewer<Enemy> {
    @Override
    public void draw(Enemy enemy, GUI gui) {
        gui.drawEnemy(enemy.getPosition());
    }
}

