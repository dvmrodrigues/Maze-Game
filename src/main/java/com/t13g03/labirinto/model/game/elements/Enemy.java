package com.t13g03.labirinto.model.game.elements;


public class Enemy extends Element {
    private int dir;
    private int speed;

    public Enemy(int posX, int posY) {
        super(posX, posY);
        this.dir = -1; // Null direction
        this.speed = 500;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) { this.speed = speed; }

    public int getDir() {
        return dir;
    }

    public void setDir(int dir) {
        this.dir = dir;
    }
}