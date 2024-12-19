package com.t13g03.labirinto.controller.menu;

import com.t13g03.labirinto.Game;
import com.t13g03.labirinto.controller.Controller;
import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.game.Maze;
import com.t13g03.labirinto.model.menu.GameOverMenu;
import com.t13g03.labirinto.model.menu.Menu;
import com.t13g03.labirinto.model.sound.Sound;
import com.t13g03.labirinto.states.GameOverMenuState;
import com.t13g03.labirinto.states.GameState;
import com.t13g03.labirinto.states.MenuState;

public class GameOverMenuController extends Controller<GameOverMenu> {
    private Sound optionSound; //nao esquecer de remover inicializações a mais, soundManager
    public GameOverMenuController(GameOverMenu menu) {
        super(menu);
        optionSound = new Sound("src/main/resources/sound/click.wav");
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) {
        switch (action) {
            case UP:
                getModel().previousOption();
                optionSound.play();
                break;
            case DOWN:
                getModel().nextOption();
                optionSound.play();
                break;
            case ESCAPE:
                game.setState(new MenuState(new Menu()));
                break;
            case SELECT:
                if (getModel().isSelectedStartAgain()) {
                    int currentLevel = ((GameOverMenuState) game.getState()).getCurrentLevel();
                    game.setState(new GameState(new Maze(310, 310, currentLevel)));
                } else if (getModel().isSelectedExit()) {
                    game.setState(new MenuState(new Menu()));
                }
                break;
            default:
                break;
        }
    }
}
