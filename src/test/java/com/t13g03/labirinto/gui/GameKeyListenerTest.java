package com.t13g03.labirinto.gui;

import com.googlecode.lanterna.input.KeyType;
import com.t13g03.labirinto.gui.GameKeyListener;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.event.KeyEvent;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class GameKeyListenerTest {
    private GameKeyListener gameKeyListener;

    @BeforeEach
    void setUp() {
        gameKeyListener = new GameKeyListener();
    }

    @Test
    void testKeyPressed() {
        KeyEvent upEvent = mock(KeyEvent.class);
        when(upEvent.getKeyCode()).thenReturn(KeyEvent.VK_UP);
        gameKeyListener.keyPressed(upEvent);
        assertTrue(gameKeyListener.isKeyPressed(KeyType.ArrowUp));

        KeyEvent downEvent = mock(KeyEvent.class);
        when(downEvent.getKeyCode()).thenReturn(KeyEvent.VK_DOWN);
        gameKeyListener.keyPressed(downEvent);
        assertTrue(gameKeyListener.isKeyPressed(KeyType.ArrowDown));

        KeyEvent rightEvent = mock(KeyEvent.class);
        when(rightEvent.getKeyCode()).thenReturn(KeyEvent.VK_RIGHT);
        gameKeyListener.keyPressed(rightEvent);
        assertTrue(gameKeyListener.isKeyPressed(KeyType.ArrowRight));

        KeyEvent leftEvent = mock(KeyEvent.class);
        when(leftEvent.getKeyCode()).thenReturn(KeyEvent.VK_LEFT);
        gameKeyListener.keyPressed(leftEvent);
        assertTrue(gameKeyListener.isKeyPressed(KeyType.ArrowLeft));

        KeyEvent enterPressEvent = mock(KeyEvent.class);
        when(enterPressEvent.getKeyCode()).thenReturn(KeyEvent.VK_ENTER);
        gameKeyListener.keyPressed(enterPressEvent);
        assertTrue(gameKeyListener.isKeyPressed(KeyType.Enter));

        KeyEvent escapePressEvent = mock(KeyEvent.class);
        when(escapePressEvent.getKeyCode()).thenReturn(KeyEvent.VK_ESCAPE);
        gameKeyListener.keyPressed(escapePressEvent);
        assertTrue(gameKeyListener.isKeyPressed(KeyType.Escape));
    }

    @Test
    void testKeyReleased() {
        KeyEvent upPressEvent = mock(KeyEvent.class);
        when(upPressEvent.getKeyCode()).thenReturn(KeyEvent.VK_UP);
        gameKeyListener.keyPressed(upPressEvent);

        KeyEvent downPressEvent = mock(KeyEvent.class);
        when(downPressEvent.getKeyCode()).thenReturn(KeyEvent.VK_DOWN);
        gameKeyListener.keyPressed(downPressEvent);

        KeyEvent rightPressEvent = mock(KeyEvent.class);
        when(rightPressEvent.getKeyCode()).thenReturn(KeyEvent.VK_RIGHT);
        gameKeyListener.keyPressed(rightPressEvent);

        KeyEvent leftPressEvent = mock(KeyEvent.class);
        when(leftPressEvent.getKeyCode()).thenReturn(KeyEvent.VK_LEFT);
        gameKeyListener.keyPressed(leftPressEvent);

        KeyEvent enterPressEvent = mock(KeyEvent.class);
        when(enterPressEvent.getKeyCode()).thenReturn(KeyEvent.VK_ENTER);
        gameKeyListener.keyPressed(enterPressEvent);

        KeyEvent escapePressEvent = mock(KeyEvent.class);
        when(escapePressEvent.getKeyCode()).thenReturn(KeyEvent.VK_ESCAPE);
        gameKeyListener.keyPressed(escapePressEvent);

        KeyEvent upReleaseEvent = mock(KeyEvent.class);
        when(upReleaseEvent.getKeyCode()).thenReturn(KeyEvent.VK_UP);
        gameKeyListener.keyReleased(upReleaseEvent);

        KeyEvent downReleaseEvent = mock(KeyEvent.class);
        when(downReleaseEvent.getKeyCode()).thenReturn(KeyEvent.VK_DOWN);
        gameKeyListener.keyReleased(downReleaseEvent);

        KeyEvent rightReleaseEvent = mock(KeyEvent.class);
        when(rightReleaseEvent.getKeyCode()).thenReturn(KeyEvent.VK_RIGHT);
        gameKeyListener.keyReleased(rightReleaseEvent);

        KeyEvent leftReleaseEvent = mock(KeyEvent.class);
        when(leftReleaseEvent.getKeyCode()).thenReturn(KeyEvent.VK_LEFT);
        gameKeyListener.keyReleased(leftReleaseEvent);

        KeyEvent enterReleaseEvent = mock(KeyEvent.class);
        when(enterReleaseEvent.getKeyCode()).thenReturn(KeyEvent.VK_ENTER);
        gameKeyListener.keyReleased(enterReleaseEvent);

        KeyEvent escapeReleaseEvent = mock(KeyEvent.class);
        when(escapeReleaseEvent.getKeyCode()).thenReturn(KeyEvent.VK_ESCAPE);
        gameKeyListener.keyReleased(escapeReleaseEvent);

        assertFalse(gameKeyListener.isKeyPressed(KeyType.ArrowUp));
        assertFalse(gameKeyListener.isKeyPressed(KeyType.ArrowDown));
        assertFalse(gameKeyListener.isKeyPressed(KeyType.ArrowRight));
        assertFalse(gameKeyListener.isKeyPressed(KeyType.ArrowLeft));
        assertFalse(gameKeyListener.isKeyPressed(KeyType.Enter));
        assertFalse(gameKeyListener.isKeyPressed(KeyType.Escape));
    }

    @Test
    void testInvalidKeyPressed() {
        KeyEvent invalidKeyEvent = mock(KeyEvent.class);
        when(invalidKeyEvent.getKeyCode()).thenReturn(KeyEvent.VK_A);

        gameKeyListener.keyPressed(invalidKeyEvent);

        assertFalse(gameKeyListener.isKeyPressed(KeyType.ArrowUp));
        assertFalse(gameKeyListener.isKeyPressed(KeyType.ArrowDown));
        assertFalse(gameKeyListener.isKeyPressed(KeyType.ArrowLeft));
        assertFalse(gameKeyListener.isKeyPressed(KeyType.ArrowRight));
        assertFalse(gameKeyListener.isKeyPressed(KeyType.Enter));
        assertFalse(gameKeyListener.isKeyPressed(KeyType.Escape));
    }

    @Test
    void testKeyTyped_NoOperation() {
        KeyEvent typedEvent = mock(KeyEvent.class);
        when(typedEvent.getKeyChar()).thenReturn('A');
        gameKeyListener.keyTyped(typedEvent);
    }
}
