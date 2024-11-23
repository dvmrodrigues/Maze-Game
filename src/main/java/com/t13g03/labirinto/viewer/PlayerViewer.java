package com.t13g03.labirinto.viewer;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.t13g03.labirinto.model.Player;

public class PlayerViewer extends ElementViewer<Player> {
    @Override
    public void draw(Player player, TextGraphics graphics) {
        graphics.setForegroundColor(TextColor.Factory.fromString("#FE019A"));
        graphics.enableModifiers(SGR.BOLD);
        graphics.putString(new TerminalPosition(player.getPosition().getPosX(), player.getPosition().getPosY()), "P");
    }
}
