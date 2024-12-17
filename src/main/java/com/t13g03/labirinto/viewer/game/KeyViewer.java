package com.t13g03.labirinto.viewer.game;

import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.game.Key;

import java.io.IOException;

public class KeyViewer extends ElementViewer<Key> {
    @Override
    public void draw(Key key, GUI gui) throws IOException {
        gui.drawKey(key.getPosition());
    }
}
