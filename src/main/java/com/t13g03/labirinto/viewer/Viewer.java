package com.t13g03.labirinto.viewer;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import com.t13g03.labirinto.model.Enemy;
import com.t13g03.labirinto.model.Player;
import com.t13g03.labirinto.model.Wall;

import java.io.IOException;
import java.util.List;
public class Viewer {
        private PlayerViewer playerViewer;
        private WallViewer wallViewer;
        private  EnemyViewer enemyViewer;

        public Viewer() {
            this.playerViewer = new PlayerViewer();
            this.wallViewer = new WallViewer();
            this.enemyViewer = new EnemyViewer();
        }

        public void render(Screen screen, Player player, List<Wall> walls, List<Enemy> enemies) throws IOException {
            TextGraphics graphics = screen.newTextGraphics();
            screen.clear();

            for (Wall wall : walls) {
                wallViewer.draw(wall, graphics);
            }

            playerViewer.draw(player, graphics);

            for (Enemy enemy : enemies) {
                enemyViewer.draw(enemy, graphics);
            }

            screen.refresh();
        }
    }

