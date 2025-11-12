package com.neozik;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

/** {@link ApplicationListener} implementation shared by all platforms. */
public class Screen extends InputManager implements ApplicationListener  {

    private SpriteBatch batch;
    private Texture background;
    //private Texture note;
    private Texture textureKeyUp;
    private Texture textureKeyDown;
    private Texture textureD;
    private Texture textureF;
    private Texture textureJ;
    private Texture textureK;

    ScreenViewport backgroundViewport; // plein écran réel
    FitViewport gameplayViewport;      // zone de jeu fixe

    @Override
    public void create() {
        batch = new SpriteBatch();
        background = new Texture("bgPic.jpg");

        backgroundViewport = new ScreenViewport();
        gameplayViewport   = new FitViewport(400, 900);
        //note = new Texture("note1.png");
        textureKeyUp = new Texture("key.png");
        textureKeyDown = new Texture("keyD.png");

        // Les textures par défaut pour les 4 touches
        this.textureD = textureKeyUp;
        this.textureF = textureKeyUp;
        this.textureJ = textureKeyUp;
        this.textureK = textureKeyUp;
    }

    @Override
    public void resize(int width, int height) {
        backgroundViewport.update(width, height, true);
        gameplayViewport.update(width, height, true);
    }

    @Override
    public void render() {
        draw();
        keyStatus();
    }

    private void draw(){
        ScreenUtils.clear(Color.BLACK);

        // --- 1) BACKGROUND ---
        backgroundViewport.apply();
        batch.setProjectionMatrix(backgroundViewport.getCamera().combined);
        batch.begin();
        drawBackgroundCover(
            batch,
            background,
            backgroundViewport.getWorldWidth(),
            backgroundViewport.getWorldHeight()
        );
        batch.end();

    }

    private void drawBackgroundCover(SpriteBatch batch, Texture bg, float screenW, float screenH) {
        float imgW = bg.getWidth();
        float imgH = bg.getHeight();

        float scaleX = screenW / imgW;
        float scaleY = screenH / imgH;
        float scale = Math.max(scaleX, scaleY);

        float drawW = imgW * scale;
        float drawH = imgH * scale;

        float drawX = (screenW - drawW) / 2f;
        float drawY = (screenH - drawH) / 2f;

        batch.draw(bg, drawX, drawY, drawW, drawH);

    }
    // --- 2) GAMEPLAY ---
    private void keyStatus() {
        String keys = captureInput();
        // Réinitialiser les textures à leur état par défaut
        textureD = textureKeyUp;
        textureF = textureKeyUp;
        textureJ = textureKeyUp;
        textureK = textureKeyUp;

        // Mettre à jour les textures pour les touches pressées
        if (keys.contains("D")) {
            textureD = textureKeyDown;
        }
        if (keys.contains("F")) {
            textureF = textureKeyDown;
        }
        if (keys.contains("J")) {
            textureJ = textureKeyDown;
        }
        if (keys.contains("K")) {
            textureK = textureKeyDown;
        }

        gameplayViewport.apply();
        batch.setProjectionMatrix(gameplayViewport.getCamera().combined);
        batch.begin();
        batch.draw(textureD, 0, 0);
        batch.draw(textureF, 100, 0);
        batch.draw(textureJ, 200, 0);
        batch.draw(textureK, 300, 0);
        batch.end();
    }


    @Override
    public void pause() {
        // Invoked when your application is paused.
    }

    @Override
    public void resume() {
        // Invoked when your application is resumed after pause.
    }

    @Override
    public void dispose() {
        // Destroy application's resources here.
    }

}
