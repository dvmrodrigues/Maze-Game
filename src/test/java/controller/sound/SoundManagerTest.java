package controller.sound;

import com.t13g03.labirinto.controller.sound.SoundManager;
import com.t13g03.labirinto.model.sound.Sound;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


public class SoundManagerTest {

    private SoundManager soundManager;
    private Sound mockPlayerHit;
    private Sound mockLevelPassedSound;
    private Sound mockLevelOverSound;
    private Sound mockLifeSound;
    private Sound mockKeySound;
    private Sound mockBoostSound;
    private Sound mockOptionSound;
    private Sound mockSilentSound;

    @BeforeEach
    public void setUp() {
        mockPlayerHit = mock(Sound.class);
        mockLevelPassedSound = mock(Sound.class);
        mockLevelOverSound = mock(Sound.class);
        mockLifeSound = mock(Sound.class);
        mockKeySound = mock(Sound.class);
        mockBoostSound = mock(Sound.class);
        mockOptionSound = mock(Sound.class);
        mockSilentSound = mock(Sound.class);
        soundManager = SoundManager.getSoundManager();
        soundManager.setBoostSound(mockBoostSound);
        soundManager.setOptionSound(mockOptionSound);
        soundManager.setSilentSound(mockSilentSound);
        soundManager.setLevelPassedSound(mockLevelPassedSound);
        soundManager.setLevelOverSound(mockLevelOverSound);
        soundManager.setLifeSound(mockLifeSound);
        soundManager.setKeySound(mockKeySound);
        soundManager.setPlayerHit(mockPlayerHit);
    }

    @Test
    public void testPlayPlayerHitSound() {
        soundManager.playSound("playerhit");
        verify(mockPlayerHit).play();
    }

    @Test
    public void testPlayLevelPassedSound() {
        soundManager.playSound("levelpassed");
        verify(mockLevelPassedSound).play();
    }

    @Test
    public void testPlayGameOverSound() {
        soundManager.playSound("gameover");
        verify(mockLevelOverSound).play();
    }

    @Test
    public void testPlayLifeSound() {
        soundManager.playSound("lifesound");
        verify(mockLifeSound).play();
    }

    @Test
    public void testPlayKeySound() {
        soundManager.playSound("keysound");
        verify(mockKeySound).play();
    }

    @Test
    public void testPlaySilentSound() {
        soundManager.playSound("silentsound");
        verify(mockSilentSound).play();
    }

    @Test
    public void testPlayOptionSound() {
        soundManager.playSound("optionsound");
        verify(mockOptionSound).play();
    }

    @Test
    public void testPlayBoostSound() {
        soundManager.playSound("boostsound");
        verify(mockBoostSound).play();
    }


    @Test
    public void testStopAllSounds() {
        soundManager.stopAllSounds();

        verify(mockPlayerHit, times(1)).stop();
        verify(mockLevelPassedSound, times(1)).stop();
        verify(mockLevelOverSound, times(1)).stop();
        verify(mockLifeSound, times(1)).stop();
        verify(mockKeySound, times(1)).stop();
        verify(mockBoostSound, times(1)).stop();
        verify(mockOptionSound, times(1)).stop();
        verify(mockSilentSound, times(1)).stop();
    }
}
