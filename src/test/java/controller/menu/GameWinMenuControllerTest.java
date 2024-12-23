package controller.menu;

import com.t13g03.labirinto.Game;
import com.t13g03.labirinto.controller.menu.GameWinMenuController;
import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.menu.GameWinMenu;
import com.t13g03.labirinto.states.MenuState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class GameWinMenuControllerTest {
    private GameWinMenuController gameWinMenuController;
    private Game game;
    private GameWinMenu menu;

    @BeforeEach
    void setUp(){
        menu = mock(GameWinMenu.class);
        game = mock(Game.class);
        gameWinMenuController = new GameWinMenuController(menu);
    }

    @Test
    void testEscape(){
        gameWinMenuController.step(game, GUI.ACTION.ESCAPE, 1000);
        verify(game).setState(any(MenuState.class));
        verifyNoMoreInteractions(game);
    }

    @Test
    void noAction(){
        gameWinMenuController.step(game, GUI.ACTION.NONE, 1000);
        verifyNoMoreInteractions(game);
    }

    @Test
    void testSelect(){
        gameWinMenuController.step(game, GUI.ACTION.SELECT, 1000);
        verify(game).setState(any(MenuState.class));
    }
}
