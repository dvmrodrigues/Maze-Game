package com.t13g03.labirinto.controller;

import com.t13g03.labirinto.gui.GUI;

public abstract class Controller<T>{
    private final T model;

    public Controller(T model){
        this.model = model;
    }
    public T getModel() {
        return model;
    }

    public static void control(GUI.ACTION action,PlayerController playerController) {
        switch (action) {
            case UP -> playerController.movePlayerUp();
            case DOWN -> playerController.movePlayerDown();
            case LEFT -> playerController.movePlayerLeft();
            case RIGHT -> playerController.movePlayerRight();
            case QUIT -> System.exit(0);
            default -> {
            }
        }
    }
}
