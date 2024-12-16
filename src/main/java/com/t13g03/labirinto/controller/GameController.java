package com.t13g03.labirinto.controller;

import com.t13g03.labirinto.model.Maze;

public abstract class GameController extends Controller<Maze> {
    public GameController(Maze maze) {
        super(maze);
    }
}
