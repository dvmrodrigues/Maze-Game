package com.t13g03.labirinto.controller.game;

import com.t13g03.labirinto.Game;
import com.t13g03.labirinto.controller.Controller;
import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.game.Maze;
import com.t13g03.labirinto.model.Position;

public class PlayerController extends Controller<Maze> {
    public PlayerController(Maze maze) {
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
            if (getModel().isOccupiedByEnemy(position)) { getModel().getPlayer().decreaseLifeCounter(); }
            if (getModel().isOccupiedByLife(position)) {
                getModel().getPlayer().increaseLifeCounter();
                removeKeyAtPosition(position);
            }
            if (getModel().isOccupiedByKey(position)) {
                getModel().getPlayer().increaseKeyCounter();
                removeKeyAtPosition(position);
            }
        }
    }

    private void removeLifeAtPosition(Position position) {
        getModel().getLives().removeIf(life -> life.getPosition().equals(position));
    }

    private void removeKeyAtPosition(Position position) {
        getModel().getKeys().removeIf(key -> key.getPosition().equals(position));
    }


    @Override
    public void step(Game game, GUI.ACTION action, long time) {
        switch (action) {
            case UP -> movePlayerUp();
            case DOWN -> movePlayerDown();
            case LEFT -> movePlayerLeft();
            case RIGHT -> movePlayerRight();
            default -> {}
        }
    }
}