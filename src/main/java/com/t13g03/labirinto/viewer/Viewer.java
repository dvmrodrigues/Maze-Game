package com.t13g03.labirinto.viewer;

import com.t13g03.labirinto.gui.GUI;

import java.io.IOException;

public abstract class Viewer<T> {
    public abstract void render(GUI gui, T model) throws IOException;
}
