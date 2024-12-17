package com.t13g03.labirinto.model.menu;

import java.util.Arrays;
import java.util.List;

public class Menu {
    private final List<String> options;
    private int currentOption = 0;
    private boolean showingInstructions = false;
    public Menu() {
        this.options = Arrays.asList("Start", "How to play");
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

    public String getOption(int n) {
        return options.get(n);
    }

    public boolean isSelected(int n) {
        return currentOption == n;
    }

    public boolean isSelectedStart() {
        return currentOption == 0;
    }

    public boolean isSelectedInstructions() {
        return currentOption == options.size()-1;
    }

    public void setShowingInstructions(boolean showingInstructions) {
        this.showingInstructions = showingInstructions;
    }

    public boolean isShowingInstructions() {
        return showingInstructions;
    }
}
