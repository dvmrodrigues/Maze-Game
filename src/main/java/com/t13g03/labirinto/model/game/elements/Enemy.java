package com.t13g03.labirinto.model.game.elements;


public class Enemy extends Element {
    private int dir;
    public Enemy(int posX, int posY) {
        super(posX, posY);
        this.dir = -1;// Null direction
    }

    public int getDir() {
        return dir;
    }

    public void setDir(int dir) {
        this.dir = dir;
    }
}