package com.t13g03.labirinto.model.menu;

import java.util.Arrays;
import java.util.List;

public class LevelPassedMenu {
    private final int options;
    private int currentOption = 0;
    public LevelPassedMenu() {
        this.options = 2;
    }

    public void nextOption() {
        currentOption++;
        if (currentOption >= options) {
            currentOption = 0;
        }
    }

    public void previousOption() {
        currentOption--;
        if (currentOption < 0) {
            currentOption = options - 1;
        }
    }

    public boolean isSelectedContinue() {
        return currentOption == 0;
    }


    public boolean isSelectedExit() {
        return currentOption == options - 1;
    }
}