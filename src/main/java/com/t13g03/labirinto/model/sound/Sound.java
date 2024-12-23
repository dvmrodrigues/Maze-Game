package com.t13g03.labirinto.model.sound;

import javax.sound.sampled.*;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Sound {
    private Clip clip;

    public Sound(String fileName) {
        Path path = Paths.get(fileName);
        try{
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(path.toFile());
            clip = AudioSystem.getClip();
            clip.open(audioInputStream);
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            throw new RuntimeException(e);
        }

    }

    public Sound(Clip clip) {
        this.clip = clip;
    }

    public void play() {
        if(clip.isRunning()) {
            clip.stop();
        }
        clip.setFramePosition(0);
        clip.start();
    }

    public void stop() {
        if (clip.isRunning()) {
            clip.stop();
        }
    }

    public void close() {
        clip.close();
    }
    public boolean isPlaying() {
        return clip.isRunning();
    }
}