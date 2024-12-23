package com.t13g03.labirinto.model.menu;

import com.t13g03.labirinto.model.menu.Menu;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MenuTest {
    @Test
    void testInitialState() {
        Menu menu = new Menu();
        assertTrue(menu.isSelectedStart());
        assertFalse(menu.isSelectedInstructions());
        assertFalse(menu.isSelectedExit());
        assertFalse(menu.isShowingInstructions());
    }

    @Test
    void testNextOption() {
        Menu menu = new Menu();
        menu.nextOption();
        assertTrue(menu.isSelectedInstructions());
        assertFalse(menu.isSelectedStart());
        assertFalse(menu.isSelectedExit());

        menu.nextOption();
        assertTrue(menu.isSelectedExit());
        assertFalse(menu.isSelectedStart());
        assertFalse(menu.isSelectedInstructions());

        menu.nextOption();
        assertTrue(menu.isSelectedStart());
        assertFalse(menu.isSelectedInstructions());
        assertFalse(menu.isSelectedExit());
    }

    @Test
    void testPreviousOption() {
        Menu menu = new Menu();
        menu.previousOption();
        assertTrue(menu.isSelectedExit());
        assertFalse(menu.isSelectedStart());
        assertFalse(menu.isSelectedInstructions());

        menu.previousOption();
        assertFalse(menu.isSelectedExit());
        assertFalse(menu.isSelectedStart());
        assertTrue(menu.isSelectedInstructions());

        menu.previousOption();
        assertFalse(menu.isSelectedExit());
        assertTrue(menu.isSelectedStart());
        assertFalse(menu.isSelectedInstructions());
    }

    @Test
    void testShowInstructions() {
        Menu menu = new Menu();
        assertFalse((menu.isShowingInstructions()));

        menu.setShowingInstructions(true);
        assertTrue(menu.isShowingInstructions());

        menu.setShowingInstructions(false);
        assertFalse(menu.isShowingInstructions());
    }
}
