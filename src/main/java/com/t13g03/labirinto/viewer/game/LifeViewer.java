package com.t13g03.labirinto.viewer.game;

import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.game.elements.Life;

import java.io.IOException;

public class LifeViewer extends ElementViewer<Life> {
    @Override
    public void draw(Life life, GUI gui) throws IOException {
        gui.drawLife(life.getPosition());
    }
}
