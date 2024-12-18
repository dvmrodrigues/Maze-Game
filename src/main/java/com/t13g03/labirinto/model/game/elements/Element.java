package com.t13g03.labirinto.model.game.elements;


import com.t13g03.labirinto.model.Position;

public abstract class Element {
    protected Position position;

    public Element(int posX, int posY) { this.position = new Position(posX, posY);}

    public Position getPosition() { return position; }

    public void setPosition(Position position) { this.position = position; }

}
