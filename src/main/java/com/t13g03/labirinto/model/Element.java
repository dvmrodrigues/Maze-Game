package com.t13g03.labirinto.model;


public abstract class Element {
    protected Position position;

    public Element(int posX, int posY) { this.position = new Position(posX, posY);}

    public Position getPosition() { return position; }

    public void setPosition(Position position) { this.position = position; }

}
