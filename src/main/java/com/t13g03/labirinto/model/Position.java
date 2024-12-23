package com.t13g03.labirinto.model;

import java.util.Objects;

public class Position {
    private int posX;
    private int posY;

    //Construtor
    public Position(int posX, int posY){
        this.posX = posX;
        this.posY = posY;
    }

    // Getters
    public int getPosX() { return posX; }
    public int getPosY() { return posY; }
    public Position getUp() { return new Position(posX, posY - 5); }
    public Position getDown() { return new Position(posX, posY + 5); }
    public Position getRight() { return new Position(posX + 5, posY); }
    public Position getLeft() { return new Position(posX - 5, posY); }
    public Position getUpPlayer(int distance) { return new Position(posX, posY - distance); }
    public Position getDownPlayer(int distance) { return new Position(posX, posY + distance); }
    public Position getRightPlayer(int distance) { return new Position(posX + distance, posY); }
    public Position getLeftPlayer(int distance) { return new Position(posX - distance, posY); }

    //Setters
    public int setPosX(int posX) { return this.posX = posX; }
    public int setPosY(int posY) { return this.posY = posY; }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        Position position = (Position) object;
        return posX == position.posX && posY == position.posY;
    }

    @Override
    public int hashCode() {
        return Objects.hash(posX, posY);
    }

    public Position getNextPosition(int dir){
        return switch (dir) {
            case 0 -> getDown();
            case 1 -> getLeft();
            case 2 -> getRight();
            default -> getUp();
        };
    }

    public int manhattanDistance(Position other) {
        return Math.abs(this.posX - other.posX) + Math.abs(this.posY - other.posY);
    }

}
