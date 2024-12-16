package com.t13g03.labirinto.controller;

import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.Maze;


public class MazeController extends GameController {
    private final PlayerController playerController;
    private final EnemyController enemyController;

    public MazeController(Maze maze) {
        super(maze);
        this.playerController = new PlayerController(maze);
        this.enemyController = new EnemyController(maze);
    }

    public void step(GUI.ACTION action, long time) {
        playerController.step(action, time);
        enemyController.step(action, time);
    }
}
