package com.neozik.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.Input;
import com.neozik.Main;

public class ResultScreen extends ScreenAdapter {

    private final Main game;
    private final SpriteBatch batch;
    private final BitmapFont font;
    private final Music music;

    public ResultScreen(Main game, Music music) {
        this.game = game;            // IMPORTANT : tu avais oublié ça
        this.batch = new SpriteBatch();
        this.font = new BitmapFont();
        this.music = music;
        font.setColor(Color.WHITE);
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0, 1f);
        Gdx.gl.glClear(Gdx.gl.GL_COLOR_BUFFER_BIT);

        batch.begin();
        font.draw(batch, "FIN DU NIVEAU", 100, 500);
        font.draw(batch, "Merci d'avoir joué !", 100, 450);
        font.draw(batch, "(Appuyez sur ENTER pour revenir au menu)", 100, 400);
        batch.end();

        if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)) {
            game.setScreen(new MenuScreen(game));
            music.dispose();
        }
    }

    @Override
    public void dispose() {
        batch.dispose();
        font.dispose();

    }
}
