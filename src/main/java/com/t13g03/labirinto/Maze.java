package com.t13g03.labirinto;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;

public class Maze {
    private int height;
    private int width;

    public Maze(int height, int width){
        this.height = height;
        this.width = width;
    }

    public int getHeight() {
        return height;
    }

    public int getWidth() {
        return width;
    }

    public void draw(TextGraphics screen){
        screen.setBackgroundColor(TextColor.Factory.fromString("#7f7f7f"));
        screen.fillRectangle(new TerminalPosition(0,0), new TerminalSize(width, height), (' '));

    }

}
