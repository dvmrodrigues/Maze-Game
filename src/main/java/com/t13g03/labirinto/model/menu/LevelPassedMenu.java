package com.t13g03.labirinto.model.menu;

import java.util.Arrays;
import java.util.List;

public class LevelPassedMenu {
    private final List<String> options;
    private int currentOption = 0;
    public LevelPassedMenu() {
        this.options = Arrays.asList("Continue", "Exit");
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

    public boolean isSelectedContinue() {
        return currentOption == 0;
    }


    public boolean isSelectedExit() {
        return currentOption == options.size() - 1;
    }
}