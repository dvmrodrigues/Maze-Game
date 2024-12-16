package com.t13g03.labirinto.controller;

import com.t13g03.labirinto.Game;
import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.MazeBuilder;
import com.t13g03.labirinto.model.Position;

public class PlayerController extends Controller<MazeBuilder> {
    public PlayerController(MazeBuilder maze) {
        super(maze);
    }

    public void movePlayerLeft() {
        movePlayer(getModel().getPlayer().getPosition().getLeft());
    }

    public void movePlayerRight() {
        movePlayer(getModel().getPlayer().getPosition().getRight());
    }

    public void movePlayerUp() {
        movePlayer(getModel().getPlayer().getPosition().getUp());
    }

    public void movePlayerDown() {
        movePlayer(getModel().getPlayer().getPosition().getDown());
    }

    private void movePlayer(Position position) { //moveplayer
        if (!(getModel().isOccupiedByWall(position))) {
            getModel().getPlayer().setPosition(position);
        }
    }

    @Override
    public void step( GUI.ACTION action, long time) {
        switch (action) {
            case UP -> movePlayerUp();
            case DOWN -> movePlayerDown();
            case LEFT -> movePlayerLeft();
            case RIGHT -> movePlayerRight();
            default -> {}
        }
    }
}
