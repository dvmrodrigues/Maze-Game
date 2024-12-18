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
        new Game().run();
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
        try {
            long lastTime = System.currentTimeMillis();
            int frameDelay = 20;

            while (this.state != null) {
                long currentTime = System.currentTimeMillis();
                long elapsedTime = currentTime - lastTime;

                if (elapsedTime >= frameDelay) {
                    state.step(this, gui, elapsedTime);
                    lastTime = currentTime;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            gui.close();
        }
    }

}