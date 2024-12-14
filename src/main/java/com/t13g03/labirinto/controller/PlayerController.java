package com.t13g03.labirinto.controller;

import com.t13g03.labirinto.Game;
import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.MazeBuilder;
import com.t13g03.labirinto.model.Position;

public class PlayerController extends Controller<MazeBuilder> {
    public PlayerController(MazeBuilder maze) {
        super(maze);
    }

    public void moveHeroLeft() {
        moveHero(getModel().getPlayer().getPosition().getLeft());
    }

    public void moveHeroRight() {
        moveHero(getModel().getPlayer().getPosition().getRight());
    }

    public void moveHeroUp() {
        moveHero(getModel().getPlayer().getPosition().getUp());
    }

    public void moveHeroDown() {
        moveHero(getModel().getPlayer().getPosition().getDown());
    }

    private void moveHero(Position position) {
        getModel().getPlayer().setPosition(position);
    }
}
