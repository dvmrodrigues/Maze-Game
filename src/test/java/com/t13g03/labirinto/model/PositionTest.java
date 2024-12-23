package com.t13g03.labirinto.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class PositionTest {
    Position position;
    @BeforeEach
    void setUp() {
        position = new Position(10,20);
    }

    @Test
    void testConstructorsAndGetters() {
        assertEquals(10, position.getPosX());
        assertEquals(20, position.getPosY());
    }

    @Test
    void testSettersAndGetters() {
        position.setPosX(15);
        position.setPosY(11);
        assertEquals(15, position.getPosX());
        assertEquals(11, position.getPosY());
    }

    @Test
    void testDir(){
        assertEquals(new Position(10,15), position.getUp());
        assertEquals(new Position(10,25), position.getDown());
        assertEquals(new Position(5,20), position.getLeft());
        assertEquals(new Position(15,20), position.getRight());
    }

    @Test
    void testPlayerDirection() {
        Position position = new Position(10, 10);
        assertEquals(new Position(10, 0), position.getUpPlayer(10));
        assertEquals(new Position(10, 20), position.getDownPlayer(10));
        assertEquals(new Position(20, 10), position.getRightPlayer(10));
        assertEquals(new Position(0, 10), position.getLeftPlayer(10));
    }

    @Test
    void testEquals() {
        Position position2 = new Position(10, 20);
        Position position3 = new Position(5, 15);
        assertEquals(position, position2);
        assertNotEquals(position, position3);
    }

    @Test
    void testGetNextPosition() {
        assertEquals(position.getNextPosition(0), new Position(10,25));
        assertEquals(position.getNextPosition(1), new Position(5,20));
        assertEquals(position.getNextPosition(2), new Position(15,20));
        assertEquals(position.getNextPosition(3), new Position(10,15));
    }

    @Test
    void testManhattanDistance() {
        assertEquals(position.manhattanDistance(new Position(10,20)), 0);
        assertEquals(position.manhattanDistance(new Position(5,20)), 5);
        assertNotEquals(position.manhattanDistance(new Position(10,5)), 5);
    }

    @Test
    void testHashCode() {
        Position p1 = new Position(5, 10);
        Position p2 = new Position(5, 10);
        assertEquals(p1.hashCode(), p2.hashCode());

        Position p3 = new Position(5, 15);
        assertNotEquals(p3.hashCode(), p2.hashCode());
    }
}
