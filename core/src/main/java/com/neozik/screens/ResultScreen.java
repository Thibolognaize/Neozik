package com.neozik.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.Input;
import com.neozik.Main;
import com.neozik.music.Song;

public class ResultScreen extends ScreenAdapter {

    private final Main game;
    private final SpriteBatch batch;
    private final BitmapFont font;
    private final Song song;

    public ResultScreen(Main game, Song song) {
        this.game = game;
        this.song = song;

        batch = new SpriteBatch();
        font = new BitmapFont();
        font.setColor(Color.WHITE);
    }

    @Override
    public void render(float delta) {

        Gdx.gl.glClearColor(0, 0, 0, 1f);
        Gdx.gl.glClear(Gdx.gl.GL_COLOR_BUFFER_BIT);

        batch.begin();
        font.draw(batch, "FIN DU NIVEAU", 100, 500);
        font.draw(batch, "Merci d'avoir joué !", 100, 450);
        font.draw(batch, "(ENTER = Menu)", 100, 400);
        batch.end();

        if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)) {
            song.music.stop();
            song.music.dispose(); // IMPORTANT : dispose de la musique avant de changer d'écran
            game.setScreen(new SongMenuScreen(game));
            dispose();
        }
    }

    @Override
    public void dispose() {
        batch.dispose();
        font.dispose();
        // Ne pas disposer music ici car déjà fait dans render()
    }
}
