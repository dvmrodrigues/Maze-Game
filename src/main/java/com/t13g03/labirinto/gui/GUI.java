package com.t13g03.labirinto.gui;

import com.t13g03.labirinto.model.Position;

import java.io.IOException;

public interface GUI {
    void drawPlayer(Position position);
    void drawWall(Position sartingPos, Position endingPos);
    void drawEnemy(Position position);
    void clear();
    void refresh() throws IOException;
    void close() throws IOException;
}
