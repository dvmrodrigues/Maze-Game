package com.t13g03.labirinto.states;

import com.t13g03.labirinto.controller.Controller;
import com.t13g03.labirinto.controller.menu.LevelPassedMenuController;
import com.t13g03.labirinto.model.menu.LevelPassedMenu;
import com.t13g03.labirinto.viewer.Viewer;
import com.t13g03.labirinto.viewer.menu.LevelPassedMenuViewer;

public class LevelPassedMenuState extends State<LevelPassedMenu>{
    public LevelPassedMenuState(LevelPassedMenu menu) {
        super(menu);
    }

    @Override
    protected Viewer<LevelPassedMenu> getViewer(){
        return new LevelPassedMenuViewer(getModel());
    }

    @Override
    protected Controller<LevelPassedMenu> getController(){
        return new LevelPassedMenuController(getModel());
    }
}