package com.t13g03.labirinto.controller.game;

import com.t13g03.labirinto.controller.Controller;
import com.t13g03.labirinto.model.game.Maze;

public abstract class GameController extends Controller<Maze> {
    public GameController(Maze maze) {
        super(maze);
    }
}