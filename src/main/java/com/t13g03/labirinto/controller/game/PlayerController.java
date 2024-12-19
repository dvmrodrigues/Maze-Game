package com.t13g03.labirinto.controller.game;

import com.t13g03.labirinto.Game;
import com.t13g03.labirinto.controller.Controller;
import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.game.Maze;
import com.t13g03.labirinto.model.Position;

public class PlayerController extends Controller<Maze> {
    private long lastMovement;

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

    private void movePlayer(Position position) {
        if (!(getModel().isOccupied(position, Maze.Type.WALL))) {
            getModel().getPlayer().setPosition(position);
            if (getModel().isOccupied(position, Maze.Type.ENEMY)) { getModel().getPlayer().decreaseLifeCounter(); }
            if (getModel().isOccupied(position, Maze.Type.LIFE)) {
                getModel().getPlayer().increaseLifeCounter();
                removeLifeAtPosition(position);
            }
            if (getModel().isOccupied(position, Maze.Type.BOOST)) {
                getModel().getPlayer().increaseSpeed();
                removeBoostAtPosition(position);
            }
            if (getModel().isOccupied(position, Maze.Type.KEY)) {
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

    private void removeBoostAtPosition(Position position) {
        getModel().getBoost().removeIf(boost -> boost.getPosition().equals(position));
    }


    @Override
    public void step(Game game, GUI.ACTION action, long time) {
        if (time - lastMovement > getModel().getPlayer().getSpeed()) {
            switch (action) {
                case UP -> movePlayerUp();
                case DOWN -> movePlayerDown();
                case LEFT -> movePlayerLeft();
                case RIGHT -> movePlayerRight();
                default -> {
                }
            }
        }
    }
}