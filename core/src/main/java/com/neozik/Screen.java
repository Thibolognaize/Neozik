//package com.neozik;
//
//import com.badlogic.gdx.ApplicationListener;
//import com.badlogic.gdx.graphics.Color;
//import com.badlogic.gdx.graphics.Texture;
//import com.badlogic.gdx.graphics.g2d.BitmapFont;
//import com.badlogic.gdx.graphics.g2d.Sprite;
//import com.badlogic.gdx.graphics.g2d.SpriteBatch;
//import com.badlogic.gdx.utils.Array;
//import com.badlogic.gdx.utils.ScreenUtils;
//import com.badlogic.gdx.utils.viewport.FitViewport;
//import com.badlogic.gdx.utils.viewport.ScreenViewport;
//import com.neozik.config.GameConfig;
//import com.neozik.gameplay.Note;
//import com.neozik.gameplay.NoteManager;
//import com.neozik.input.InputManager;
//import com.neozik.input.KeyStateObserver;
//import com.neozik.ui.Button;
//
//public class Screen extends InputManager implements ApplicationListener, KeyStateObserver {
//    private SpriteBatch batch;
//    private Texture background;
//    private Texture textureKeyUp;
//    private Texture textureKeyDown;
//    private Button buttonD, buttonF, buttonJ, buttonK;
//    private ScreenViewport backgroundViewport;
//    private FitViewport gameplayViewport;
//    private Texture noteTexture;
//    private Texture holdNoteBodyTexture;
//    private Texture holdNoteHeadTexture;
//    private BitmapFont font;
//    private Texture gameplayBackground;
//
//    Array<Sprite> notes;
//
//
//
//    @Override
//    public void create() {
//        batch = new SpriteBatch();
//        background = new Texture("bgPic.jpg");
//        backgroundViewport = new ScreenViewport();
//        gameplayBackground = new Texture("gameplayBg.png");
//        gameplayViewport = new FitViewport(400, 900);
//        textureKeyUp = new Texture("key.png");
//        textureKeyDown = new Texture("keyD.png");
//        noteTexture = new Texture("note1.png");
//        holdNoteBodyTexture = new Texture("keyL.png");
//        holdNoteHeadTexture = new Texture("keyT.png");
//        font = new BitmapFont();
//        font.setColor(Color.WHITE);
//
//
//        notes = new Array<>();
//
//
//
//        // Initialisation des boutons
//        buttonD = new Button(textureKeyUp, textureKeyDown, 0, 0);
//        buttonF = new Button(textureKeyUp, textureKeyDown, 100, 0);
//        buttonJ = new Button(textureKeyUp, textureKeyDown, 200, 0);
//        buttonK = new Button(textureKeyUp, textureKeyDown, 300, 0);
//
//        // S'abonner aux changements d'état des touches
//        this.addObserver(this);
//    }
//
//    @Override
//    public void onKeyStateChanged(String pressedKeys) {
//        // Réinitialiser tous les boutons à "non pressé"
//        buttonD.setPressed(false);
//        buttonF.setPressed(false);
//        buttonJ.setPressed(false);
//        buttonK.setPressed(false);
//
//        // Mettre à jour les boutons en fonction des touches pressées
//        if (pressedKeys.contains("D")) buttonD.setPressed(true);
//        if (pressedKeys.contains("F")) buttonF.setPressed(true);
//        if (pressedKeys.contains("J")) buttonJ.setPressed(true);
//        if (pressedKeys.contains("K")) buttonK.setPressed(true);
//    }
//
//    @Override
//    public void resize(int width, int height) {
//        backgroundViewport.update(width, height, true);
//        gameplayViewport.update(width, height, true);
//    }
//
//    @Override
//    public void render() {
//        ScreenUtils.clear(Color.BLACK);
//        backgroundViewport.apply();
//        batch.setProjectionMatrix(backgroundViewport.getCamera().combined);
//        batch.begin();
//        drawBackgroundCover(batch, background, backgroundViewport.getWorldWidth(), backgroundViewport.getWorldHeight());
//        batch.end();
//
//
//    }
//
////    public void renderGameplay(NoteManager noteManager, float currentTime) {
////
////
////        gameplayViewport.apply();
////        batch.setProjectionMatrix(gameplayViewport.getCamera().combined);
////        batch.begin();
////        // --- FOND NOIR DU GAMEPLAY ---
////        batch.draw(gameplayBackground, 0,0);
////
//////        font.draw(batch, "---- HIT LINE ----", 100, GameConfig.HIT_LINE_Y);
////
////        for (Note note : noteManager.getNotes()) {
////            if (note.hit && currentTime - note.endTime > 1000)
////                continue;
////
////            float yStart = GameConfig.HIT_LINE_Y + (note.getTime() - currentTime) * GameConfig.SCROLL_SPEED;
////
////            if (note.isHold()) {
////                float yEnd = GameConfig.HIT_LINE_Y + (note.endTime - currentTime) * GameConfig.SCROLL_SPEED;
////                float height = yEnd - yStart;
////
////                // --- LONGUE NOTE SPRITE DE CORPS ---
////                batch.draw(holdNoteBodyTexture, GameConfig.COLUMN_X[note.getColumn()], yStart + 50, 100, height );
////
////                // --- LONGUE NOTE SPRITE DE DÉBUT ---
////                batch.draw(noteTexture, GameConfig.COLUMN_X[note.getColumn()], yStart, 100, 100);
////
////                // --- LONGUE NOTE SPRITE DE FIN ---
////                batch.draw(holdNoteHeadTexture, GameConfig.COLUMN_X[note.getColumn()], yEnd + 50, 100, 50);
////            } else {
////                // --- TAP NOTE ---
////                batch.draw(noteTexture, GameConfig.COLUMN_X[note.getColumn()], yStart, 100, 100);
////            }
////        }
////        // --- AFFICHAGE DES BOUTONS ---
////        buttonD.draw(batch);
////        buttonF.draw(batch);
////        buttonJ.draw(batch);
////        buttonK.draw(batch);
////        batch.end();
////        // Capturer l'entrée (ce qui déclenchera notifyObservers)
////        captureInput();
////    }
//
//    private void drawBackgroundCover(SpriteBatch batch, Texture bg, float screenW, float screenH) {
//        float imgW = bg.getWidth();
//        float imgH = bg.getHeight();
//
//        float scaleX = screenW / imgW;
//        float scaleY = screenH / imgH;
//        float scale = Math.max(scaleX, scaleY);
//
//        float drawW = imgW * scale;
//        float drawH = imgH * scale;
//
//        float drawX = (screenW - drawW) / 2f;
//        float drawY = (screenH - drawH) / 2f;
//
//        batch.draw(bg, drawX, drawY, drawW, drawH);
//
//    }
//
//
//
//
//    @Override
//    public void pause() {
//        // Invoked when your application is paused.
//    }
//
//    @Override
//    public void resume() {
//        // Invoked when your application is resumed after pause.
//    }
//
//    @Override
//    public void dispose() {
//        batch.dispose();
//        background.dispose();
//        textureKeyUp.dispose();
//        textureKeyDown.dispose();
//    }
//
//}
