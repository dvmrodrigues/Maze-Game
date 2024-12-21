package com.t13g03.labirinto.model.game;

import com.t13g03.labirinto.model.Cell;
import com.t13g03.labirinto.model.Position;
import com.t13g03.labirinto.model.game.elements.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static com.t13g03.labirinto.model.Cell.CELL_SIZE;

public class MazeLoader {
    private final GridManager gridManager;

    public MazeLoader(GridManager gridManager) {
        this.gridManager = gridManager;
    }

    public Player createPlayer(){
        gridManager.setOccupied(1,1);
        Player player = new Player(Cell.CELL_SIZE, Cell.CELL_SIZE);
        player.setSpeed(1);
        return player;
    }

    public List<Boost> createBoost(){
        Random random = new Random();
        ArrayList<Boost> boosts = new ArrayList<>();
        for (int i = 0; i < 1; i++) {
            int cellX, cellY;
            do {
                cellX = random.nextInt(gridManager.getGrid().length - 2) + 1;
                cellY = random.nextInt(gridManager.getGrid()[0].length - 2) + 1;
            }
            while (gridManager.isWall(cellX, cellY)||gridManager.isOccupied(cellX, cellY));
            gridManager.setOccupied(cellX, cellY);
            Boost boost = new Boost(cellX * CELL_SIZE, cellY * CELL_SIZE);
            boosts.add(boost);
        }
        return boosts;
    }

    public Gate createGate(){
        gridManager.setOccupied(15,30);
        return new Gate(Cell.CELL_SIZE*15, Cell.CELL_SIZE*30);
    }

    public List<Enemy> createEnemies(int n){
        Random random = new Random();
        ArrayList<Enemy> enemies = new ArrayList<>();
        int level = n / 3;
        int minRow = 0, maxRow = 0, minCol = 0, maxCol = 0;

        for (int j = 0; j < level; j++) {
            for (int i = 0; i < 3; i++) {

                switch (i) {
                    case 0: minRow = 1; maxRow = 15; minCol = 1; maxCol = 30; break;
                    case 1: minRow = 16; maxRow = 30; minCol = 1; maxCol = 15; break;
                    case 2: minRow = 16; maxRow = 30; minCol = 16; maxCol = 30; break;
                    default: minRow = 1; maxRow = 15; minCol = 1; maxCol = 30; break;
                }

                int cellX, cellY;
                do {
                    cellX = random.nextInt(maxRow - minRow + 1) + minRow;
                    cellY = random.nextInt(maxCol - minCol + 1) + minCol;
                }
                while (gridManager.isWall(cellX, cellY) || gridManager.isOccupied(cellX, cellY));
                gridManager.setOccupied(cellX, cellY);
                Enemy enemy = new Enemy(cellX * CELL_SIZE, cellY * CELL_SIZE);
                enemy.setSpeed(575 - (n / 3) * 75);
                enemies.add(enemy);
            }
        }
        return enemies;
    }

    public List<Life> createLives(int n){
        Random random = new Random();
        ArrayList<Life> lives = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int cellX, cellY;
            do {
                cellX = random.nextInt(gridManager.getGrid().length - 2) + 1;
                cellY = random.nextInt(gridManager.getGrid()[0].length - 2) + 1;
            }
            while (gridManager.isWall(cellX, cellY)||gridManager.isOccupied(cellX, cellY));
            gridManager.setOccupied(cellX, cellY);
            lives.add(new Life(cellX * CELL_SIZE, cellY * CELL_SIZE));
        }
        return lives;
    }

    public List<Key> createKeys(int n){
        Random random = new Random();
        ArrayList<Key> keys = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int cellX, cellY;
            do {
                cellX = random.nextInt(gridManager.getGrid().length - 2) + 1;
                cellY = random.nextInt(gridManager.getGrid()[0].length - 2) + 1;
            }
            while (gridManager.isWall(cellX, cellY)||gridManager.isOccupied(cellX, cellY));
            gridManager.setOccupied(cellX, cellY);
            keys.add(new Key(cellX * CELL_SIZE, cellY * CELL_SIZE));
        }
        return keys;
    }

    public List<Wall> createWalls() {
        List<Wall> walls = new ArrayList<>();
        for (int i = 0; i < gridManager.getGrid().length; i++) {
            for (int j = 0; j < gridManager.getGrid()[i].length; j++) {
                if (gridManager.getGrid()[i][j].isWall()) {
                    Position startPos = gridManager.getGrid()[i][j].getPosition();
                    walls.add(new Wall(startPos));
                }
            }
        }
        return walls;
    }


}
