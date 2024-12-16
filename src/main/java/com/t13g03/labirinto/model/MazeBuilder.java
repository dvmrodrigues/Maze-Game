package com.t13g03.labirinto.model;

import java.util.List;


public abstract class MazeBuilder {
    public Maze createMaze() {
        Maze maze = new Maze(getHeight(), getWidth());
        maze.setEnemies(createEnemies());
        maze.setPlayer(createPlayer());
        maze.setWalls(createWalls());
        maze.setLives(createLives());
        maze.setKeys(createKeys());
        maze.setGate(createGate());
        return maze;
    }

    protected abstract int getWidth();
    protected abstract int getHeight();
    protected abstract Player createPlayer();
    protected abstract List<Enemy> createEnemies();
    protected abstract List<Wall> createWalls();
    protected abstract List<Life> createLives();
    protected abstract List<Key> createKeys();
    protected abstract Gate createGate();
}