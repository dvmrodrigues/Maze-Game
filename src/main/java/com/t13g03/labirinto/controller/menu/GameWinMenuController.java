package com.t13g03.labirinto.controller.menu;

import com.t13g03.labirinto.Game;
import com.t13g03.labirinto.controller.Controller;
import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.menu.GameWinMenu;
import com.t13g03.labirinto.model.menu.Menu;
import com.t13g03.labirinto.states.MenuState;

public class GameWinMenuController extends Controller<GameWinMenu> {
    public GameWinMenuController(GameWinMenu menu) {
        super(menu);
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) {
        switch (action) {
            case ESCAPE:
                game.setState(new MenuState(new Menu()));
                break;
            case SELECT:
                game.setState(new MenuState(new Menu()));
                break;
            default:
                break;
        }
    }
}

