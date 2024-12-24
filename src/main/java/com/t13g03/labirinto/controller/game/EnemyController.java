package com.t13g03.labirinto.controller.game;

import com.t13g03.labirinto.Game;
import com.t13g03.labirinto.controller.Controller;
import com.t13g03.labirinto.controller.sound.SoundManager;
import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.game.elements.Enemy;
import com.t13g03.labirinto.model.game.Maze;
import com.t13g03.labirinto.model.Position;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class EnemyController extends Controller<Maze> {

    private final Random random = new Random();
    private long lastMovement;

    public EnemyController(Maze maze) {
        super(maze);
    }

    @Override
    public void step(Game game, GUI.ACTION action, long time) {
        if (time - lastMovement > getModel().getEnemies().get(0).getSpeed()) {
            for (Enemy enemy : getModel().getEnemies()) {
                Position enemyPosition = enemy.getPosition();
                Position playerPosition = getModel().getPlayer().getPosition();
                int distance = enemyPosition.manhattanDistance(playerPosition);

                if (distance < 150) {
                    chasePlayer(enemy);
                } else {
                    patrol(enemy);
                }
            }
            this.lastMovement = time;
        }
    }

    private void chasePlayer(Enemy enemy) {
        List<Position> possibleMoves = getPossibleMoves(enemy);

        if (possibleMoves.isEmpty()) return;
        Position bestMove = getBestMove(enemy, possibleMoves);

        enemy.setPosition(bestMove);

        if (bestMove.equals(getModel().getPlayer().getPosition())) {
            SoundManager.getSoundManager().playSound("playerhit");
            getModel().getPlayer().decreaseLifeCounter();
        }
    }

    private void patrol(Enemy enemy) {
        if (enemy.getDir() == -1) enemy.setDir(random.nextInt(4));
        Position newPosition;
        do {
            newPosition = enemy.getPosition().getNextPosition(enemy.getDir());
            if (getModel().isOccupied(newPosition, Maze.CellType.WALL)) {
                enemy.setDir(random.nextInt(4));
            }
        }
        while (getModel().isOccupied(newPosition, Maze.CellType.WALL)|| getModel().isOccupied(newPosition, Maze.CellType.GATE));

        enemy.setPosition(newPosition);
    }

    private List<Position> getPossibleMoves(Enemy enemy) {
        List<Position> possibleMoves = new ArrayList<>();

        Position currentPos = enemy.getPosition();
        if (!getModel().isOccupied(currentPos.getUp(), Maze.CellType.WALL)&&!getModel().isOccupied(currentPos.getUp(), Maze.CellType.GATE)&& currentPos.getUp() != null) {
            possibleMoves.add(currentPos.getUp());
        }
        if (!getModel().isOccupied(currentPos.getDown(), Maze.CellType.WALL)&&!getModel().isOccupied(currentPos.getDown(), Maze.CellType.GATE)&& currentPos.getDown() != null) {
            possibleMoves.add(currentPos.getDown());
        }
        if (!getModel().isOccupied(currentPos.getLeft(), Maze.CellType.WALL)&&!getModel().isOccupied(currentPos.getLeft(), Maze.CellType.GATE)&& currentPos.getLeft() != null) {
            possibleMoves.add(currentPos.getLeft());
        }
        if (!getModel().isOccupied(currentPos.getRight(), Maze.CellType.WALL)&&!getModel().isOccupied(currentPos.getRight(), Maze.CellType.GATE)&& currentPos.getRight() != null) {
            possibleMoves.add(currentPos.getRight());
        }

        return possibleMoves;
    }

    public Position getBestMove(Enemy enemy, List<Position> possibleMoves) {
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