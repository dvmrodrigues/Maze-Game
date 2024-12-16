package com.t13g03.labirinto.states;

import com.t13g03.labirinto.controller.Controller;
import com.t13g03.labirinto.controller.MazeController;
import com.t13g03.labirinto.model.Maze;
import com.t13g03.labirinto.viewer.MazeViewer;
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
}
