package com.t13g03.labirinto;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t13g03.labirinto.controller.Controller;
import com.t13g03.labirinto.controller.EnemyController;
import com.t13g03.labirinto.controller.PlayerController;
import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.gui.LanternaGUI;
import com.t13g03.labirinto.model.MazeBuilder;
import com.t13g03.labirinto.viewer.Viewer;
import java.awt.*;
import java.io.IOException;
import java.net.URISyntaxException;

public class Game {
    private MazeBuilder maze;
    private Viewer renderer;
    private LanternaGUI gui;
    private PlayerController playerController;
    private EnemyController enemyController;

    public Game() throws IOException, URISyntaxException, NullPointerException, FontFormatException {
        this.gui = new LanternaGUI(310,310);
        this.maze = new MazeBuilder(310, 310);
        this.renderer = new Viewer();
        this.playerController = new PlayerController(maze);
        this.enemyController = new EnemyController(maze);
    }

    public void run() throws IOException {
        try {
            while (true) {
                renderer.render(gui, maze);
                GUI.ACTION action = gui.getAction();
                Controller.control(action,playerController);
                enemyController.moveEnemies();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        finally {
            gui.close();
        }
    }
}

