package com.t13g03.labirinto;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Maze {
    private int height;
    private int width;
    private Player player;
    private List<Wall> walls;
    private List<Enemy> enemies;

    public Maze(int height, int width){
        this.height = height;
        this.width = width;
        this.player = new Player(10, 10);
        this.walls = createWalls();
        this.enemies = createEnemies();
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
        for(Enemy enemy: enemies) { enemy.draw(graphics); }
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

    private List<Enemy> createEnemies() {
        Random random = new Random();
        ArrayList<Enemy> enemies = new ArrayList<>();
        for (int i = 0; i < 2; i++) { // Add 2 enemies for example
            enemies.add(new Enemy(random.nextInt(width - 2) + 1, random.nextInt(height - 2) + 1));
        }
        return enemies;
    }

}
