package com.t13g03.labirinto;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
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

    public Game() throws IOException, URISyntaxException, NullPointerException, FontFormatException {
        this.gui = new LanternaGUI(310,210);
        this.maze = new MazeBuilder(310, 210);
        this.renderer = new Viewer();
    }

    public void run() {
        try {
            while (true) {
                renderer.render(gui, maze);
                KeyStroke key = gui.getScreen().readInput();
                if (key.getKeyType() == KeyType.Character && key.getCharacter() == 'q') {
                    gui.close();
                    break;
                }
                if (key.getKeyType() == KeyType.EOF) {
                    gui.close();
                    break;
                }

            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

