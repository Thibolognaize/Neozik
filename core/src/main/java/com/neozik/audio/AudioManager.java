package com.neozik.audio;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;

public class AudioManager {

    private Music themeMusic;

    public void playTheme() {
        if (themeMusic == null) {
            themeMusic = Gdx.audio.newMusic(Gdx.files.internal("neozik-theme.mp3"));
            themeMusic.setLooping(true);
            themeMusic.setVolume(1f);
        }

        if (!themeMusic.isPlaying()) {
            themeMusic.play();
        }
    }

    public void stopTheme() {
        if (themeMusic != null) {
            themeMusic.stop();
        }
    }

    public void dispose() {
        if (themeMusic != null) themeMusic.dispose();
    }

    public Music getTheme() {
        if (themeMusic == null) {
            playTheme();
        }
        return themeMusic;
    }
}
