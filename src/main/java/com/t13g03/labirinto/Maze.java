package com.t13g03.labirinto;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;

import java.io.IOException;

public class Maze {
    private int height;
    private int width;
    private Player player;

    public Maze(int height, int width){
        this.height = height;
        this.width = width;
        this.player = new Player(10, 10);
    }

    public int getHeight() {
        return height;
    }

    public int getWidth() {
        return width;
    }

    public void draw(TextGraphics graphics) throws IOException {
        graphics.setBackgroundColor(TextColor.Factory.fromString("#7f7f7f"));
        graphics.fillRectangle(new TerminalPosition(0,0), new TerminalSize(width, height), (' '));
        player.draw(graphics);
    }

}
