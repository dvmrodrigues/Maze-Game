package com.t13g03.labirinto.gui;

import com.t13g03.labirinto.model.Cell;
import com.t13g03.labirinto.model.Position;
import com.t13g03.labirinto.viewer.Sprite;

import java.io.IOException;
import java.util.List;

public interface GUI {
    void drawElement(Sprite sprite, Position position) throws IOException;
    void drawPlayer(Position position) throws IOException;
    void drawLifeCounter(Position position, int nLives) throws IOException;
    void drawLife(Position position) throws IOException;
    void drawKey(Position position) throws IOException;
    void drawGate(Position position, boolean isOpen) throws IOException;
    void drawWall(List<Cell> cell);
    void drawEnemy(Position position) throws IOException;
    void drawBoost(Position position) throws IOException;
    void clear();
    void refresh() throws IOException;
    void close() throws IOException;
    void fillCell(int x, int y, String color);
    ACTION getAction() throws IOException;
    void drawLogo(Position position) throws IOException;
    void drawStart(Position position, boolean selected) throws IOException;
    void drawInstructions(Position position, boolean selected) throws IOException;
    void drawHowToPlay(Position position) throws IOException;
    void drawExit(Position position, boolean selected) throws IOException;
    void drawGameOver(Position position) throws IOException;
    void drawStartAgain(Position position, boolean selected) throws IOException;
    void drawLevelPassed(Position position) throws IOException;
    void drawContinue(Position position, boolean selected);
    void drawYouWin(Position position) throws IOException;
    void drawReturnToMenu(Position position) throws IOException;
    enum ACTION {UP, RIGHT, DOWN, LEFT, SELECT, QUIT, NONE, ESCAPE}
}