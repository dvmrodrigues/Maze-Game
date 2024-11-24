import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import com.t13g03.labirinto.gui.LanternaGUI;
import com.googlecode.lanterna.TextColor;
import com.t13g03.labirinto.model.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;

public class LanternaGUITest {
    private Screen screen;
    private LanternaGUI gui;
    private TextGraphics graphics;

    @BeforeEach
    void setUp() {
        screen = Mockito.mock(Screen.class);
        graphics = Mockito.mock(TextGraphics.class);

        Mockito.when(screen.newTextGraphics()).thenReturn(graphics);

        gui = new LanternaGUI(screen);
    }

    @Test
    void drawPlayer(){
        gui.drawPlayer(new Position(10,10));
        Mockito.verify(graphics, Mockito.times(1)).setForegroundColor(new TextColor.RGB(135, 206, 250));
        Mockito.verify(graphics, Mockito.times(1)).enableModifiers(com.googlecode.lanterna.SGR.BOLD);
        Mockito.verify(graphics, Mockito.times(1)).putString(10, 10, "P");
    }

    @Test
    void drawWall() {
        gui.drawWall(new Position(5, 5));
        Mockito.verify(graphics, Mockito.times(1)).setForegroundColor(new TextColor.RGB(107, 73, 71));
        Mockito.verify(graphics, Mockito.times(1)).enableModifiers(com.googlecode.lanterna.SGR.BOLD);
        Mockito.verify(graphics, Mockito.times(1)).putString(5, 5, "▅");
    }

    @Test
    void drawEnemy() {
        gui.drawEnemy(new Position(15, 15));
        Mockito.verify(graphics, Mockito.times(1)).setForegroundColor(new TextColor.RGB(245, 222, 179));
        Mockito.verify(graphics, Mockito.times(1)).enableModifiers(com.googlecode.lanterna.SGR.BOLD);
        Mockito.verify(graphics, Mockito.times(1)).putString(15, 15, "E");
    }

}
