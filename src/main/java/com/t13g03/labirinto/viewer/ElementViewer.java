package com.t13g03.labirinto.viewer;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.t13g03.labirinto.model.Element;
import com.t13g03.labirinto.model.Position;

public abstract class ElementViewer<T extends Element> {
    public abstract void draw(T element, TextGraphics graphics);
}

