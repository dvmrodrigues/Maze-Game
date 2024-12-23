package controller.menu;

import com.t13g03.labirinto.Game;
import com.t13g03.labirinto.controller.menu.MenuController;
import com.t13g03.labirinto.controller.sound.SoundManager;
import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.menu.Menu;
import com.t13g03.labirinto.model.sound.Sound;
import com.t13g03.labirinto.states.GameState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

public class MenuControllerTest {
    private Menu menu;
    private Game game;
    private MenuController menuController;
    private SoundManager soundManager;
    private Sound mockOptionSound;

    @BeforeEach
    void setUp(){
        menu = mock(Menu.class);
        game = mock(Game.class);
        soundManager = SoundManager.getSoundManager();
        mockOptionSound = mock(Sound.class);
        soundManager.setOptionSound(mockOptionSound);
        menuController = new MenuController(menu);
    }

    @Test
    void testMoveUp(){
        menuController.step(game, GUI.ACTION.UP, 1000);
        verify(menu).previousOption();
        verify(mockOptionSound).play();
    }

    @Test
    void testMoveDown(){
        menuController.step(game, GUI.ACTION.DOWN, 1000);
        verify(menu).nextOption();
        verify(mockOptionSound).play();
    }

    @Test
    void testEscape(){
        menuController.step(game, GUI.ACTION.ESCAPE, 1000);
        verify(menu).setShowingInstructions(false);
        verify(mockOptionSound,never()).play();
    }

    @Test
    void testSelectedStart(){
        when(menu.isSelectedStart()).thenReturn(true);
        menuController.step(game, GUI.ACTION.SELECT, 1000);
        verify(game).setState(any(GameState.class));
    }

    @Test
    void testSelectedInstructions(){
        when(menu.isSelectedInstructions()).thenReturn(true);
        menuController.step(game, GUI.ACTION.SELECT, 1000);
        verify(menu).setShowingInstructions(true);
        verify(mockOptionSound,never()).play();
    }

    @Test
    void noAction(){
        menuController.step(game, GUI.ACTION.NONE, 1000);
        verify(mockOptionSound,never()).play();
        verify(menu,never()).previousOption();
        verify(menu,never()).nextOption();
        verify(menu,never()).setShowingInstructions(true);
        verify(menu,never()).setShowingInstructions(false);
    }




}

