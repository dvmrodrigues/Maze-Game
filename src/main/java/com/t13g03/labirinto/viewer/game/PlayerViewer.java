package com.t13g03.labirinto.viewer.game;

import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.Position;
import com.t13g03.labirinto.model.game.elements.Player;

import java.io.IOException;

public class PlayerViewer extends ElementViewer<Player> {
    @Override
    public void draw(Player player, GUI gui) throws IOException {
        gui.drawPlayer(player.getPosition());
        gui.drawLifeCounter(new Position(30,315), player.getLifeCounter());
    }
}
