package com.t13g03.labirinto.model.game.elements;


public class Player extends Element {
    private int lifeCounter;
    private int keyCounter;
    private int speed;

    //Constructor
    public Player(int posX, int posY) {
        super(posX, posY);
        this.lifeCounter = 3;
        this.keyCounter = 0;
        this.speed = 1;
    }

    public void decreaseLifeCounter() {
        if (this.lifeCounter > 0) this.lifeCounter--; // parar o jogo quando o número de vidas chegar a zero
    }

    public void increaseLifeCounter() {
        if (this.lifeCounter < 3) this.lifeCounter++;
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

    public void increaseSpeed() {
        this.speed = 2;
    }

    public int getSpeed() { return speed; }

    public void setSpeed(int speed) { this.speed = speed; }

    public int getMovementDistance() {
        return this.speed * 5;
    }
}
