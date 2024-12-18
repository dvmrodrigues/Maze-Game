package com.t13g03.labirinto.viewer.game;

import com.t13g03.labirinto.model.game.elements.Element;
import com.t13g03.labirinto.gui.GUI;

import java.io.IOException;

public abstract class ElementViewer<T extends Element> {
    public abstract void draw(T element, GUI gui) throws IOException;
}

