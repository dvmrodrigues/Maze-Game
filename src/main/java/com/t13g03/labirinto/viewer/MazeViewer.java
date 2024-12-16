package com.t13g03.labirinto.viewer;

import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.*;

import java.io.IOException;

public class MazeViewer extends Viewer<MazeBuilder> {
    private PlayerViewer playerViewer;
    private WallViewer wallViewer;
    private EnemyViewer enemyViewer;
    private LifeViewer lifeViewer;
    private KeyViewer keyViewer;
    private GateViewer gateViewer;

    public MazeViewer() {
        this.playerViewer = new PlayerViewer();
        this.wallViewer = new WallViewer();
        this.enemyViewer = new EnemyViewer();
        this.keyViewer = new KeyViewer();
        this.lifeViewer = new LifeViewer();
        this.gateViewer = new GateViewer();
    }

    @Override
    public void render(GUI gui, MazeBuilder maze) throws IOException {
        gui.clear();

        for (Wall wall : maze.getWalls()) {
            wallViewer.draw(wall, gui);
        }

        gateViewer.draw(maze.getGate(), gui);

        for (Enemy enemy : maze.getEnemies()) {
            enemyViewer.draw(enemy, gui);
        }

        for (Key key : maze.getKeys()) {
            keyViewer.draw(key, gui);
        }

        for (Life life : maze.getLives()) {
            lifeViewer.draw(life, gui);
        }
        playerViewer.draw(maze.getPlayer(), gui); // maybe we should draw the player last

        gui.refresh();
    }
}
