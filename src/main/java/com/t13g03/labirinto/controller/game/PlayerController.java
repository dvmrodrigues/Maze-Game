package com.t13g03.labirinto.controller.game;

import com.t13g03.labirinto.Game;
import com.t13g03.labirinto.controller.Controller;
import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.game.Maze;
import com.t13g03.labirinto.model.Position;
import com.t13g03.labirinto.model.sound.Sound;

public class PlayerController extends Controller<Maze> {
    private long lastMovement;
    private Sound playerHit;
    private Sound lifeSound;
    private Sound keySound;
    private Sound boostSound;

    public PlayerController(Maze maze) {
        super(maze);
        playerHit = new Sound("src/main/resources/sound/playerhit.wav");
        lifeSound = new Sound("src/main/resources/sound/lifesound.wav");
        keySound = new Sound("src/main/resources/sound/keysound.wav");
        boostSound = new Sound("src/main/resources/sound/boost.wav");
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
        if (!(getModel().isOccupied(position, Maze.Type.WALL))) {
            getModel().getPlayer().setPosition(position);
            if (getModel().isOccupied(position, Maze.Type.ENEMY)) {
                playerHit.play();
                getModel().getPlayer().decreaseLifeCounter();
            }
            if (getModel().isOccupied(position, Maze.Type.LIFE)) {
                lifeSound.play();
                getModel().getPlayer().increaseLifeCounter();
                removeLifeAtPosition(position);
                getModel().getPlayer().setSpeed(1); // quando apanha uma vida, a velocidade volta ao normal
            }
            if (getModel().isOccupied(position, Maze.Type.BOOST)) {
                boostSound.play();
                getModel().getPlayer().increaseSpeed();
                removeBoostAtPosition(position);
            }
            if (getModel().isOccupied(position, Maze.Type.KEY)) {
                keySound.play();
                getModel().getPlayer().increaseKeyCounter();
                removeKeyAtPosition(position);
                getModel().getPlayer().setSpeed(1); // quando apanha uma chave, a velocidade volta ao normal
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