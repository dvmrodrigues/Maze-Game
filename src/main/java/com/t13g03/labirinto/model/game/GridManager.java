package com.t13g03.labirinto.model.game;

import com.t13g03.labirinto.model.Cell;
import com.t13g03.labirinto.model.Position;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static com.t13g03.labirinto.model.Cell.CELL_SIZE;

public class GridManager {
    private Cell[][] grid;

    public GridManager(int height, int width) {
        this.grid = new Cell[height/Cell.CELL_SIZE][width/Cell.CELL_SIZE];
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

    public void readGridFromFile(int level) {
        String fileName = "src/main/resources/mazes/maze" + level + ".txt";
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
            throw new RuntimeException("Error reading file: " + e.getMessage());
        }
    }

    public Cell[][] getGrid() {
        return grid;
   }

    public void setOccupied(int row, int col) {
        grid[row][col].setOccupied(true);
    }

    public boolean isWall(int row, int col) {
        return grid[col][row].isWall();
    }

    public boolean isOccupied(int row, int col) {
        return grid[col][row].isOccupied();
    }
}
