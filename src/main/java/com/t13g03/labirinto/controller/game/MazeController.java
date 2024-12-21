package com.t13g03.labirinto.controller.game;

import com.t13g03.labirinto.Game;
import com.t13g03.labirinto.controller.sound.SoundManager;
import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.game.Maze;
import com.t13g03.labirinto.model.menu.GameOverMenu;
import com.t13g03.labirinto.model.menu.GameWinMenu;
import com.t13g03.labirinto.model.menu.LevelPassedMenu;
import com.t13g03.labirinto.states.GameOverMenuState;
import com.t13g03.labirinto.states.GameWinMenuState;
import com.t13g03.labirinto.states.LevelPassedMenuState;


public class MazeController extends GameController {
    private final PlayerController playerController;
    private final EnemyController enemyController;

    public MazeController(Maze maze) {
        super(maze);
        this.playerController = new PlayerController(maze);
        this.enemyController = new EnemyController(maze);
    }

    public void step(Game game, GUI.ACTION action, long time) {
        if (getModel().getPlayer().getLifeCounter() == 0) {
            SoundManager.getSoundManager().playSound("gameover");
            game.setState(new GameOverMenuState(new GameOverMenu(),getModel().getLevel())); }
        else if(allKeysCollected() && playerAtGate()){
            if (getModel().getLevel() == 3) {
                SoundManager.getSoundManager().playSound("levelpassed");
                game.setState(new GameWinMenuState(new GameWinMenu(),getModel().getLevel()));
            }
            else {
                SoundManager.getSoundManager().playSound("levelpassed");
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
        return getModel().isOccupied(getModel().getPlayer().getPosition(), Maze.CellType.GATE);
    }
}