package com.t13g03.labirinto.controller.menu;

import com.t13g03.labirinto.Game;
import com.t13g03.labirinto.controller.Controller;
import com.t13g03.labirinto.controller.sound.SoundManager;
import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.game.Maze;
import com.t13g03.labirinto.model.menu.LevelPassedMenu;
import com.t13g03.labirinto.model.menu.Menu;
import com.t13g03.labirinto.model.sound.Sound;
import com.t13g03.labirinto.states.GameState;
import com.t13g03.labirinto.states.LevelPassedMenuState;
import com.t13g03.labirinto.states.MenuState;

public class LevelPassedMenuController extends Controller<LevelPassedMenu> {

    public LevelPassedMenuController(LevelPassedMenu menu) {
        super(menu);
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) {
        switch (action) {
            case UP:
                getModel().previousOption();
                SoundManager.getSoundManager().playSound("optionsound");
                break;
            case DOWN:
                getModel().nextOption();
                SoundManager.getSoundManager().playSound("optionsound");
                break;
            case ESCAPE:
                game.setState(new MenuState(new Menu()));
                break;
            case SELECT:
                if (getModel().isSelectedContinue()) {
                    int currentLevel = ((LevelPassedMenuState) game.getState()).getCurrentLevel();
                    int nextLevel = currentLevel + 1;
                    game.setState(new GameState(new Maze(310, 310, nextLevel)));
                } else if (getModel().isSelectedExit()) {
                    game.setState(new MenuState(new Menu()));
                }
                break;
            default:
                break;
        }
    }
}
