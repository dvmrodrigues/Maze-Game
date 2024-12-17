package com.t13g03.labirinto.controller;

import com.t13g03.labirinto.Game;
import com.t13g03.labirinto.gui.GUI;

public abstract class Controller<T>{
    private final T model;

    public Controller(T model){
        this.model = model;
    }
    public T getModel() {
        return model;
    }

    public abstract void step(Game game, GUI.ACTION action, long time);
}