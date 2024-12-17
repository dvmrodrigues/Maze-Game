package com.t13g03.labirinto.model.game;

import com.t13g03.labirinto.model.Cell;
import com.t13g03.labirinto.model.Position;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static com.t13g03.labirinto.model.Cell.CELL_SIZE;


public class Maze {
    private int height;
    private int width;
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
        this.grid = new Cell[height/CELL_SIZE][width/CELL_SIZE];
        generateMaze();
        this.walls = createWalls();
        this.enemies = createEnemies();
        this.keys = createKeys();
        this.player = createPlayer();
        this.gate = createGate();
        this.lives = createLives();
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

    public Gate getGate(){
        return gate;
    }

    public List<Wall> getWalls() {
        return walls;
    }

    private Player createPlayer(){
        grid[1][1].setOccupied(true);
        return new Player(10, 10);
    }

    private Gate createGate(){
        grid[15][30].setOccupied(true);
        return new Gate(150, 300);
    }

    private List<Wall> createWalls() {
        List<Wall> walls = new ArrayList<>();
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j].isWall()) {
                    Position startPos = grid[i][j].getPosition();
                    walls.add(new Wall(startPos));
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
            int cellX, cellY;
            do {
                cellX = random.nextInt(width / CELL_SIZE - 2) + 1;
                cellY = random.nextInt(height / CELL_SIZE - 2) + 1;
            }
            while (grid[cellY][cellX].isWall()||grid[cellY][cellX].isOccupied());
            grid[cellY][cellX].setOccupied(true);
            enemies.add(new Enemy(cellX * CELL_SIZE, cellY * CELL_SIZE));
        }
        return enemies;
    }


    public List<Enemy> getEnemies() {
        return enemies;
    }

    private List<Life> createLives() {
        Random random = new Random();
        ArrayList<Life> lives = new ArrayList<>();
        for (int i = 0; i < 2; i++) { // Add 2 lives for example
            int cellX, cellY;
            do {
                cellX = random.nextInt(width / CELL_SIZE - 2) + 1;
                cellY = random.nextInt(height / CELL_SIZE - 2) + 1;
            }
            while (grid[cellY][cellX].isWall()||grid[cellY][cellX].isOccupied());
            grid[cellY][cellX].setOccupied(true);
            lives.add(new Life(cellX * CELL_SIZE, cellY * CELL_SIZE));
        }
        return lives;
    }

    public List<Life> getLives() {
        return lives;
    }

    private List<Key> createKeys() {
        Random random = new Random();
        ArrayList<Key> keys = new ArrayList<>();
        for (int i = 0; i < 2; i++) { // Add 2 lives for example
            int cellX, cellY;
            do{
                cellX = random.nextInt(width / CELL_SIZE - 2) + 1;
                cellY = random.nextInt(height / CELL_SIZE - 2) + 1;
            }
            while (grid[cellY][cellX].isWall()||grid[cellY][cellX].isOccupied());
            grid[cellY][cellX].setOccupied(true);
            keys.add(new Key(cellX * CELL_SIZE, cellY * CELL_SIZE));
        }
        return keys;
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

        return grid[topY][leftX].isWall() ||grid[topY][rightX].isWall() ||grid[bottomY][leftX].isWall() || grid[bottomY][rightX].isWall();  //maybe we should do like movement 2 by 2 cells or 5 by 5
    }

    public boolean isOccupiedByEnemy(Position position) {
        for (Enemy enemy: enemies) {
            int leftX = position.getPosX() / CELL_SIZE;
            int rightX = (position.getPosX() + CELL_SIZE - 1) / CELL_SIZE;
            int topY = position.getPosY() / CELL_SIZE;
            int bottomY = (position.getPosY() + CELL_SIZE - 1) / CELL_SIZE;
            if (grid[topY][leftX].isEnemy() ||grid[topY][rightX].isEnemy() ||grid[bottomY][leftX].isEnemy() || grid[bottomY][rightX].isEnemy()) return true;
        }
        return false;
    }

    public boolean isOccupiedByLife(Position position) {
        for (Life life: lives) {
            int leftX = position.getPosX() / CELL_SIZE;
            int rightX = (position.getPosX() + CELL_SIZE - 1) / CELL_SIZE;
            int topY = position.getPosY() / CELL_SIZE;
            int bottomY = (position.getPosY() + CELL_SIZE - 1) / CELL_SIZE;
            if (grid[topY][leftX].isLife() ||grid[topY][rightX].isLife() ||grid[bottomY][leftX].isLife() || grid[bottomY][rightX].isLife()) return true;
        }
        return false;
    }

    public boolean isOccupiedByKey(Position position) {
        for (Key key: keys) {
            int leftX = position.getPosX() / CELL_SIZE;
            int rightX = (position.getPosX() + CELL_SIZE - 1) / CELL_SIZE;
            int topY = position.getPosY() / CELL_SIZE;
            int bottomY = (position.getPosY() + CELL_SIZE - 1) / CELL_SIZE;
            if (grid[topY][leftX].isKey() ||grid[topY][rightX].isKey() ||grid[bottomY][leftX].isKey() || grid[bottomY][rightX].isKey()) {
                System.out.println("I'M HERE");
                return true;
            }
        }
        return false;
    }


}