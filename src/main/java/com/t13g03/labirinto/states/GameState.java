package com.t13g03.labirinto.states;

import com.t13g03.labirinto.controller.Controller;
import com.t13g03.labirinto.controller.game.MazeController;
import com.t13g03.labirinto.model.game.Maze;
import com.t13g03.labirinto.viewer.game.MazeViewer;
import com.t13g03.labirinto.viewer.Viewer;

public class GameState extends State<Maze> {
    public GameState(Maze maze) {
        super(maze);
    }

    @Override
    protected Viewer<Maze> getViewer() {
        return new MazeViewer();
    }

    @Override
    protected Controller<Maze> getController() {
        return new MazeController(getModel());
    }

    public Maze getMaze() {
        return getModel();
    }
}
