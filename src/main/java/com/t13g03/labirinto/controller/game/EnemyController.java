package com.t13g03.labirinto.controller.game;

import com.t13g03.labirinto.Game;
import com.t13g03.labirinto.controller.Controller;
import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.game.elements.Enemy;
import com.t13g03.labirinto.model.game.Maze;
import com.t13g03.labirinto.model.Position;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class EnemyController extends Controller<Maze> {
    private final Random random = new Random();
    public EnemyController(Maze maze) {
        super(maze);
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) {
        for (Enemy enemy : getModel().getEnemies()) {
            moveEnemy(enemy, time);
        }
    }

    private void moveEnemy(Enemy enemy, long time) {
        List<Position> possibleMoves = getPossibleMoves(enemy);

        if (possibleMoves.isEmpty()) return;

        Position bestMove = getBestMove(enemy, possibleMoves);

        enemy.setPosition(bestMove);

        if (bestMove.equals(getModel().getPlayer().getPosition())) {
            getModel().getPlayer().decreaseLifeCounter();
        }
    }

    private List<Position> getPossibleMoves(Enemy enemy) {
        List<Position> possibleMoves = new ArrayList<>();

        Position currentPos = enemy.getPosition();
        if (!getModel().isOccupied(currentPos.getUp(), Maze.Type.WALL)) {
            possibleMoves.add(currentPos.getUp());
        }
        if (!getModel().isOccupied(currentPos.getDown(), Maze.Type.WALL)) {
            possibleMoves.add(currentPos.getDown());
        }
        if (!getModel().isOccupied(currentPos.getLeft(), Maze.Type.WALL)) {
            possibleMoves.add(currentPos.getLeft());
        }
        if (!getModel().isOccupied(currentPos.getRight(), Maze.Type.WALL)) {
            possibleMoves.add(currentPos.getRight());
        }

        return possibleMoves;
    }

    private Position getBestMove(Enemy enemy, List<Position> possibleMoves) {
        Position bestMove = possibleMoves.get(0);
        int minDistance = Integer.MAX_VALUE;

        Position playerPosition = getModel().getPlayer().getPosition();
        
        for (Position move : possibleMoves) {
            int distance = move.manhattanDistance(playerPosition);
            if (distance < minDistance) {
                minDistance = distance;
                bestMove = move;
            }
        }

        return bestMove;
    }
}