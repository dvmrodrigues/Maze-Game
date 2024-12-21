package com.t13g03.labirinto.controller.game;

import com.t13g03.labirinto.Game;
import com.t13g03.labirinto.controller.Controller;
import com.t13g03.labirinto.controller.sound.SoundManager;
import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.game.Maze;
import com.t13g03.labirinto.model.Position;

public class PlayerController extends Controller<Maze> {
    private long lastMovement;

    public PlayerController(Maze maze) {
        super(maze);
    }

    public void movePlayerLeft() {
        movePlayer(getModel().getPlayer().getPosition().getLeftPlayer(getModel().getPlayer().getMovementDistance()));
    }

    public void movePlayerRight() {
        movePlayer(getModel().getPlayer().getPosition().getRightPlayer(getModel().getPlayer().getMovementDistance()));
    }

    public void movePlayerUp() {
        movePlayer(getModel().getPlayer().getPosition().getUpPlayer(getModel().getPlayer().getMovementDistance()));
    }

    public void movePlayerDown() {
        movePlayer(getModel().getPlayer().getPosition().getDownPlayer(getModel().getPlayer().getMovementDistance()));
    }

    private void movePlayer(Position position) {
        if((!getModel().getGate().isOpen()) && getModel().isOccupied(position, Maze.CellType.GATE)){return;}
        if ((!getModel().isOccupied(position, Maze.CellType.WALL))) {
            System.out.println(getModel().getGate().isOpen());
            System.out.println(getModel().isOccupied(position, Maze.CellType.GATE));
            getModel().getPlayer().setPosition(position);
            if (getModel().isOccupied(position, Maze.CellType.ENEMY)) {
                SoundManager.getSoundManager().playSound("playerhit");
                getModel().getPlayer().decreaseLifeCounter();
            }
            if (getModel().isOccupied(position, Maze.CellType.LIFE)) {
                SoundManager.getSoundManager().playSound("lifesound");
                getModel().getPlayer().increaseLifeCounter();
                removeLifeAtPosition(position);
                getModel().getPlayer().setSpeed(1);
            }
            if (getModel().isOccupied(position, Maze.CellType.BOOST)) {
                SoundManager.getSoundManager().playSound("boostsound");
                getModel().getPlayer().increaseSpeed();
                removeBoostAtPosition(position);
            }
            if (getModel().isOccupied(position, Maze.CellType.KEY)) {
                SoundManager.getSoundManager().playSound("keysound");
                getModel().getPlayer().increaseKeyCounter();
                removeKeyAtPosition(position);
                getModel().getPlayer().setSpeed(1);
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