import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.game.elements.Enemy;
import com.t13g03.labirinto.model.game.elements.Player;
import com.t13g03.labirinto.model.game.elements.Wall;
import com.t13g03.labirinto.viewer.Viewer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.Mockito;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.argThat;

/*
class ViewerTest{
    private GUI gui;
    private Viewer renderer;
    private MazeBuilder maze;
    private Player player;

    @BeforeEach
    void setUP(){
        maze = new MazeBuilder(41, 41);
        gui = Mockito.mock(GUI.class);
        renderer = new Viewer();
        List<Wall> walls = Arrays.asList(new Wall(1,2), new Wall(2,3));
        maze.setWalls(walls);
        List<Enemy> enemies = Arrays.asList(new Enemy(3,4), new Enemy(15,15));
        maze.setEnemies(enemies);
        player = new Player(10,10);
        maze.setPlayer(player);
    }

    @Test
    void drawWalls() throws IOException{
        renderer.render(gui, maze);
        Mockito.verify(gui, Mockito.times(1)).drawWall(ArgumentMatchers.argThat(pos ->pos.getPosX() == 1 && pos.getPosY() == 2));
        Mockito.verify(gui, Mockito.times(1)).drawWall(ArgumentMatchers.argThat(pos ->pos.getPosX() == 2 && pos.getPosY() == 3));
    }

    @Test
    void drawPlayer() throws IOException{
        renderer.render(gui, maze);
        Mockito.verify(gui, Mockito.times(1)).drawPlayer(ArgumentMatchers.argThat(pos-> pos.getPosX()== 10 && pos.getPosY()==10));
    }

    @Test
    void drawEnemies() throws IOException{
        renderer.render(gui, maze);
        Mockito.verify(gui, Mockito.times(1)).drawEnemy(argThat(pos->pos.getPosX()==3 && pos.getPosY()== 4));
        Mockito.verify(gui, Mockito.times(1)).drawEnemy(argThat(pos->pos.getPosX()==15 && pos.getPosY()== 15));
    }


}*/