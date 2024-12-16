package com.t13g03.labirinto.model;

import java.util.List;

import static com.t13g03.labirinto.model.Cell.CELL_SIZE;

public class Maze {
    private int width;
    private int height;
    private Player player;
    private List<Enemy> enemies;
    List<Wall> walls;
    private Cell[][] grid;
    private List<Key> keys;
    private Gate gate;
    private List<Life> lives;

    public Maze(int height, int width){
        this.height = height;
        this.width = width;
        this.grid = new Cell[height][width];
        initializeGrid();
    }

    private void initializeGrid() {
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                Position position = new Position(j * CELL_SIZE, i * CELL_SIZE);
                grid[i][j] = new Cell(position);
            }
        }
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public Player getPlayer(){
        return player;
    }

    public Gate getGate(){
        return gate;
    }

    public List<Wall> getWalls() {
        return walls;
    }

    public List<Enemy> getEnemies() {
        return enemies;
    }

    public List<Life> getLives() {
        return lives;
    }

    public List<Key> getKeys() {
        return keys;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public void setKeys(List<Key> keys) {
        this.keys = keys;
    }

    public void setGate(Gate gate) {
        this.gate = gate;
    }

    public void setWalls(List<Wall> walls) {
        this.walls = walls;
    }

    public void setEnemies(List<Enemy> enemies) {
        this.enemies = enemies;
    }

    public void setLives(List<Life> lives) {
        this.lives = lives;
    }

    public boolean isOccupiedByWall(Position position) {
        int leftX = position.getPosX() / CELL_SIZE;
        int rightX = (position.getPosX() + CELL_SIZE - 1) / CELL_SIZE;
        int topY = position.getPosY() / CELL_SIZE;
        int bottomY = (position.getPosY() + CELL_SIZE - 1) / CELL_SIZE;

        if (leftX < 0 || rightX >= grid[0].length || topY < 0 || bottomY >= grid.length) {
            return true;
        }

        return grid[topY][leftX].isWall() || grid[topY][rightX].isWall() || grid[bottomY][leftX].isWall() || grid[bottomY][rightX].isWall();
    }
}