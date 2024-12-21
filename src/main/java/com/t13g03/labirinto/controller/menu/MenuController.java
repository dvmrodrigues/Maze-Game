package com.t13g03.labirinto.controller.menu;

import com.t13g03.labirinto.Game;
import com.t13g03.labirinto.controller.Controller;
import com.t13g03.labirinto.controller.sound.SoundManager;
import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.game.Maze;
import com.t13g03.labirinto.model.menu.Menu;
import com.t13g03.labirinto.model.sound.Sound;
import com.t13g03.labirinto.states.GameState;

public class MenuController extends Controller<Menu> {
    public MenuController(Menu menu) {
        super(menu);
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time){
        SoundManager.getSoundManager().playSound("silentsound");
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
                getModel().setShowingInstructions(false);
                break;
            case SELECT:
                if (getModel().isSelectedStart()) {
                    game.setState(new GameState(new Maze(310,310,1)));
                } else if (getModel().isSelectedInstructions()) {
                    getModel().setShowingInstructions(true);
                }
                else if(getModel().isSelectedExit()) {
                    SoundManager.getSoundManager().stopAllSounds();
                    System.exit(0);
                }
                break;
            default:
                break;
        }
    }
}