package com.t13g03.labirinto.gui;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import com.googlecode.lanterna.terminal.swing.AWTTerminalFontConfiguration;
import com.googlecode.lanterna.terminal.swing.AWTTerminalFrame;
import com.t13g03.labirinto.model.Cell;
import com.t13g03.labirinto.model.Position;
import com.t13g03.labirinto.viewer.Sprite;

import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.List;

public class LanternaGUI implements GUI{
    private Screen screen;
    private Sprite playerSprite;
    private Sprite enemySprite;
    private Sprite keySprite;
    private Sprite lifeSprite;
    private Sprite lifeCounterSprite;
    private Sprite gateSprite;
    private Sprite logoSprite;
    private Sprite startSprite;
    private Sprite instructionsSprite;
    private Sprite howToPlaySprite;
    private Sprite startSelectedSprite;
    private Sprite instructionsSelectedSprite;
    private Sprite exitSelectedSprite;
    private Sprite exitSprite;
    private Sprite baseBoardSprite;
    private Sprite numberOneSprite;
    private Sprite numberTwoSprite;
    private Sprite numberThreeSprite;
    private Sprite gameOverSprite;
    private Sprite startAgainSprite;
    private Sprite startAgainSelectedSprite;
    private Sprite levelPassedSprite;
    private Sprite continueSprite;
    private Sprite continueSelectedSprite;
    private Sprite openGateSprite;
    private Sprite boostSprite;
    private Sprite youWinSprite;
    private Sprite returnToMenuSprite;

    private GameKeyListener keyListener;

    public LanternaGUI(int width, int height) throws IOException, FontFormatException, URISyntaxException{
        AWTTerminalFontConfiguration fontConfig = loadSquareFont();
        Terminal terminal = createTerminal(width, height, fontConfig);
        this.screen = createScreen(terminal);

        playerSprite = new Sprite("src/main/resources/elements/player2.png");
        enemySprite = new Sprite("src/main/resources/elements/enemy.png");
        keySprite = new Sprite("src/main/resources/elements/key.png");
        lifeSprite = new Sprite("src/main/resources/elements/life.png");
        lifeCounterSprite = new Sprite("src/main/resources/elements/life_counter.png");
        gateSprite = new Sprite("src/main/resources/elements/gate.png");
        logoSprite = new Sprite("src/main/resources/menu/logo_final.png");
        startSprite = new Sprite("src/main/resources/menu/start_white.png");
        instructionsSprite = new Sprite("src/main/resources/menu/rules_white.png");
        howToPlaySprite = new Sprite("src/main/resources/menu/howtoplay.png");
        startSelectedSprite = new Sprite("src/main/resources/menu/start_yellow.png");
        instructionsSelectedSprite = new Sprite("src/main/resources/menu/rules_yellow.png");
        exitSelectedSprite = new Sprite("src/main/resources/menu/exit_yellow.png");
        exitSprite = new Sprite("src/main/resources/menu/exit_white.png");
        baseBoardSprite = new Sprite("src/main/resources/elements/base_board.png");
        numberOneSprite = new Sprite("src/main/resources/elements/number_1.png");
        numberTwoSprite = new Sprite("src/main/resources/elements/number_2.png");
        numberThreeSprite = new Sprite("src/main/resources/elements/number_3.png");
        gameOverSprite = new Sprite("src/main/resources/menu/gameover.png");
        startAgainSprite = new Sprite("src/main/resources/menu/start_again_white.png");
        startAgainSelectedSprite = new Sprite("src/main/resources/menu/start_again_yellow.png");
        levelPassedSprite = new Sprite("src/main/resources/menu/level_passed.png");
        continueSprite = new Sprite("src/main/resources/menu/continue_white.png");
        continueSelectedSprite = new Sprite("src/main/resources/menu/continue_yellow.png");
        openGateSprite = new Sprite("src/main/resources/elements/openned_gate.png");
        boostSprite = new Sprite("src/main/resources/elements/boost.png");
        youWinSprite = new Sprite("src/main/resources/menu/you_win.png");
        returnToMenuSprite = new Sprite("src/main/resources/menu/return_to_menu.png");

        this.keyListener = new GameKeyListener();

        if (terminal instanceof AWTTerminalFrame) {
            AWTTerminalFrame frame = (AWTTerminalFrame) terminal;
            frame.addKeyListener(keyListener);
            frame.requestFocus();
        }
    }

    public LanternaGUI(Screen screen) {
        this.screen = screen;
    }

    private Screen createScreen(Terminal terminal) throws IOException {
        screen = new TerminalScreen(terminal);

        screen.setCursorPosition(null);
        screen.startScreen();
        screen.doResizeIfNecessary();
        return screen;
    }

