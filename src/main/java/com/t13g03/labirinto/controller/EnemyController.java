package com.t13g03.labirinto.controller;

import com.t13g03.labirinto.Game;
import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.Enemy;
import com.t13g03.labirinto.model.Maze;
import com.t13g03.labirinto.model.Position;

import java.util.Random;

public class EnemyController extends Controller<Maze> {
    private final Random random = new Random();
    public EnemyController(Maze maze) {
        super(maze);
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) {
        for (Enemy enemy : getModel().getEnemies()) {
            moveEnemy(enemy, time);
        }
    }

    private void moveEnemy(Enemy enemy, long time) {
        if(enemy.getDir()== -1) enemy.setDir(random.nextInt(4));
        Position newPosition;
        do{
            newPosition = enemy.getPosition().getNextPosition(enemy.getDir());
            if(getModel().isOccupiedByWall(newPosition)){
                enemy.setDir(random.nextInt(4));
            }
        }
        while(getModel().isOccupiedByWall(newPosition));
        enemy.setPosition(newPosition);

    }
}