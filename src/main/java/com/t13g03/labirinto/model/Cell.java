package com.t13g03.labirinto.model;

public class Cell {
    private Position position;
    private boolean isWall;

    public Cell(Position position){
        this.position = position;
        this.isWall = false; //default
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
}
