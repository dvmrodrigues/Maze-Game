package com.t13g03.labirinto.viewer;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.t13g03.labirinto.model.Element;

public abstract class ElementViewer extends Element {

    public ElementViewer(int posX, int posY){
        super(posX, posY);
    }

    public abstract void draw(Element element, TextGraphics graphics);
}
