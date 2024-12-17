package com.t13g03.labirinto.model.game;


public class Player extends Element {
    private int lifeCounter;
    private int keyCounter;

    //Constructor
    public Player(int posX, int posY) {
        super(posX, posY);
        this.lifeCounter = 3;
        this.keyCounter = 0;
    }

    public void decreaseLifeCounter() {
        this.lifeCounter--;
    }

    public void increaseLifeCounter() {
        this.lifeCounter++;
    }

    public int getLifeCounter() {
        return lifeCounter;
    }

    public void increaseKeyCounter() {
        this.keyCounter++;
    }

    public int getKeyCounter() {
        return keyCounter;
    }
}
