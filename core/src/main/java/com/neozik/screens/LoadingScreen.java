package com.neozik.screens;

import com.badlogic.gdx.*;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.*;
import com.badlogic.gdx.utils.ScreenUtils;
import com.neozik.Main;

public class LoadingScreen implements Screen {

    private final Main game;
    private SpriteBatch batch;



    private float alpha = 0f;          // transparence logo
    private float timer = 0f;

    private enum State { FADE_IN, WAIT, FADE_OUT, END }
    private State state = State.FADE_IN;

    public LoadingScreen(Main game) {
        this.game = game;
    }

    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(Color.BLACK);

        timer += delta;

        // Animation séquentielle
        switch(state) {

            case FADE_IN:
                alpha += delta * 1.5f;  // vitesse fade in
                if (alpha >= 1f) {
                    alpha = 1f;
                    state = State.WAIT;
                    timer = 0f;
                }
                break;

            case WAIT:
                if (timer >= 1.5f) {    // durée d'affichage
                    state = State.FADE_OUT;
                }
                break;

            case FADE_OUT:
                alpha -= delta * 1.2f;
                if (alpha <= 0f) {
                    alpha = 0f;
                    state = State.END;
                }
                break;

            case END:

                game.setScreen(new SongMenuScreen(game));
                dispose();
                return;
        }


    }

    @Override public void resize(int w, int h) {}
    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}

    @Override
    public void dispose() {
        batch.dispose();

    }
}
