package com.t13g03.labirinto.states;

import com.t13g03.labirinto.controller.Controller;
import com.t13g03.labirinto.controller.menu.MenuController;
import com.t13g03.labirinto.model.menu.Menu;
import com.t13g03.labirinto.viewer.menu.MenuViewer;
import com.t13g03.labirinto.viewer.Viewer;

public class MenuState extends State<Menu>{
    public MenuState(Menu menu) {
        super(menu);
    }

    @Override
    protected Viewer<Menu> getViewer(){
        return new MenuViewer(getModel());
    }

    @Override
    protected Controller<Menu> getController(){
        return new MenuController(getModel());
    }
}
