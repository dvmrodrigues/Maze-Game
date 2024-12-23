package com.t13g03.labirinto.model.menu;

import com.t13g03.labirinto.model.menu.LevelPassedMenu;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LevelPassedMenuTest {

    @Test
    public void testInitialize() {
        LevelPassedMenu levelPassedMenu = new LevelPassedMenu();
        assertTrue(levelPassedMenu.isSelectedContinue());
        assertFalse(levelPassedMenu.isSelectedExit());
    }

    @Test
    public void testNextOption() {
        LevelPassedMenu levelPassedMenu = new LevelPassedMenu();
        levelPassedMenu.nextOption();
        assertFalse(levelPassedMenu.isSelectedContinue());
        assertTrue(levelPassedMenu.isSelectedExit());

        levelPassedMenu.nextOption();
        assertTrue(levelPassedMenu.isSelectedContinue());
        assertFalse(levelPassedMenu.isSelectedExit());
    }

    @Test
    public void testPreviousOption() {
        LevelPassedMenu levelPassedMenu = new LevelPassedMenu();
        levelPassedMenu.previousOption();
        assertFalse(levelPassedMenu.isSelectedContinue());
        assertTrue(levelPassedMenu.isSelectedExit());

        levelPassedMenu.previousOption();
        assertTrue(levelPassedMenu.isSelectedContinue());
        assertFalse(levelPassedMenu.isSelectedExit());
    }
}
