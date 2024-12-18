package com.t13g03.labirinto.model.game.elements;

public class Gate extends Element {
    private boolean isOpen;
    //Constructor
    public Gate(int posX, int posY) { super(posX, posY); this.isOpen = false; }

    public void setOpen(boolean open) {
        isOpen = open;
    }

    public boolean isOpen() {
        return isOpen;
    }
}

