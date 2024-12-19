package com.t13g03.labirinto.viewer.game;

import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.game.elements.Gate;

import java.io.IOException;

public class GateViewer extends ElementViewer<Gate> {
    @Override
    public void draw(Gate gate, GUI gui) throws IOException {
        gui.drawGate(gate.getPosition(), gate.isOpen());
    }
}
