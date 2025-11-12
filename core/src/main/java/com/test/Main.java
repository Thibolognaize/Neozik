package com.test;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main implements ApplicationListener {

    SpriteBatch batch;
    Texture background;
    Texture noteTexture;
    Texture key;
    Texture keyDown;
    Texture currentTexture1;
    Texture currentTexture2;
    Texture currentTexture3;
    Texture currentTexture4;

    ScreenViewport backgroundViewport; // plein écran réel
    FitViewport gameplayViewport;      // zone de jeu fixe

    Array<Sprite> notes;



    @Override
    public void create() {
        batch = new SpriteBatch();
        background = new Texture("bgPic.jpg");

        backgroundViewport = new ScreenViewport();
        gameplayViewport   = new FitViewport(400, 900);
        noteTexture = new Texture("note1.png");
        key = new Texture("key.png");
        keyDown = new Texture("keyD.png");
        currentTexture1 = key;
        currentTexture2 = key;
        currentTexture3 = key;
        currentTexture4 = key;

        notes = new Array<>();

        createNote();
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
        scroll();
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
   private void keyStatus(){

       currentTexture1 = Gdx.input.isKeyPressed(Input.Keys.D) ? keyDown : key;
       currentTexture2 = Gdx.input.isKeyPressed(Input.Keys.F) ? keyDown : key;
       currentTexture3 = Gdx.input.isKeyPressed(Input.Keys.J) ? keyDown : key;
       currentTexture4 = Gdx.input.isKeyPressed(Input.Keys.K) ? keyDown : key;



        gameplayViewport.apply();
        batch.setProjectionMatrix(gameplayViewport.getCamera().combined);
        batch.begin();
        batch.draw(currentTexture1, 0, 0);
        batch.draw(currentTexture2, 100, 0);
        batch.draw(currentTexture3, 200, 0);
        batch.draw(currentTexture4, 300, 0);
       for (Sprite noteSprite : notes){
           noteSprite.draw(batch);
       }
        batch.end();


   }

   private void createNote(){
    float gameplayWidth = gameplayViewport.getWorldWidth();
    float gameplayHeight = gameplayViewport.getWorldHeight();
    float noteWidth = 100;
    float noteHeight = 100;
    int[] xrandom = {0, 100, 200, 300};

    Sprite noteSprite = new Sprite(noteTexture);
    noteSprite.setX(0);
    noteSprite.setY(gameplayHeight);
    noteSprite.setSize(noteWidth, noteHeight);
    notes.add(noteSprite);
   }

   private void scroll(){
        float delta = Gdx.graphics.getDeltaTime();
        for (Sprite noteSprite : notes){
            noteSprite.translateY(-500f * delta);
        }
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
