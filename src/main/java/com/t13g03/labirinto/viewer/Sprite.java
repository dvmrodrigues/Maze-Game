package com.t13g03.labirinto.viewer;

import com.t13g03.labirinto.gui.GUI;
import com.t13g03.labirinto.model.Position;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Sprite {
    private BufferedImage image;

    public Sprite(String path) throws IOException{
        this.image = ImageIO.read(new File(path));
    }

    public void draw(GUI gui, Position position){
        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                int rgb = image.getRGB(x, y);
                Color color = new Color(rgb, true);

                String colorHex = String.format("#%02x%02x%02x", color.getRed(), color.getGreen(), color.getBlue());

                if (color.getAlpha() > 0) {
                    gui.fillCell(position.getPosX() + x, position.getPosY() + y, colorHex);
                }
            }
        }
    }

}
