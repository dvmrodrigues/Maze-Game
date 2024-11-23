package com.t13g03.labirinto;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import com.googlecode.lanterna.terminal.swing.AWTTerminalFontConfiguration;
import com.t13g03.labirinto.model.Enemy;
import com.t13g03.labirinto.model.MazeBuilder;
import com.t13g03.labirinto.model.Player;
import com.t13g03.labirinto.model.Wall;
import com.t13g03.labirinto.viewer.EnemyViewer;
import com.t13g03.labirinto.viewer.PlayerViewer;
import com.t13g03.labirinto.viewer.WallViewer;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class Game {
    private Screen screen;
    private MazeBuilder maze;
    private Player player;
    private PlayerViewer playerViewer;
    private List<Enemy> enemies;
    private EnemyViewer enemyViewer;
    private List<Wall> walls;
    private WallViewer wallViewer;

    public Game() throws IOException, URISyntaxException, NullPointerException, FontFormatException {
        URL resource = getClass().getClassLoader().getResource("square.ttf");
        File fontFile = new File(resource.toURI());
        Font font = Font.createFont(Font.TRUETYPE_FONT, fontFile);
        Font newFont = font.deriveFont(Font.PLAIN, 12);
        AWTTerminalFontConfiguration cfg = AWTTerminalFontConfiguration.newInstance(newFont);
        Terminal terminal = new DefaultTerminalFactory().setInitialTerminalSize(new TerminalSize(61, 61)).setTerminalEmulatorFontConfiguration(cfg).setForceAWTOverSwing(true).setTerminalEmulatorTitle("Maze Game").createTerminal();
        screen = new TerminalScreen(terminal);
        screen.setCursorPosition(null);
        screen.startScreen();
        screen.doResizeIfNecessary();

        this.maze = new MazeBuilder(61, 61);
        this.walls = maze.getWalls();
        this.wallViewer = new WallViewer();
        this.player = new Player(10, 10);
        this.playerViewer = new PlayerViewer();
        this.enemies = new ArrayList<>();
        this.enemyViewer = new EnemyViewer();

    }

    public void run() {
        try {
            while (true) {
                draw();
                KeyStroke key = screen.readInput();
                if (key.getKeyType() == KeyType.Character && key.getCharacter() == 'q') {
                    screen.close();
                    break;
                }
                if (key.getKeyType() == KeyType.EOF) {
                    screen.close();
                    break;
                }

            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void draw() throws IOException {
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

