package controller.menu;

import com.t13g03.labirinto.Game;
import com.t13g03.labirinto.controller.menu.LevelPassedMenuController;
import com.t13g03.labirinto.controller.sound.SoundManager;
import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.menu.LevelPassedMenu;
import com.t13g03.labirinto.model.sound.Sound;
import com.t13g03.labirinto.states.GameState;
import com.t13g03.labirinto.states.LevelPassedMenuState;
import com.t13g03.labirinto.states.MenuState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.Mockito.*;

public class LevelPassedMenuControllerTest {
    private LevelPassedMenuController levelPassedMenuController;
    private Game game;
    private LevelPassedMenu levelPassedMenu;
    private SoundManager soundManager;
    private Sound mockOptionSound;

    @BeforeEach
    void setUp(){
        levelPassedMenu = mock(LevelPassedMenu.class);
        game = mock(Game.class);
        levelPassedMenuController = new LevelPassedMenuController(levelPassedMenu);
        soundManager = SoundManager.getSoundManager();
        mockOptionSound = mock(Sound.class);
        soundManager.setOptionSound(mockOptionSound);
    }
    @Test
    void testMoveUp(){
        levelPassedMenuController.step(game, GUI.ACTION.UP, 1000);
        verify(levelPassedMenu,never()).nextOption();
        verify(levelPassedMenu, never()).isSelectedContinue();
        verify(levelPassedMenu, never()).isSelectedExit();
        verify(levelPassedMenu).previousOption();
        verify(mockOptionSound).play();
    }

    @Test
    void testMoveDown(){
        levelPassedMenuController.step(game, GUI.ACTION.DOWN, 1000);
        verify(levelPassedMenu).nextOption();
        verify(levelPassedMenu, never()).isSelectedContinue();
        verify(levelPassedMenu, never()).isSelectedExit();
        verify(levelPassedMenu,never()).previousOption();
        verify(mockOptionSound).play();
    }

    @Test
    void testEscape(){
        levelPassedMenuController.step(game, GUI.ACTION.ESCAPE,1000);
        verify(game).setState(any(MenuState.class));
        verify(mockOptionSound,never()).play();
    }

    @Test
    void testSelectedContinue(){
        LevelPassedMenuState state = mock(LevelPassedMenuState.class);
        when(game.getState()).thenReturn(state);
        when(state.getCurrentLevel()).thenReturn(2);
        when(levelPassedMenu.isSelectedContinue()).thenReturn(true);
        levelPassedMenuController.step(game, GUI.ACTION.SELECT, 1000);
        verify(game).setState(argThat(stateArg -> stateArg instanceof GameState && ((GameState) stateArg).getMaze().getLevel() == 3));
        verify(levelPassedMenu, never()).isSelectedExit();
    }

    @Test
    void noAction(){
        levelPassedMenuController.step(game, GUI.ACTION.NONE, 1000);
        verify(mockOptionSound,never()).play();
        verify(levelPassedMenu,never()).nextOption();
        verify(levelPassedMenu,never()).previousOption();
        verify(levelPassedMenu,never()).isSelectedContinue();
    }

    @Test
    void testSelectExit() {
        when(levelPassedMenu.isSelectedExit()).thenReturn(true);
        levelPassedMenuController.step(game, GUI.ACTION.SELECT, 1000);
        verify(game).setState(any(MenuState.class));
        verify(levelPassedMenu).isSelectedContinue();
        assertFalse(levelPassedMenu.isSelectedContinue());
    }
}
