package com.t13g03.labirinto;

public class Position {
    private int posX;
    private int posY;

    //Construtor
    public Position(int posX, int posY){
        this.posX = posX;
        this.posY = posY;
    }

    // Getters
    public int getposX() { return posX; }
    public int getposY() { return posY; }

    //Setters
    public int setposX(int posX) { return this.posX = posX; }
    public int setposY(int posY) { return this.posY = posY; }
}
