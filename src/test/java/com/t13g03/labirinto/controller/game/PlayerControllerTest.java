package com.t13g03.labirinto.controller.game;

import com.t13g03.labirinto.controller.sound.SoundManager;
import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.Position;
import com.t13g03.labirinto.model.game.Maze;
import com.t13g03.labirinto.model.game.elements.Gate;
import com.t13g03.labirinto.model.game.elements.Player;
import com.t13g03.labirinto.model.sound.Sound;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;




import static org.mockito.Mockito.*;


class PlayerControllerTest {

    private Maze maze;
    private Player player;
    private PlayerController playerController;
    private Gate gate;

    private Sound mockPlayerHit;
    private Sound mockLifeSound;
    private Sound mockKeySound;
    private Sound mockBoostSound;

    @BeforeEach
    void setUp() {
        maze = mock(Maze.class);
        player = mock(Player.class);
        gate = mock(Gate.class);
        SoundManager soundManager = SoundManager.getSoundManager();
        when(maze.getPlayer()).thenReturn(player);
        when(maze.getGate()).thenReturn(gate);

        playerController = new PlayerController(maze);

        mockPlayerHit = mock(Sound.class);
        mockLifeSound = mock(Sound.class);
        mockKeySound = mock(Sound.class);
        mockBoostSound = mock(Sound.class);
        soundManager.setPlayerHit(mockPlayerHit);
        soundManager.setLifeSound(mockLifeSound);
        soundManager.setKeySound(mockKeySound);
        soundManager.setBoostSound(mockBoostSound);
    }

    @Test
    void testMovePlayer() {
        Position upPosition = mock(Position.class);
        when(player.getPosition()).thenReturn(upPosition);
        when(upPosition.getUpPlayer(player.getMovementDistance())).thenReturn(upPosition);
        when(maze.isOccupied(upPosition, Maze.CellType.WALL)).thenReturn(false);
        playerController.movePlayerUp();
        verify(player).setPosition(upPosition);

        Position downPosition = mock(Position.class);
        when(player.getPosition()).thenReturn(downPosition);
        when(downPosition.getDownPlayer(player.getMovementDistance())).thenReturn(downPosition);
        when(maze.isOccupied(downPosition, Maze.CellType.WALL)).thenReturn(false);
        playerController.movePlayerDown();
        verify(player).setPosition(downPosition);

        Position leftPosition = mock(Position.class);
        when(player.getPosition()).thenReturn(leftPosition);
        when(leftPosition.getLeftPlayer(player.getMovementDistance())).thenReturn(leftPosition);
        when(maze.isOccupied(leftPosition, Maze.CellType.WALL)).thenReturn(false);
        playerController.movePlayerLeft();
        verify(player).setPosition(leftPosition);

        Position rightPosition = mock(Position.class);
        when(player.getPosition()).thenReturn(rightPosition);
        when(rightPosition.getRightPlayer(player.getMovementDistance())).thenReturn(rightPosition);
        when(maze.isOccupied(rightPosition, Maze.CellType.WALL)).thenReturn(false);
        playerController.movePlayerRight();
        verify(player).setPosition(rightPosition);
    }

    @Test
    void cannotMove(){
        Position upPosition = mock(Position.class);
        when(player.getPosition()).thenReturn(upPosition);
        when(upPosition.getUpPlayer(player.getMovementDistance())).thenReturn(upPosition);
        when(maze.isOccupied(upPosition, Maze.CellType.WALL)).thenReturn(true);
        playerController.movePlayerUp();
        verify(player, never()).setPosition(upPosition);

        Position downPosition = mock(Position.class);
        when(player.getPosition()).thenReturn(downPosition);
        when(downPosition.getDownPlayer(player.getMovementDistance())).thenReturn(downPosition);
        when(maze.isOccupied(downPosition, Maze.CellType.WALL)).thenReturn(true);
        playerController.movePlayerDown();
        verify(player, never()).setPosition(downPosition);

        Position leftPosition = mock(Position.class);
        when(player.getPosition()).thenReturn(leftPosition);
        when(leftPosition.getLeftPlayer(player.getMovementDistance())).thenReturn(leftPosition);
        when(maze.isOccupied(leftPosition, Maze.CellType.WALL)).thenReturn(true);
        playerController.movePlayerLeft();
        verify(player, never()).setPosition(leftPosition);

        Position rightPosition = mock(Position.class);
        when(player.getPosition()).thenReturn(rightPosition);
        when(rightPosition.getRightPlayer(player.getMovementDistance())).thenReturn(rightPosition);
        when(maze.isOccupied(rightPosition, Maze.CellType.WALL)).thenReturn(true);
        playerController.movePlayerRight();
        verify(player, never()).setPosition(rightPosition);
    }

    @Test
    void cannotEnterGateClosed(){
        Position gatePosition = mock(Position.class);
        when(player.getPosition()).thenReturn(gatePosition);
        when(gatePosition.getDownPlayer(player.getMovementDistance())).thenReturn(gatePosition);
        when(gate.isOpen()).thenReturn(false);
        when(maze.isOccupied(gatePosition, Maze.CellType.GATE)).thenReturn(true);
        playerController.movePlayerDown();
        verify(player, never()).setPosition(gatePosition);
    }

