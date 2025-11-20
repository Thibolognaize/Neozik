package com.neozik.screens;

import com.badlogic.gdx.*;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.*;
import com.badlogic.gdx.utils.ScreenUtils;
import com.neozik.Main;

public class IntroScreen implements Screen {

    private final Main game;
    private SpriteBatch batch;

    private Texture welcome;
    private Music introMusic;

    private float alpha = 0f;          // transparence logo
    private float timer = 0f;

    private enum State { FADE_IN, WAIT, FADE_OUT, END }
    private State state = State.FADE_IN;

    public IntroScreen(Main game) {
        this.game = game;
    }

    @Override
    public void show() {
        batch = new SpriteBatch();

        welcome = new Texture("welcome to neozik.png");         // ton logo
        introMusic = Gdx.audio.newMusic(Gdx.files.internal("neozik-theme.mp3"));

        introMusic.setVolume(1f);
        introMusic.play();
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

                game.setScreen(new MenuScreen(game, introMusic));
                dispose();
                return;
        }

        // Affichage du logo
        batch.begin();

        batch.setColor(1, 1, 1, alpha);

        float w = Gdx.graphics.getWidth();
        float h = Gdx.graphics.getHeight();

        float lw = welcome.getWidth();
        float lh = welcome.getHeight();

        batch.draw(welcome,
            w / 2f - lw / 2f,
            h / 2f - lh / 2f
        );

        batch.setColor(Color.WHITE);
        batch.end();
    }

    @Override public void resize(int w, int h) {}
    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}

    @Override
    public void dispose() {
        batch.dispose();
        welcome.dispose();
    }
}
