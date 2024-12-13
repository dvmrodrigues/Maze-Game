package com.t13g03.labirinto.model;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;


public class MazeBuilder {
    private int height;
    private int width;
    private Player player;
    private Random random;
    private List<Enemy> enemies;
    List<Wall> walls;
    private Cell[][] grid;
    private static final int CELL_SIZE = 10;


    public MazeBuilder(int height, int width){
        this.height = height;
        this.width = width;
        this.player = new Player(10, 10);
        this.random = new Random();
        this.grid = new Cell[height/CELL_SIZE][width/CELL_SIZE];
        generateMaze();
        this.walls = createWalls();
        this.enemies = createEnemies();

    }

    public int getHeight() {
        return height;
    }

    public int getWidth() {
        return width;
    }

    public Player getPlayer(){
        return player;
    }

    public List<Wall> getWalls() {
        return walls;
    }

    private List<Wall> createWalls() {
        List<Wall> walls = new ArrayList<>();
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j].isWall()) {
                    Position startPos = grid[i][j].getPosition();
                    Position endPos = new Position(startPos.getPosX() + CELL_SIZE, startPos.getPosY() + CELL_SIZE);
                    walls.add(new Wall(startPos, endPos));
                }
            }
        }
        return walls;
    }

    public void readGridFromFile(String fileName) {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            List<int[]> rows = new ArrayList<>();
            String line;
            int x = 0;
            while ((line = br.readLine()) != null) {
                String[] numbers = line.trim().split("\\s+");
                for (int y = 0; y < numbers.length; y++) {
                    boolean isWall = "0".equals(numbers[y]);
                    grid[x][y].setWall(isWall);
                }
                x++;
            }

        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }

    private void initializeGrid() {
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                Position position = new Position(j * CELL_SIZE, i * CELL_SIZE);
                grid[i][j] = new Cell(position);
            }
        }
    }

    private void generateMaze(){
        initializeGrid();
        readGridFromFile("src/main/resources/mazes/maze1.txt");
    }



    private List<Enemy> createEnemies() {
        Random random = new Random();
        ArrayList<Enemy> enemies = new ArrayList<>();
        for (int i = 0; i < 2; i++) { // Add 2 enemies for example
            enemies.add(new Enemy(random.nextInt(width - 2) + 1, random.nextInt(height - 2) + 1));
        }
        return enemies;
    }

    public List<Enemy> getEnemies() {
        return enemies;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public void setWalls(List<Wall> walls) {
        this.walls = walls;
    }

    public void setEnemies(List<Enemy> enemies) {
        this.enemies = enemies;
    }
}
