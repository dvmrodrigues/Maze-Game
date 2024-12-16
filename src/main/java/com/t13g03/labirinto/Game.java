package com.t13g03.labirinto;

import com.t13g03.labirinto.controller.EnemyController;
import com.t13g03.labirinto.controller.PlayerController;
import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.gui.LanternaGUI;
import com.t13g03.labirinto.model.LoaderMazeBuilder;
import com.t13g03.labirinto.model.Maze;
import com.t13g03.labirinto.viewer.MazeViewer;
import com.t13g03.labirinto.viewer.Viewer;
import java.awt.*;
import java.io.IOException;
import java.net.URISyntaxException;

public class Game {
    private Maze maze;
    private Viewer renderer;
    private LanternaGUI gui;
    private PlayerController playerController;
    private EnemyController enemyController;

    public Game() throws IOException, URISyntaxException, NullPointerException, FontFormatException {
        this.gui = new LanternaGUI(310,310);
        LoaderMazeBuilder builder = new LoaderMazeBuilder(310, 310);
        this.maze = builder.createMaze();
        this.renderer = new MazeViewer();
        this.playerController = new PlayerController(maze);
        this.enemyController = new EnemyController(maze);
    }

    public void run() throws IOException {
        try {
            long lastTime = System.currentTimeMillis();
            int frameDelay = 20;

            while (true) {
                long currentTime = System.currentTimeMillis();
                long elapsedTime = currentTime - lastTime;

                if (elapsedTime >= frameDelay) {
                    renderer.render(gui, maze);
                    GUI.ACTION action = gui.getAction();


                    playerController.step(action, elapsedTime);
                    enemyController.step(action, elapsedTime);

                    lastTime = currentTime;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            gui.close();
        }
    }
}