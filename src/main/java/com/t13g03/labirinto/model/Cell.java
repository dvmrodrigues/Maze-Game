package com.t13g03.labirinto.model;

public class Cell {
    private Position position;
    private boolean isWall;
    private boolean isOccupied;
    protected static final int CELL_SIZE = 10;

    public Cell(Position position){
        this.position = position;
        this.isWall = false; //default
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

    public boolean isOccupied(){
        return isOccupied;}

    public void setOccupied(boolean isOccupied){
        this.isOccupied = isOccupied;

    }
}