    @Test
    void testCollisionEnemy(){
        Position enemyPosition = mock(Position.class);
        when(player.getPosition()).thenReturn(enemyPosition);
        when(enemyPosition.getLeftPlayer(player.getMovementDistance())).thenReturn(enemyPosition);
        when(maze.isOccupied(enemyPosition, Maze.CellType.ENEMY)).thenReturn(true);
        playerController.movePlayerLeft();

        verify(mockPlayerHit).play();
        verify(player).decreaseLifeCounter();
        verify(player).setPosition(enemyPosition);

    }
    @Test
    void testCollisionLife(){
        Position lifePosition = mock(Position.class);
        when(player.getPosition()).thenReturn(lifePosition);
        when(lifePosition.getUpPlayer(player.getMovementDistance())).thenReturn(lifePosition);
        when(maze.isOccupied(lifePosition, Maze.CellType.LIFE)).thenReturn(true);
        playerController.movePlayerUp();

        verify(mockLifeSound).play();
        verify(player).increaseLifeCounter();
        verify(player).setPosition(lifePosition);
    }

    @Test
    void testCollisionKey(){
        Position keyPosition = mock(Position.class);
        when(player.getPosition()).thenReturn(keyPosition);
        when(keyPosition.getRightPlayer(player.getMovementDistance())).thenReturn(keyPosition);
        when(maze.isOccupied(keyPosition, Maze.CellType.KEY)).thenReturn(true);
        playerController.movePlayerRight();

        verify(mockKeySound).play();
        verify(player).increaseKeyCounter();
        verify(player).setPosition(keyPosition);
    }

    @Test
    void testCollisionBoost(){
        Position boostPosition = mock(Position.class);
        when(player.getPosition()).thenReturn(boostPosition);
        when(boostPosition.getDownPlayer(player.getMovementDistance())).thenReturn(boostPosition);
        when(maze.isOccupied(boostPosition, Maze.CellType.BOOST)).thenReturn(true);
        playerController.movePlayerDown();

        verify(mockBoostSound).play();
        verify(player).increaseSpeed();
        verify(player).setPosition(boostPosition);
    }

    @Test
    void testStepValidMovement() {
        Position currentPosition = mock(Position.class);
        Position upPosition = mock(Position.class);
        when(player.getPosition()).thenReturn(currentPosition);
        when(currentPosition.getUpPlayer(player.getMovementDistance())).thenReturn(upPosition);
        when(maze.isOccupied(upPosition, Maze.CellType.WALL)).thenReturn(false);

        playerController.step(null, GUI.ACTION.UP, 1000);
        verify(player).setPosition(upPosition);

        Position downPosition = mock(Position.class);
        when(player.getPosition()).thenReturn(currentPosition);
        when(currentPosition.getDownPlayer(player.getMovementDistance())).thenReturn(downPosition);
        when(maze.isOccupied(downPosition, Maze.CellType.WALL)).thenReturn(false);

        playerController.step(null, GUI.ACTION.DOWN, 1000);
        verify(player).setPosition(downPosition);

        Position leftPosition = mock(Position.class);
        when(player.getPosition()).thenReturn(currentPosition);
        when(currentPosition.getLeftPlayer(player.getMovementDistance())).thenReturn(leftPosition);
        when(maze.isOccupied(leftPosition, Maze.CellType.WALL)).thenReturn(false);

        playerController.step(null, GUI.ACTION.LEFT, 1000);
        verify(player).setPosition(leftPosition);

        Position rightPosition = mock(Position.class);
        when(player.getPosition()).thenReturn(currentPosition);
        when(currentPosition.getRightPlayer(player.getMovementDistance())).thenReturn(rightPosition);
        when(maze.isOccupied(rightPosition, Maze.CellType.WALL)).thenReturn(false);

        playerController.step(null, GUI.ACTION.RIGHT, 1000);
        verify(player).setPosition(rightPosition);
    }

    @Test
    void testStepNoAction() {
        playerController.step(null, GUI.ACTION.NONE, 1000);

        verify(player, never()).setPosition(any());
    }

    @Test
    void testRemoveKey() {
        PlayerController playerControllerSpy = spy(new PlayerController(maze));
        Position position = new Position(1, 1);
        doNothing().when(playerControllerSpy).removeKeyAtPosition(position);
        when(playerControllerSpy.getModel().isOccupied(position, Maze.CellType.KEY)).thenReturn(true);

        playerControllerSpy.movePlayer(position);
        verify(playerControllerSpy, times(1)).removeKeyAtPosition(position);
    }

    @Test
    void testRemoveBoost() {
        PlayerController playerControllerSpy = spy(new PlayerController(maze));
        Position position = new Position(1, 1);
        doNothing().when(playerControllerSpy).removeKeyAtPosition(position);
        when(playerControllerSpy.getModel().isOccupied(position, Maze.CellType.BOOST)).thenReturn(true);

        playerControllerSpy.movePlayer(position);
        verify(playerControllerSpy, times(1)).removeBoostAtPosition(position);
    }

    @Test
    void testRemoveLife() {
        PlayerController playerControllerSpy = spy(new PlayerController(maze));
        Position position = new Position(1, 1);
        doNothing().when(playerControllerSpy).removeLifeAtPosition(position);
        when(playerControllerSpy.getModel().isOccupied(position, Maze.CellType.LIFE)).thenReturn(true);

        playerControllerSpy.movePlayer(position);
        verify(playerControllerSpy, times(1)).removeLifeAtPosition(position);
    }
}