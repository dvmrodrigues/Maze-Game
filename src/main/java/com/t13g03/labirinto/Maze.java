package com.t13g03.labirinto;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Stack;


public class Maze {
    private int height;
    private int width;
    private Player player;
    private List<Wall> walls;
    private int[][] interiorWalls;
    private Random random;
    private List<Enemy> enemies;


    public Maze(int height, int width){
        this.height = height;
        this.width = width;
        this.player = new Player(10, 10);
        this.random = new Random();
        this.interiorWalls= new int[height][width];
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                interiorWalls[i][j] = 0; // 0 is wall, 1 is path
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

    public void draw(TextGraphics graphics) throws IOException {
        graphics.setBackgroundColor(TextColor.Factory.fromString("#7f7f7f"));
        graphics.fillRectangle(new TerminalPosition(0,0), new TerminalSize(width, height), (' '));
        for(Wall wall: walls) { wall.draw(graphics); }
        for(Enemy enemy: enemies){enemy.draw(graphics);}

        player.draw(graphics);
    }

    private List<Wall> createWalls() {
        List<Wall> walls = new ArrayList<>();
        /*for (int c = 1; c < width-1; c++) {
            walls.add(new Wall(c, 1));
            walls.add(new Wall(c, height - 2));
        }
        for (int r = 1; r < height - 1; r++) {
            walls.add(new Wall(1, r));
            walls.add(new Wall(width - 2, r));
        }*/
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                if (interiorWalls[i][j] == 0) {
                    walls.add(new Wall(j, i));
                }
            }
        }
        return walls;
    }

    /* Randomized depth-first search (Iterative implementation)
    Choose the initial cell, mark it as visited and push it to the stack
    While the stack is not empty
    Pop a cell from the stack and make it a current cell
    If the current cell has any neighbours which have not been visited
    Push the current cell to the stack
    Choose one of the unvisited neighbours
    Remove the wall between the current cell and the chosen cell
    Mark the chosen cell as visited and push it to the stack
     */

    private void generateMaze(){
        Stack<int[]> stack = new Stack<>();
        List<int[]> visitedCells = new ArrayList<>();

        visitedCells.add(new int[]{1,1});
        interiorWalls[1][1] = 1;

        stack.push(new int[]{1,1});

        while(!stack.isEmpty()){
            int[] currentCell = stack.peek();
            int x = currentCell[0];
            int y = currentCell[1];

            List<int[]> unvisitedCells = notVisited(x,y, visitedCells);
            if(!unvisitedCells.isEmpty()){
                int[] next = unvisitedCells.get(random.nextInt(unvisitedCells.size()));
                int nextX = next[0];
                int nextY = next[1];
                interiorWalls[nextX][nextY] = 1;
                interiorWalls[(nextX+x)/2][(nextY+y)/2]=1;

                visitedCells.add(next);
                stack.push(next);
            }
            else{
                stack.pop();
            }
        }
    }

    private List<int[]> notVisited(int x, int y, List<int[]> visitedCells){
        List<int[]> unvisitedCells = new ArrayList<>();
        int[][] possibilities = {{2,0}, {-2,0},{0,2},{0,-2}}; 
        for(int[] p : possibilities){
            int cellX = x + p[0];
            int cellY = y + p[1];
            if(cellX > 0 && cellX< width && cellY>0 && cellY < height){
                int isVisited = 0;
                for(int[] visited: visitedCells){
                    if(visited[0] == cellX && visited[1] == cellY){
                        isVisited = 1;
                        break;
                    }
                }
                if(isVisited == 0){
                    unvisitedCells.add(new int[]{cellX, cellY});
                }
            }
        }
        return unvisitedCells;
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
