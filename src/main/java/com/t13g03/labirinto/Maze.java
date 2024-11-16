package com.t13g03.labirinto;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Maze {
    private int height;
    private int width;
    private Player player;
    private List<Wall> walls;

    public Maze(int height, int width){
        this.height = height;
        this.width = width;
        this.player = new Player(10, 10);
        this.walls = createWalls();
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
        for(Wall wall: walls) { wall.draw(graphics); }
        player.draw(graphics);
    }

    private List<Wall> createWalls() {
        List<Wall> walls = new ArrayList<>();
        for (int c = 0; c < width; c++) {
            walls.add(new Wall(c, 0));
            walls.add(new Wall(c, height - 1));
        }
        for (int r = 1; r < height - 1; r++) {
            walls.add(new Wall(0, r));
            walls.add(new Wall(width - 1, r));
        }
        return walls;
    }

}
