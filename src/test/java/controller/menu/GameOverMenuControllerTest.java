package controller.menu;

import com.t13g03.labirinto.Game;
import com.t13g03.labirinto.controller.menu.GameOverMenuController;
import com.t13g03.labirinto.controller.sound.SoundManager;
import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.menu.GameOverMenu;
import com.t13g03.labirinto.model.sound.Sound;
import com.t13g03.labirinto.states.GameOverMenuState;
import com.t13g03.labirinto.states.GameState;
import com.t13g03.labirinto.states.MenuState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.Mockito.*;

class GameOverMenuControllerTest {
    private GameOverMenu gameOverMenu;
    private Game game;
    private GameOverMenuController gameOverMenuController;
    private SoundManager soundManager;
    private Sound mockOptionSound;

    @BeforeEach
    void setUp(){
        gameOverMenu = mock(GameOverMenu.class);
        game = mock(Game.class);
        gameOverMenuController = new GameOverMenuController(gameOverMenu);
        soundManager = SoundManager.getSoundManager();
        mockOptionSound = mock(Sound.class);
        soundManager.setOptionSound(mockOptionSound);
    }

    @Test
    void testMoveUp(){
        gameOverMenuController.step(game, GUI.ACTION.UP, 1000);
        verify(gameOverMenu).previousOption();
        verify(gameOverMenu, never()).nextOption();
        verify(gameOverMenu, never()).isSelectedStartAgain();
        verify(gameOverMenu, never()).isSelectedExit();
        verify(mockOptionSound).play();
    }

    @Test
    void testMoveDown(){
        gameOverMenuController.step(game, GUI.ACTION.DOWN, 1000);
        verify(gameOverMenu,never()).previousOption();
        verify(gameOverMenu).nextOption();
        verify(gameOverMenu, never()).isSelectedStartAgain();
        verify(gameOverMenu, never()).isSelectedExit();
        verify(mockOptionSound).play();
    }

    @Test
    void testEscape(){
        gameOverMenuController.step(game, GUI.ACTION.ESCAPE, 1000);
        verify(game).setState(any());
        verify(mockOptionSound,never()).play();
    }

    @Test
    void testSelectedStartAgain(){
        GameOverMenuState state = mock(GameOverMenuState.class);
        when(game.getState()).thenReturn(state);
        when(state.getCurrentLevel()).thenReturn(2);
        when(gameOverMenu.isSelectedStartAgain()).thenReturn(true);
        gameOverMenuController.step(game, GUI.ACTION.SELECT, 1000);
        verify(game).setState(argThat(stateArg -> stateArg instanceof GameState && ((GameState) stateArg).getMaze().getLevel() == 2));
        verify(gameOverMenu, never()).isSelectedExit();
    }

    @Test
    void noAction(){
        gameOverMenuController.step(game, GUI.ACTION.NONE, 1000);
        verifyNoInteractions(game);
        verifyNoInteractions(mockOptionSound);
        verifyNoInteractions(gameOverMenu);
    }

    @Test
    void testSelectExit() {
        when(gameOverMenu.isSelectedExit()).thenReturn(true);
        gameOverMenuController.step(game, GUI.ACTION.SELECT, 1000);
        verify(game).setState(any(MenuState.class));
        verify(gameOverMenu).isSelectedStartAgain();
        assertFalse(gameOverMenu.isSelectedStartAgain());
    }
}
