package com.t13g03.labirinto.gui;

import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.input.KeyStroke;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.HashSet;
import java.util.Set;

public class GameKeyListener implements KeyListener {
    private final Set<KeyType> keys;

    public GameKeyListener() {
        this.keys = new HashSet<>();
    }
    @Override
    public void keyTyped(KeyEvent keyEvent) {

    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        switch (keyEvent.getKeyCode()) {
            case KeyEvent.VK_UP:
                keys.add(KeyType.ArrowUp);
                break;
            case KeyEvent.VK_DOWN:
                keys.add(KeyType.ArrowDown);
                break;
            case KeyEvent.VK_LEFT:
                keys.add(KeyType.ArrowLeft);
                break;
            case KeyEvent.VK_RIGHT:
                keys.add(KeyType.ArrowRight);
                break;
            case KeyEvent.VK_ENTER:
                keys.add(KeyType.Enter);
                break;
            case KeyEvent.VK_ESCAPE:
                keys.add(KeyType.Escape);
                break;
        }
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {
        switch (keyEvent.getKeyCode()) {
            case KeyEvent.VK_UP:
                keys.remove(KeyType.ArrowUp);
                break;
            case KeyEvent.VK_DOWN:
                keys.remove(KeyType.ArrowDown);
                break;
            case KeyEvent.VK_LEFT:
                keys.remove(KeyType.ArrowLeft);
                break;
            case KeyEvent.VK_RIGHT:
                keys.remove(KeyType.ArrowRight);
                break;
            case KeyEvent.VK_ENTER:
                keys.remove(KeyType.Enter);
                break;
            case KeyEvent.VK_ESCAPE:
                keys.remove(KeyType.Escape);
                break;
        }
    }

    public boolean isKeyPressed(KeyType keyType) {
        return keys.contains(keyType);
    }

}

