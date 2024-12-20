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
        } catch (UnsupportedAudioFileException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (LineUnavailableException e) {
            throw new RuntimeException(e);
        }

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
    public void loop() {
        if (clip.isRunning()) {
            clip.stop();
        }
        clip.setFramePosition(0);
        clip.loop(Clip.LOOP_CONTINUOUSLY);
    }

    public void close() {
        clip.close();
    }
    public boolean isPlaying() {
        return clip.isRunning();
    }
}