package com.t13g03.labirinto.states;

import com.t13g03.labirinto.Game;
import com.t13g03.labirinto.controller.Controller;
import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.viewer.Viewer;

import java.io.IOException;

public abstract class State<T> {
    private final T model;
    protected final Controller<T> controller;
    protected final Viewer<T> viewer;

    public State(T model) {
        this.model = model;
        this.viewer = getViewer();
        this.controller = getController();
    }
    protected abstract Viewer<T> getViewer();

    protected abstract Controller<T> getController();

    public T getModel() {
        return model;
    }

    public void step(Game game, GUI gui, long time) throws IOException {
        GUI.ACTION action = gui.getAction();
        viewer.render(gui, getModel());
        controller.step(game, action, time);
    }
}