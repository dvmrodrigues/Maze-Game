package com.t13g03.labirinto.controller.sound;

import com.t13g03.labirinto.model.sound.Sound;

public class SoundManager {
    private static SoundManager soundManager;
    private Sound playerHit;
    private Sound levelPassedSound;
    private Sound levelOverSound;
    private Sound lifeSound;
    private Sound keySound;
    private Sound boostSound;
    private Sound optionSound;
    private Sound silentSound;


    private SoundManager() {
        playerHit = new Sound("src/main/resources/sound/playerhit.wav");
        levelPassedSound = new Sound("src/main/resources/sound/levelpassed.wav");
        levelOverSound = new Sound("src/main/resources/sound/gameover.wav");
        lifeSound = new Sound("src/main/resources/sound/lifesound.wav");
        keySound = new Sound("src/main/resources/sound/keysound.wav");
        boostSound = new Sound("src/main/resources/sound/boost.wav");
        optionSound = new Sound("src/main/resources/sound/click.wav");
        silentSound = new Sound("src/main/resources/sound/silence.wav");
    }


    public static SoundManager getSoundManager() {
        if (soundManager == null) {
            soundManager = new SoundManager();
        }
        return soundManager;
    }

    public void playSound(String option) {
        switch(option){
            case "playerhit":
                playerHit.play();
                break;
            case "levelpassed":
                levelPassedSound.play();
                break;
            case "gameover":
                levelOverSound.play();
                break;
            case "lifesound":
                lifeSound.play();
                break;
            case "keysound":
                keySound.play();
                break;
            case "boostsound":
                boostSound.play();
                break;
            case "optionsound":
                optionSound.play();
                break;
            case "silentsound":
                silentSound.play();
                break;
            default:
                break;
        }
    }

    public void stopAllSounds() {
        playerHit.stop();
        levelPassedSound.stop();
        levelOverSound.stop();
        lifeSound.stop();
        keySound.stop();
        boostSound.stop();
        optionSound.stop();
        silentSound.stop();
    }

    public void setBoostSound(Sound boostSound) {
        this.boostSound = boostSound;
    }

    public void setKeySound(Sound keySound) {
        this.keySound = keySound;
    }

    public void setLevelPassedSound(Sound levelPassedSound) {
        this.levelPassedSound = levelPassedSound;
    }
    public void setLevelOverSound(Sound levelOverSound) {
        this.levelOverSound = levelOverSound;
    }
    public void setLifeSound(Sound lifeSound) {
        this.lifeSound = lifeSound;
    }

    public void setOptionSound(Sound optionSound) {
        this.optionSound = optionSound;
    }

    public void setSilentSound(Sound silentSound) {
        this.silentSound = silentSound;
    }
    public void setPlayerHit(Sound playerHitSound) {
        this.playerHit= playerHitSound;
    }
}
