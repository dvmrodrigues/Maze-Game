package com.t13g03.labirinto.model;

import java.util.List;

public class Wall{
    private Position startingPos;
    private Position endingPos;

    public Wall(Position startingPos, Position endingPos){
        this.startingPos = startingPos;
        this.endingPos = endingPos;
    }

    public Position getStartingPos() {
        return startingPos;
    }

    public Position getEndingPos() {
        return endingPos;
    }

    public void setEndingPos(Position endingPos) {
        this.endingPos = endingPos;
    }

    public void setStartingPos(Position startingPos) {
        this.startingPos = startingPos;
    }


}
