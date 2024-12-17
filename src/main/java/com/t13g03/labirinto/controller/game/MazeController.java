package com.t13g03.labirinto.controller.game;

import com.t13g03.labirinto.Game;
import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.game.Maze;


public class MazeController extends GameController {
    private final PlayerController playerController;
    private final EnemyController enemyController;

    public MazeController(Maze maze) {
        super(maze);
        this.playerController = new PlayerController(maze);
        this.enemyController = new EnemyController(maze);
    }

    public void step(Game game, GUI.ACTION action, long time) {
        playerController.step(game, action, time);
        enemyController.step(game, action, time);
    }
}