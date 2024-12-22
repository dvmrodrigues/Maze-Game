package com.t13g03.labirinto.model.menu;

import java.util.Arrays;
import java.util.List;

public class GameOverMenu {
    private final int options;
    private int currentOption = 0;
    public GameOverMenu() {
        this.options =2;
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

    public boolean isSelectedStartAgain() {
        return currentOption == 0;
    }


    public boolean isSelectedExit() {
        return currentOption == options - 1;
    }
}
