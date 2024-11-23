package com.t13g03.labirinto.model;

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

    //Setters
    public int setPosX(int posX) { return this.posX = posX; }
    public int setPosY(int posY) { return this.posY = posY; }
}
