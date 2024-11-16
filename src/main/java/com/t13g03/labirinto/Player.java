package com.t13g03.labirinto;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import org.w3c.dom.Text;

import java.io.IOException;


public class Player {
    private Position position;

    //Constructor
    public Player(int posX, int posY) { this.position = new Position(posX, posY); }

    public Position getPosition() { return position; }

    public void setPosition(Position position) { this.position = position; }

    public void draw(TextGraphics graphics) throws IOException {
        graphics.setForegroundColor(TextColor.Factory.fromString("#FE019A"));
        graphics.enableModifiers(SGR.BOLD);
        graphics.putString(new TerminalPosition(position.getPosX(), position.getPosY()), "#");
    }
}
