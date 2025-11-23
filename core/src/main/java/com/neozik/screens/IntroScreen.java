package com.neozik.screens;

import com.badlogic.gdx.*;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.*;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.neozik.Main;

public class IntroScreen implements Screen {

    private final Main game;
    private SpriteBatch batch;
    private Texture welcome;
    private FitViewport viewport;

    private float alpha = 0f;
    private float timer = 0f;

    private enum State { FADE_IN, WAIT, FADE_OUT, END }
    private State state = State.FADE_IN;

    public IntroScreen(Main game) {
        this.game = game;
    }

    @Override
    public void show() {
        batch = new SpriteBatch();
        welcome = new Texture("welcome to neozik.png");

        viewport = new FitViewport(1280, 720);

        game.audio.playTheme();
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(Color.BLACK);

        timer += delta;

        switch(state) {
            case FADE_IN:
                alpha += delta * 1.5f;
                if (alpha >= 1) { alpha = 1; state = State.WAIT; timer = 0; }
                break;
            case WAIT:
                if (timer >= 1.5f) state = State.FADE_OUT;
                break;
            case FADE_OUT:
                alpha -= delta * 1.2f;
                if (alpha <= 0) { alpha = 0; state = State.END; }
                break;
            case END:
                game.setScreen(new MenuScreen(game));
                dispose();
                return;
        }

        viewport.apply();
        batch.setProjectionMatrix(viewport.getCamera().combined);

        batch.begin();

        batch.setColor(1, 1, 1, alpha);

        float w = viewport.getWorldWidth();
        float h = viewport.getWorldHeight();
        float lw = welcome.getWidth();
        float lh = welcome.getHeight();

        float x = w / 2f - lw / 2f;
        float y = h / 2f - lh / 2f;

        batch.draw(welcome, x, y);

        batch.setColor(Color.WHITE);
        batch.end();
    }

    @Override
    public void resize(int w, int h) {
        viewport.update(w, h, true);
    }

    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}

    @Override
    public void dispose() {
        batch.dispose();
        welcome.dispose();
    }
}
