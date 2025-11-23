package com.neozik.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.viewport.FitViewport;

import com.neozik.Main;
import com.neozik.performance.ResultData;

public class ResultScreen extends ScreenAdapter {

    private final Main game;
    private final SpriteBatch batch;
    private final BitmapFont font;
    private final ResultData data;

    private Texture rankSS, rankS, rankA, rankB, rankC, rankD;

    private FitViewport viewport;

    public ResultScreen(Main game, ResultData data) {
        this.game = game;
        this.data = data;

        batch = new SpriteBatch();
        font = new BitmapFont();
        font.setColor(Color.WHITE);

        viewport = new FitViewport(1280, 720);

        rankSS = new Texture("ranking-S-plus.png");
        rankS  = new Texture("ranking-S.png");
        rankA  = new Texture("ranking-A.png");
        rankB  = new Texture("ranking-B.png");
        rankC  = new Texture("ranking-C.png");
        rankD  = new Texture("ranking-D.png");
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        viewport.apply();
        batch.setProjectionMatrix(viewport.getCamera().combined);

        batch.begin();

        Texture rank = getRankTexture();
        batch.draw(rank, 100, 400, 200, 200);

        font.getData().setScale(2f);
        font.draw(batch, "Score : " + data.score, 350, 550);
        font.draw(batch, "Accuracy : " + String.format("%.2f", data.accuracy) + "%", 350, 500);
        font.draw(batch, "Max Combo : " + data.maxCombo, 350, 450);

        font.getData().setScale(1.5f);
        font.draw(batch, "Marvelous : " + data.marv, 350, 380);
        font.draw(batch, "Perfect : "   + data.perf, 350, 350);
        font.draw(batch, "Great : "     + data.great, 350, 320);
        font.draw(batch, "Good : "      + data.good, 350, 290);
        font.draw(batch, "Bad : "       + data.bad, 350, 260);
        font.draw(batch, "Miss : "      + data.miss, 350, 230);

        font.draw(batch, "(ENTER = Menu)", 350, 150);

        batch.end();

        if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)) {
            data.song.music.stop();
            data.song.music.dispose();
            game.setScreen(new SongMenuScreen(game));
            dispose();
        }
    }

    private Texture getRankTexture() {
        switch (data.rank) {
            case "SS": return rankSS;
            case "S":  return rankS;
            case "A":  return rankA;
            case "B":  return rankB;
            case "C":  return rankC;
            default:   return rankD;
        }
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);
    }

    @Override
    public void dispose() {
        batch.dispose();
        font.dispose();

        rankSS.dispose();
        rankS.dispose();
        rankA.dispose();
        rankB.dispose();
        rankC.dispose();
        rankD.dispose();
    }
}
