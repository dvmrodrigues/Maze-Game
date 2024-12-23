package com.t13g03.labirinto.model.sound;

import com.t13g03.labirinto.model.sound.Sound;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javax.sound.sampled.Clip;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class SoundTest {
    private Clip mockClip;
    private Sound sound;

    @BeforeEach
    public void setUp() {
        mockClip = mock(Clip.class);
        sound = new Sound(mockClip);
    }

    @Test
    public void testPlay() {
        when(mockClip.isRunning()).thenReturn(false);
        sound.play();

        verify(mockClip).isRunning();
        verify(mockClip).setFramePosition(0);
        verify(mockClip).start();
    }

    @Test
    public void testStop() {
        when(mockClip.isRunning()).thenReturn(true);
        sound.stop();
        verify(mockClip).isRunning();
        verify(mockClip).stop();
    }

    @Test
    public void testClose() {
        sound.close();
        verify(mockClip).close();
    }

    @Test
    public void testIsPlaying() {
        when(mockClip.isRunning()).thenReturn(true);
        assertTrue(sound.isPlaying());
        verify(mockClip).isRunning();
    }

    @Test
    public void errorLoading() {
        assertThrows(RuntimeException.class, () -> new Sound("src/test/resources/sound/error.wav"));
    }

    @Test
    public void stopsWhenIsPlaying() {
        Clip mockClip = mock(Clip.class);
        when(mockClip.isRunning()).thenReturn(true);
        sound = new Sound(mockClip);
        sound.play();
        verify(mockClip).isRunning();
        verify(mockClip).stop();
        verify(mockClip).setFramePosition(0);
        verify(mockClip).start();
    }
}
