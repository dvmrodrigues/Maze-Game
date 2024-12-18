package com.t13g03.labirinto.model.menu;

import java.util.Arrays;
import java.util.List;

public class GameOverMenu {
    private final List<String> options;
    private int currentOption = 0;
    public GameOverMenu() {
        this.options = Arrays.asList("Start again", "Exit");
    }

    public void nextOption() {
        currentOption++;
        if (currentOption >= options.size()) {
            currentOption = 0;
        }
    }

    public void previousOption() {
        currentOption--;
        if (currentOption < 0) {
            currentOption = options.size() - 1;
        }
    }

    public boolean isSelectedStartAgain() {
        return currentOption == 0;
    }


    public boolean isSelectedExit() {
        return currentOption == options.size() - 1;
    }
}