    private Terminal createTerminal(int width, int height, AWTTerminalFontConfiguration fontConfig) throws IOException {
        TerminalSize terminalSize = new TerminalSize(width, height);
        DefaultTerminalFactory terminalFactory = new DefaultTerminalFactory().setInitialTerminalSize(terminalSize);
        terminalFactory.setForceAWTOverSwing(true);
        terminalFactory.setTerminalEmulatorFontConfiguration(fontConfig);
        terminalFactory.setTerminalEmulatorTitle("Maze Game");
        Terminal terminal = terminalFactory.createTerminal();

        if (terminal instanceof AWTTerminalFrame) {
            AWTTerminalFrame frame = (AWTTerminalFrame) terminal;
            frame.setLocationRelativeTo(null);
            frame.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosing(WindowEvent e) {
                    System.exit(0);
                }
            }); // To close the terminal
        }
        return terminal;
    }

    private AWTTerminalFontConfiguration loadSquareFont() throws URISyntaxException, FontFormatException, IOException {
        URL resource = getClass().getClassLoader().getResource("square.ttf");
        File fontFile = new File(resource.toURI());
        Font font = Font.createFont(Font.TRUETYPE_FONT, fontFile);
        Font newFont = font.deriveFont(Font.PLAIN, 3);
        AWTTerminalFontConfiguration fontConfig = AWTTerminalFontConfiguration.newInstance(newFont);
        return fontConfig;
    }

    public Screen getScreen() {
        return screen;
    }

    @Override
    public void drawElement(Sprite sprite, Position position){
        sprite.draw(this, position);
    }

    @Override
    public void drawEnemy(Position position) throws IOException {
        drawElement(enemySprite, position);
    }

    @Override
    public void drawWall(List<Cell> cells){
        TextGraphics graphics = screen.newTextGraphics();
        graphics.setForegroundColor(TextColor.Factory.fromString("#6B4947"));
        graphics.enableModifiers(SGR.BOLD);
        for(Cell cell : cells){
            Position cellPosition = cell.getPosition();
            graphics.putString(cellPosition.getPosX(), cellPosition.getPosY(), "⬛");
        }
    }

    @Override
    public void drawPlayer(Position position) throws IOException {
        drawElement(playerSprite, position);
    }

    @Override
    public void drawLifeCounter(Position position, int nLives) throws IOException {
        drawElement(baseBoardSprite, new Position(0,310));
        drawElement(lifeCounterSprite, position);
        switch (nLives) {
            case 1: drawElement(numberOneSprite, new Position(95,315)); break;
            case 2: drawElement(numberTwoSprite, new Position(95,315)); break;
            case 3: drawElement(numberThreeSprite, new Position(95,315)); break;
        }
    }

    @Override
    public void drawLife(Position position) throws IOException {
        drawElement(lifeSprite, position);
    }

    @Override
    public void drawKey(Position position) throws IOException {
        drawElement(keySprite, position);
    }

    @Override
    public void drawGate(Position position, boolean isOpen) throws IOException {
        if(isOpen){
            drawElement(openGateSprite, position);
        }
        else drawElement(gateSprite, position);
    }

    @Override
    public void drawBoost(Position position) {
        drawElement(boostSprite, position);
    }

    @Override
    public void drawLogo(Position position) throws IOException{
        drawElement(logoSprite, position);
    }

    @Override
    public void drawStart(Position position, boolean selected) throws IOException {
        if(selected){drawElement(startSelectedSprite, position);}
        else drawElement(startSprite, position);

    }

    @Override
    public void drawInstructions(Position position, boolean selected) throws IOException {
        if(selected){drawElement(instructionsSelectedSprite, position);}
        else drawElement(instructionsSprite, position);
    }

    @Override
    public void drawHowToPlay(Position position) throws IOException {
        drawElement(howToPlaySprite, position);
    }

    @Override
    public void drawExit(Position position, boolean selected) throws IOException {
        if(selected){drawElement(exitSelectedSprite, position);}
        else drawElement(exitSprite, position);
    }

    @Override
    public void drawGameOver(Position position) throws IOException {
        drawElement(gameOverSprite, position);
    }

    @Override
    public void drawStartAgain(Position position, boolean selected) {
        if(selected){drawElement(startAgainSelectedSprite, position);}
        else drawElement(startAgainSprite, position);
    }

    @Override
    public void drawLevelPassed(Position position) throws IOException {
        drawElement(levelPassedSprite, position);
    }

    @Override
    public void drawContinue(Position position, boolean selected) {
        if(selected){drawElement(continueSelectedSprite, position);}
        else drawElement(continueSprite, position);
    }

    @Override
    public void drawYouWin(Position position) throws IOException{
        drawElement(youWinSprite, position);
    }

    @Override
    public void drawReturnToMenu(Position position) throws IOException{
        drawElement(returnToMenuSprite, position);
    }


    @Override
    public void fillCell(int x, int y, String color) {
        TextGraphics graphics = screen.newTextGraphics();
        graphics.setForegroundColor(TextColor.Factory.fromString(color));
        graphics.enableModifiers(SGR.BOLD);
        graphics.putString(x, y, "⬛");
    }

    @Override
    public void clear() {
        screen.clear();
    }

    @Override
    public void refresh() throws IOException{
        screen.refresh();
    }

    @Override
    public void close() throws IOException {
        screen.close();
    }

    @Override
    public ACTION getAction() throws IOException {

        if (keyListener.isKeyPressed(KeyType.ArrowUp)) {
            return ACTION.UP;
        }
        if (keyListener.isKeyPressed(KeyType.ArrowDown)) {
            return ACTION.DOWN;
        }
        if (keyListener.isKeyPressed(KeyType.ArrowLeft)) {
            return ACTION.LEFT;
        }
        if (keyListener.isKeyPressed(KeyType.ArrowRight)) {
            return ACTION.RIGHT;
        }
        if(keyListener.isKeyPressed(KeyType.Enter)){
            return ACTION.SELECT;
        }
        if(keyListener.isKeyPressed(KeyType.Escape)){
            return ACTION.ESCAPE;
        }

        return ACTION.NONE;
    }

}
