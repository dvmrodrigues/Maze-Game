package com.t13g03.labirinto.controller.menu;

import com.t13g03.labirinto.Game;
import com.t13g03.labirinto.controller.Controller;
import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.game.Maze;
import com.t13g03.labirinto.model.menu.Menu;
import com.t13g03.labirinto.model.sound.Sound;
import com.t13g03.labirinto.states.GameState;

public class MenuController extends Controller<Menu> {
    private Sound optionSound;
    public MenuController(Menu menu) {
        super(menu);
        optionSound = new Sound("src/main/resources/sound/click.wav");
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time){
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
                getModel().setShowingInstructions(false);
                break;
            case SELECT:
                if (getModel().isSelectedStart()) {
                    game.setState(new GameState(new Maze(310,310,1)));
                } else if (getModel().isSelectedInstructions()) {
                    getModel().setShowingInstructions(true);
                }
                else if(getModel().isSelectedExit()) {
                    System.exit(0);
                }
                break;
            default:
                break;
        }
    }
}