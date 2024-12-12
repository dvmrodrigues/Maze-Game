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
    private int[][] grid;
    private static final int CELL_SIZE = 10;


    public MazeBuilder(int height, int width){
        this.height = height;
        this.width = width;
        this.player = new Player(10, 10);
        this.random = new Random();
        this.grid = new int[height/CELL_SIZE][width/CELL_SIZE];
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
                if (grid[i][j] == 0) { //  # represents a wall
                    Position startPos = new Position(j * CELL_SIZE, i * CELL_SIZE);
                    Position endPos = new Position((j + 1) * CELL_SIZE, (i + 1) * CELL_SIZE);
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
            while ((line = br.readLine()) != null) {
                String[] numbers = line.trim().split("\\s+");
                int[] row = new int[numbers.length];
                for (int i = 0; i < numbers.length; i++) {
                    row[i] = Integer.parseInt(numbers[i]);
                }
                rows.add(row);
            }

            // Convert the list to a 2D array
            grid = new int[rows.size()][rows.get(0).length];
            for (int i = 0; i < rows.size(); i++) {
                grid[i] = rows.get(i);
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }


    private void generateMaze(){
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
