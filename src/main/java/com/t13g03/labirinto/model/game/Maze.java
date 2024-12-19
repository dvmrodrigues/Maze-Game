package com.t13g03.labirinto.model.game;

import com.t13g03.labirinto.model.Cell;
import com.t13g03.labirinto.model.Position;
import com.t13g03.labirinto.model.game.elements.*;

import java.util.List;

import static com.t13g03.labirinto.model.Cell.CELL_SIZE;


public class Maze {
   private final GridManager gridManager;
   private final MazeLoader mazeLoader;

    private Player player;
    private Gate gate;
    private List<Boost> boost;
    private List<Enemy> enemies;
    private List<Key> keys;
    private List<Life> lives;
    private List<Wall> walls;
    private int level;



    public Maze(int height, int width, int level){
        this.level = level;
        this.gridManager = new GridManager(height, width);
        this.gridManager.readGridFromFile(level);
        this.mazeLoader = new MazeLoader(gridManager);
        this.walls = mazeLoader.createWalls();
        this.enemies = mazeLoader.createEnemies(3*level);
        this.keys = mazeLoader.createKeys(3*level);
        this.player = mazeLoader.createPlayer();
        this.gate = mazeLoader.createGate();
        this.lives = mazeLoader.createLives(3*level);
        this.boost = mazeLoader.createBoost();
    }


    public int getLevel(){
        return level;
    }

    public Player getPlayer(){
        return player;
    }

    public List<Boost> getBoost(){
        return boost;
    }

    public Gate getGate(){
        return gate;
    }

    public List<Wall> getWalls() {
        return walls;
    }

    public List<Key> getKeys() {
        return keys;
    }

    public List<Enemy> getEnemies() {
        return enemies;
    }

    public List<Life> getLives() {
        return lives;
    }

    public boolean isOccupied(Position position, Type type) {
        int leftX = position.getPosX() / CELL_SIZE;
        int rightX = (position.getPosX() + CELL_SIZE - 1) / CELL_SIZE;
        int topY = position.getPosY() / CELL_SIZE;
        int bottomY = (position.getPosY() + CELL_SIZE - 1) / CELL_SIZE;

        switch (type) {
            case WALL:
                return gridManager.getGrid()[topY][leftX].isWall() || gridManager.getGrid()[topY][rightX].isWall()
                        || gridManager.getGrid()[bottomY][leftX].isWall() || gridManager.getGrid()[bottomY][rightX].isWall();
            case ENEMY:
                return enemies.stream().anyMatch(enemy -> enemy.getPosition().equals(position));
            case LIFE:
                return lives.stream().anyMatch(life -> life.getPosition().equals(position));
            case KEY:
                return keys.stream().anyMatch(key -> key.getPosition().equals(position));
            case GATE:
                return gate.getPosition().equals(position);
            case BOOST:
                return boost.stream().anyMatch(boost -> boost.getPosition().equals(position));
            default:
                return false;
        }
    }
    public enum Type {
        WALL,
        ENEMY,
        LIFE,
        KEY,
        GATE,
        BOOST
    }
    }






