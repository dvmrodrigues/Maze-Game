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
import org.w3c.dom.Text;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;

public class Game{
    private Screen screen;
    private Maze maze;
    private Player player;

    public Game() throws IOException, URISyntaxException,NullPointerException, FontFormatException {
        URL resource = getClass().getClassLoader().getResource("square.ttf");
        File fontFile = new File(resource.toURI());
        DefaultTerminalFactory factory = new DefaultTerminalFactory();
        Font font =  Font.createFont(Font.TRUETYPE_FONT, fontFile);
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        ge.registerFont(font);
        Font newfont = font.deriveFont(Font.PLAIN, 16);
        AWTTerminalFontConfiguration cfg = AWTTerminalFontConfiguration.newInstance(newfont);
        Terminal terminal = new DefaultTerminalFactory().setInitialTerminalSize(new TerminalSize(40, 20)).setTerminalEmulatorFontConfiguration(cfg).setForceAWTOverSwing(true).createTerminal();
        screen = new TerminalScreen(terminal);
        screen.setCursorPosition(null);
        screen.startScreen();
        screen.doResizeIfNecessary();

        this.maze = new Maze(20,40);
        this.player = new Player(10, 10);
    }

    private void draw() throws IOException{
        screen.clear();
        maze.draw(screen.newTextGraphics());
        screen.refresh();
    }
    public void run(){
        try{
            while(true){
                draw();
                KeyStroke key = screen.readInput();
                if (key.getKeyType() == KeyType.Character && key.getCharacter() == ('q')) {
                    screen.close();
                    break;
                }
                if (key.getKeyType() == KeyType.EOF){
                    screen.close();
                    break;}
            }
        }
        catch(IOException e){
            e.printStackTrace();
        }
    }

}
