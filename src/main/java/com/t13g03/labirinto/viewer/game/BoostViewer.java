package com.t13g03.labirinto.viewer.game;

import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.game.elements.Boost;

import java.io.IOException;

public class BoostViewer extends ElementViewer<Boost> {
    @Override
    public void draw(Boost boost, GUI gui) throws IOException {
        gui.drawBoost(boost.getPosition());
    }
}
