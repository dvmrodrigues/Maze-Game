package com.t13g03.labirinto.model.menu;

import com.t13g03.labirinto.model.menu.GameOverMenu;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class GameOverMenuTest {

    @Test
    public void testInitialization() {
        GameOverMenu gameOverMenu = new GameOverMenu();
        assertTrue(gameOverMenu.isSelectedStartAgain());
        assertFalse(gameOverMenu.isSelectedExit());
    }

    @Test
    void testNextOption() {
        GameOverMenu gameOverMenu = new GameOverMenu();
        gameOverMenu.nextOption();
        assertFalse(gameOverMenu.isSelectedStartAgain());
        assertTrue(gameOverMenu.isSelectedExit());

        gameOverMenu.nextOption();
        assertTrue(gameOverMenu.isSelectedStartAgain());
        assertFalse(gameOverMenu.isSelectedExit());

    }

    @Test
    void testPreviousOption() {
        GameOverMenu gameOverMenu = new GameOverMenu();
        gameOverMenu.previousOption();
        assertFalse(gameOverMenu.isSelectedStartAgain());
        assertTrue(gameOverMenu.isSelectedExit());

        gameOverMenu.previousOption();
        assertTrue(gameOverMenu.isSelectedStartAgain());
        assertFalse(gameOverMenu.isSelectedExit());
    }

}
