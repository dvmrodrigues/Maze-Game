package com.t13g03.labirinto.model.game;

import com.t13g03.labirinto.model.Position;
import com.t13g03.labirinto.model.game.elements.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class ElementTest {
    private Player player;
    private Enemy enemy;
    private Gate gate;
    private Key key;
    private Life life;
    private Boost boost;
    private Wall wall;

    @BeforeEach
    void setUp() {
        player = new Player(0, 0);
        enemy = new Enemy(1, 1);
        gate = new Gate(2, 2);
        key = new Key(3, 3);
        life = new Life(4, 4);
        boost = new Boost(5, 5);
        wall = new Wall(new Position(6, 6));
    }

    @Test
    void testPlayerPosition() {
        assertEquals(0, player.getPosition().getPosX());
        assertEquals(0, player.getPosition().getPosY());
    }

    @Test
    void testEnemyPosition() {
        assertEquals(1, enemy.getPosition().getPosX());
        assertEquals(1, enemy.getPosition().getPosY());
    }

    @Test
    void testGateStatus() {
        assertFalse(gate.isOpen());
        gate.setOpen(true);
        assertTrue(gate.isOpen());
    }

    @Test
    void testPlayerLifeCounter() {
        assertEquals(3, player.getLifeCounter());
        player.decreaseLifeCounter();
        assertEquals(2, player.getLifeCounter());
        player.increaseLifeCounter();
        assertEquals(3, player.getLifeCounter());
    }

    @Test
    void testPlayerKeyCounter() {
        assertEquals(0, player.getKeyCounter());
        player.increaseKeyCounter();
        assertEquals(1, player.getKeyCounter());
    }

    @Test
    void testPlayerSpeed() {
        assertEquals(1, player.getSpeed());
        player.increaseSpeed();
        assertEquals(2, player.getSpeed());
    }

    @Test
    void testPlayerMovementDistance() {
        assertEquals(5, player.getMovementDistance()); // speed * 5
        player.setSpeed(2);
        assertEquals(10, player.getMovementDistance()); // speed * 5
    }

    @Test
    void testWallCells() {
        assertNotNull(wall.getCells());
        assertFalse(wall.getCells().isEmpty());
    }

    @Test
    void testBoostPosition() {
        assertEquals(5, boost.getPosition().getPosX());
        assertEquals(5, boost.getPosition().getPosY());
    }

    @Test
    void testKeyPosition() {
        assertEquals(3, key.getPosition().getPosX());
        assertEquals(3, key.getPosition().getPosY());
    }

    @Test
    void testLifePosition() {
        assertEquals(4, life.getPosition().getPosX());
        assertEquals(4, life.getPosition().getPosY());
    }

    @Test
    void testGettersAndSettersEnemy(){
        enemy.setSpeed(2);
        assertEquals(2, enemy.getSpeed());

        enemy.setDir(3);
        assertEquals(3, enemy.getDir());
    }
}
