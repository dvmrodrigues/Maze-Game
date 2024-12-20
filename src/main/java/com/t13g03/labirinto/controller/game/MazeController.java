package com.t13g03.labirinto.controller.game;

import com.t13g03.labirinto.Game;
import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.game.Maze;
import com.t13g03.labirinto.model.menu.GameOverMenu;
import com.t13g03.labirinto.model.menu.GameWinMenu;
import com.t13g03.labirinto.model.menu.LevelPassedMenu;
import com.t13g03.labirinto.model.sound.Sound;
import com.t13g03.labirinto.states.GameOverMenuState;
import com.t13g03.labirinto.states.GameWinMenuState;
import com.t13g03.labirinto.states.LevelPassedMenuState;


public class MazeController extends GameController {
    private final PlayerController playerController;
    private final EnemyController enemyController;
    private Sound levelPassedSound;
    private Sound levelOverSound;

    public MazeController(Maze maze) {
        super(maze);
        this.playerController = new PlayerController(maze);
        this.enemyController = new EnemyController(maze);
        levelPassedSound = new Sound("src/main/resources/sound/levelpassed.wav");
        levelOverSound = new Sound("src/main/resources/sound/gameover.wav");
    }

    public void step(Game game, GUI.ACTION action, long time) {
        if (getModel().getPlayer().getLifeCounter() == 0) {
            levelOverSound.play();
            game.setState(new GameOverMenuState(new GameOverMenu(),getModel().getLevel())); }
        else if(allKeysCollected() && playerAtGate()){
            if (getModel().getLevel() == 3) {
                levelPassedSound.play();
                game.setState(new GameWinMenuState(new GameWinMenu(),getModel().getLevel()));
            }
            else {
                levelPassedSound.play();
                game.setState(new LevelPassedMenuState(new LevelPassedMenu(), getModel().getLevel()));
            }
        }
        else {
            playerController.step(game, action, time);
            enemyController.step(game, action, time);
        }
    }
    private boolean allKeysCollected() {
        if (getModel().getKeys().isEmpty()) {
            getModel().getGate().setOpen(true);
            return true; }
        return false;
    }

    private boolean playerAtGate() {
        return getModel().isOccupied(getModel().getPlayer().getPosition(), Maze.Type.GATE);
    }
}