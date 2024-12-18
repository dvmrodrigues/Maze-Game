package com.t13g03.labirinto.states;

import com.t13g03.labirinto.controller.Controller;
import com.t13g03.labirinto.controller.menu.GameOverMenuController;
import com.t13g03.labirinto.controller.menu.MenuController;
import com.t13g03.labirinto.model.menu.GameOverMenu;
import com.t13g03.labirinto.model.menu.Menu;
import com.t13g03.labirinto.viewer.Viewer;
import com.t13g03.labirinto.viewer.menu.GameOverMenuViewer;
import com.t13g03.labirinto.viewer.menu.MenuViewer;

public class GameOverMenuState extends State<GameOverMenu>{
    public GameOverMenuState(GameOverMenu menu) {
        super(menu);
    }

    @Override
    protected Viewer<GameOverMenu> getViewer(){
        return new GameOverMenuViewer(getModel());
    }

    @Override
    protected Controller<GameOverMenu> getController(){
        return new GameOverMenuController(getModel());
    }
}
