package com.t13g03.labirinto.model.game.elements;

import com.t13g03.labirinto.model.Cell;
import com.t13g03.labirinto.model.Position;

import java.util.ArrayList;
import java.util.List;

public class Wall extends Element {
    private List<Cell> cells;

    public Wall(Position pos){
        super(pos.getPosX(), pos.getPosY());
        this.cells = fillCells();
    }

    public List<Cell> getCells() {
        return cells;
    }

    private List<Cell> fillCells(){
        List<Cell> cells = new ArrayList<>();
        int startX = this.getPosition().getPosX();
        int startY = this.getPosition().getPosY();

        for (int i = 0; i < Cell.CELL_SIZE; i++) {
            for (int j = 0; j < Cell.CELL_SIZE; j++) {
                Position pos = new Position(startX + i, startY + j);
                Cell cell = new Cell(pos);
                cells.add(cell);
            }
        }

        return cells;
    }

}
