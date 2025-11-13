package com.neozik;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

public class Screen extends InputManager implements ApplicationListener, KeyStateObserver {
    private SpriteBatch batch;
    private Texture background;
    private Texture textureKeyUp;
    private Texture textureKeyDown;
    private Button buttonD, buttonF, buttonJ, buttonK;
    private ScreenViewport backgroundViewport;
    private FitViewport gameplayViewport;

    Array<Sprite> notes;



    @Override
    public void create() {
        batch = new SpriteBatch();
        background = new Texture("bgPic.jpg");
        backgroundViewport = new ScreenViewport();
        gameplayViewport = new FitViewport(400, 900);
        textureKeyUp = new Texture("key.png");
        textureKeyDown = new Texture("keyD.png");

        // Initialisation des boutons
        buttonD = new Button(textureKeyUp, textureKeyDown, 0, 0);
        buttonF = new Button(textureKeyUp, textureKeyDown, 100, 0);
        buttonJ = new Button(textureKeyUp, textureKeyDown, 200, 0);
        buttonK = new Button(textureKeyUp, textureKeyDown, 300, 0);

        // S'abonner aux changements d'état des touches
        this.addObserver(this);
    }

    @Override
    public void onKeyStateChanged(String pressedKeys) {
        // Réinitialiser tous les boutons à "non pressé"
        buttonD.setPressed(false);
        buttonF.setPressed(false);
        buttonJ.setPressed(false);
        buttonK.setPressed(false);

        // Mettre à jour les boutons en fonction des touches pressées
        if (pressedKeys.contains("D")) buttonD.setPressed(true);
        if (pressedKeys.contains("F")) buttonF.setPressed(true);
        if (pressedKeys.contains("J")) buttonJ.setPressed(true);
        if (pressedKeys.contains("K")) buttonK.setPressed(true);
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

        // Dessiner le fond
        backgroundViewport.apply();
        batch.setProjectionMatrix(backgroundViewport.getCamera().combined);
        batch.begin();
        drawBackgroundCover(batch, background, backgroundViewport.getWorldWidth(), backgroundViewport.getWorldHeight());
        batch.end();

        // Dessiner les boutons
        gameplayViewport.apply();
        batch.setProjectionMatrix(gameplayViewport.getCamera().combined);
        batch.begin();
        buttonD.draw(batch);
        buttonF.draw(batch);
        buttonJ.draw(batch);
        buttonK.draw(batch);
        batch.end();

        // Capturer l'entrée (ce qui déclenchera notifyObservers)
        captureInput();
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
        batch.dispose();
        background.dispose();
        textureKeyUp.dispose();
        textureKeyDown.dispose();
    }

}
