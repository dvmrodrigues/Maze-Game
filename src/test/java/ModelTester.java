package test.java;

import com.t13g03.labirinto.model.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ModelTester {

    @Test
    void testPosition() {
        Position position = new Position(10, 20);
        Assertions.assertEquals(10, position.getPosX());
        Assertions.assertEquals(20, position.getPosY());
    }

    @Test
    void testPlayerStart() {
        Player player = new Player(5, 5);
        Assertions.assertEquals(5, player.getPosition().getPosX());
        Assertions.assertEquals(5, player.getPosition().getPosX());
    }

    @Test
    void testMazeSize() {
        MazeBuilder mazeBuilder = new MazeBuilder(61, 61);
        Assertions.assertEquals(61, mazeBuilder.getHeight());
        Assertions.assertEquals(61, mazeBuilder.getWidth());
    }
}
