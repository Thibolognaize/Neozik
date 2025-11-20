package com.neozik;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Graphics;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.neozik.screens.IntroScreen;
import com.neozik.screens.MenuScreen;

public class Main extends Game {
    public SpriteBatch batch;

    @Override
    public void create() {
        // Récupère le mode d'affichage de l'écran (résolution + fréquence)
        Graphics.DisplayMode mode = Gdx.graphics.getDisplayMode();

        // Passe en plein écran natif
//        Gdx.graphics.setFullscreenMode(mode); //fullscreen
        Gdx.graphics.setWindowedMode(1280, 720);
        setScreen(new IntroScreen(this));
    }
}
