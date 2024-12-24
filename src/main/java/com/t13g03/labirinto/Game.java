package com.t13g03.labirinto;

import com.t13g03.labirinto.gui.LanternaGUI;
import com.t13g03.labirinto.states.MenuState;
import com.t13g03.labirinto.states.State;
import com.t13g03.labirinto.model.menu.Menu;
import java.awt.*;
import java.io.IOException;
import java.net.URISyntaxException;


public class Game {
    private LanternaGUI gui;
    private State state;

    public static void main(String[] args) throws IOException, FontFormatException, URISyntaxException {
        try {
            Game game = new Game();
            game.run();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Game() throws IOException, URISyntaxException, NullPointerException, FontFormatException {
        this.gui = new LanternaGUI(310,330);;
        this.state = new MenuState(new Menu());
    }

    public void setState(State state) {
        this.state = state;
    }

    public State getState() {
        return this.state;
    }

    public void run() throws IOException {
        int FPS = 10;
        int frameTime = 1000 / FPS;

        while (this.state != null) {
            long startTime = System.currentTimeMillis();

            state.step(this, gui, startTime);

            long elapsedTime = System.currentTimeMillis() - startTime;
            long sleepTime = frameTime - elapsedTime;

            try {
                if (sleepTime > 0) Thread.sleep(sleepTime);
            } catch (InterruptedException e) {
                e.printStackTrace();

            }
        }

        gui.close();
    }

}