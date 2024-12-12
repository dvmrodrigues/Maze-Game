package com.t13g03.labirinto.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Stack;


public class MazeBuilder {
    private int height;
    private int width;
    private Player player;
    private Cell[][] grid;
    private Random random;
    private List<Enemy> enemies;
    List<Wall> walls;
    private static final int CELL_SIZE = 10;


    public MazeBuilder(int height, int width){
        this.height = height;
        this.width = width;
        this.player = new Player(10, 10);
        this.random = new Random();
        this.grid= new Cell[height][width];
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                grid[i][j] = new Cell(new Position(j*CELL_SIZE, i*CELL_SIZE));
            }
        }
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
        for (int i = 0; i < height - 1; i++) { // Ensure valid boundaries
            for (int j = 0; j < width - 1; j++) {
                if (grid[i][j].isWall()) {
                    Position startPos = grid[i][j].getPosition();
                    Position endPos = new Position(startPos.getPosX() + CELL_SIZE, startPos.getPosY() + CELL_SIZE);
                    walls.add(new Wall(startPos, endPos));
                }
            }
        }
        return walls;
    }

/*
    Randomized depth-first search (Iterative implementation)
    Choose the initial cell, mark it as visited and push it to the stack
    While the stack is not empty
    Pop a cell from the stack and make it a current cell
    If the current cell has any neighbours which have not been visited
    Push the current cell to the stack
    Choose one of the unvisited neighbours
    Remove the wall between the current cell and the chosen cell
    Mark the chosen cell as visited and push it to the stack*/


    private void generateMaze(){ // possivelmente vamos ter de apagar
        Stack<Cell> stack = new Stack<>();
        List<Cell> visitedCells = new ArrayList<>();

        Cell startCell = grid[1][1];
        visitedCells.add(startCell);
        markCellAsPath(startCell);

        stack.push(startCell);

        while (!stack.isEmpty()) {
            Cell currentCell = stack.peek();
            List<Cell> unvisitedCells = notVisited(currentCell, visitedCells);

            if (!unvisitedCells.isEmpty()) {
                Cell nextCell = unvisitedCells.get(random.nextInt(unvisitedCells.size()));

                markCellAsPath(nextCell);
                openPath(currentCell, nextCell);

                visitedCells.add(nextCell);
                stack.push(nextCell);
            } else {
                stack.pop();
            }
        }
    }
    private void markCellAsPath(Cell cell) {
        cell.setWall(false);
        int cellX = cell.getPosition().getPosX() / CELL_SIZE;
        int cellY = cell.getPosition().getPosY() / CELL_SIZE;
        grid[cellY][cellX] = cell;
    }

    private List<Cell> notVisited(Cell cell, List<Cell> visitedCells) {
        List<Cell> unvisitedCells = new ArrayList<>();
        int[][] possibilities = {{2, 0}, {-2, 0}, {0, 2}, {0, -2}};
        int cellX = cell.getPosition().getPosX() / CELL_SIZE;
        int cellY = cell.getPosition().getPosY() / CELL_SIZE;

        for (int[] p : possibilities) {
            int neighborX = cellX + p[0];
            int neighborY = cellY + p[1];
            if (neighborX > 0 && neighborX < width && neighborY > 0 && neighborY < height) {
                Cell neighbor = grid[neighborY][neighborX];
                if (!visitedCells.contains(neighbor)) {
                    unvisitedCells.add(neighbor);
                }
            }
        }
        return unvisitedCells;
    }

    private void openPath(Cell from, Cell to) {
        int midX = (from.getPosition().getPosX() + to.getPosition().getPosX()) / 2;
        int midY = (from.getPosition().getPosY() + to.getPosition().getPosY()) / 2;

        Position midPosition = new Position(midX, midY);
        Cell pathCell = new Cell(midPosition);
        pathCell.setWall(false);
        grid[midY / CELL_SIZE][midX / CELL_SIZE] = pathCell;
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
