package com.t13g03.labirinto.viewer;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.Enemy;
import com.t13g03.labirinto.model.MazeBuilder;
import com.t13g03.labirinto.model.Wall;

import java.io.IOException;
public class Viewer {
        private PlayerViewer playerViewer;
        private WallViewer wallViewer;
        private  EnemyViewer enemyViewer;

        public Viewer() {
            this.playerViewer = new PlayerViewer();
            this.wallViewer = new WallViewer();
            this.enemyViewer = new EnemyViewer();
        }

        public void render(GUI gui, MazeBuilder maze) throws IOException {
            gui.clear();

            for (Wall wall : maze.getWalls()) {
                wallViewer.draw(wall, gui);
            }

            playerViewer.draw(maze.getPlayer(), gui);

            for (Enemy enemy : maze.getEnemies()) {
                enemyViewer.draw(enemy, gui);
            }

            gui.refresh();
        }
    }

