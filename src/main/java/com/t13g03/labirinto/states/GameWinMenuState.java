package com.t13g03.labirinto.states;

import com.t13g03.labirinto.controller.Controller;
import com.t13g03.labirinto.controller.menu.GameOverMenuController;
import com.t13g03.labirinto.controller.menu.GameWinMenuController;
import com.t13g03.labirinto.model.menu.GameOverMenu;
import com.t13g03.labirinto.model.menu.GameWinMenu;
import com.t13g03.labirinto.viewer.Viewer;
import com.t13g03.labirinto.viewer.menu.GameOverMenuViewer;
import com.t13g03.labirinto.viewer.menu.GameWinMenuViewer;

public class GameWinMenuState extends State<GameWinMenu>{
    private int currentLevel;

    public GameWinMenuState(GameWinMenu menu, int currentLevel) {
        super(menu);
        this.currentLevel = currentLevel;
    }
    public int getCurrentLevel() {
        return currentLevel;
    }

    @Override
    protected Viewer<GameWinMenu> getViewer(){
        return new GameWinMenuViewer(getModel());
    }

    @Override
    protected Controller<GameWinMenu> getController(){
        return new GameWinMenuController(getModel());
    }
}
