package com.t13g03.labirinto.model;

import com.t13g03.labirinto.model.game.Maze;

public class Cell {
    private Position position;
    private boolean isWall;
    private boolean isEnemy;
    private boolean isLife;
    private boolean isKey;
    private boolean isOccupied;
    public static final int CELL_SIZE = 10;

    public Cell(Position position){
        this.position = position;
        this.isWall = false; //default
        this.isEnemy = false;
        this.isLife = false;
        this.isKey = false;
        this.isOccupied = false;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public boolean isWall() {
        return isWall;
    }

    public void setWall(boolean isWall){
        this.isWall = isWall;
    }

    public boolean isEnemy() {
        return isEnemy;
    }

    public void setEnemy(boolean isEnemy){
        this.isEnemy = isEnemy;
    }

    public boolean isLife() {
        return isLife;
    }

    public void setLife(boolean isLife){
        this.isLife = isLife;
    }

    public boolean isKey() {
        return isKey;
    }

    public void setKey(boolean isKey){
        this.isKey = isKey;
    }

    public boolean isOccupied(){
        return isOccupied;}

    public void setOccupied(boolean isOccupied){
        this.isOccupied = isOccupied;

    }
}
