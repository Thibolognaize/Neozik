package com.neozik.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.neozik.Main;
import com.neozik.config.GameConfig;

import com.neozik.gameplay.*;

import com.neozik.input.InputManager;
import com.neozik.input.KeyPressObserver;
import com.neozik.input.KeyStateObserver;

import com.neozik.music.Song;
import com.neozik.music.SongLoader;
import com.neozik.ui.Button;

import com.badlogic.gdx.graphics.Texture;
import com.neozik.screens.SongMenuScreen;
import com.neozik.performance.ResultData;


import java.util.Iterator;

/**
 * Main gameplay screen responsible for rendering notes, processing input,
 * updating timers, and managing scoring logic. This class handles both
 * tap notes and hold notes while interacting with the InputManager.
 */
public class GameplayScreen extends ScreenAdapter implements KeyStateObserver, KeyPressObserver {

    //  VARIABLE : GENERAL
    private final Main game;
    private final Song song;
    private SpriteBatch batch;
    private Texture mapBackground;
    private ScreenViewport mapBackgroundViewport;
    private Texture gameplayBackground;
    private Texture D, F, J, K;
    private Texture columnLine;
    private Button buttonD, buttonF, buttonJ, buttonK;
    private FitViewport viewport;
    private NoteManager noteManager;
    private NoteRenderer noteRenderer;
    private final InputManager inputManager;
    private ShapeRenderer shapeRenderer;
    private Music music;
    private BitmapFont font;

    //  VARIABLE : TIMING SYSTEM
    private float currentTime = 0f;
    private final float START_DELAY = 2000f;
    private float manualTimer = 0f;
    private boolean musicStarted = false;

    //  VARIABLE : START TRANSITION
    private final float VIEWPORT_DELAY = 1000f;
    private float viewportTimer = 0f;
    private float gameplayAlpha = 0f;
    private boolean gameplayVisible = false;
    private float gameplayBgAlpha = 0.3f; // reglage de l'opacité du gameplayBackground 0 à 1

    //  VARIABLE : NOTE ERASER
    private ShapeRenderer Rectangle;
    private static final float ZONE_WIDTH = 400f; // Largeur totale du viewport
    private static final float ZONE_HEIGHT = 50f; // Hauteur de chaque zone
    private static final float TOP_ZONE_Y = 194f; // Juste au-dessus des inputs (94 + 100)
    private static final float BOTTOM_ZONE_Y = -50f; // Juste en dessous des inputs
    private boolean zones = false; //pour afficher les zones

    //  VARIABLE : SCORE SYSTEM
private int score = 0;
    private int combo = 0;
    private int maxCombo = 0;

    private Judgement lastJudgement = null;

    private Texture texMarvelous, texPerfect, texGreat, texGood, texBad, texMiss;
    private Texture currentJudgementTexture = null;
    private float judgementAlpha = 0f;
    private float judgementScale = 1f;
    private float judgementTimer = 0f;
    private static final float JUDGEMENT_FADE_TIME = 300f; // ms

    // VARIABLE : STATS TO COUNT HOW MANY MARVELOUS ECT... THE PLAYER DID
    private int countMarvelous = 0;
    private int countPerfect = 0;
    private int countGreat = 0;
    private int countGood = 0;
    private int countBad = 0;
    private int countMiss = 0;
    private int totalNotes = 0;

    //  VARIABLE : END TRANSITION
    private boolean transitionStarted = false;
    private boolean backgroundFadeStarted = false;
    private float transitionTimer = 0f;
    private float gameplayFadeOut = 1f;      // 1→visible, 0→invisible
    private float backgroundFadeOut = 1f;    // idem

    //  PAUSE SYSTEM
    private boolean paused = false;
    private float pauseAlpha = 0f;


//#################################################################   CONSTRUCTOR   #################################################################
    /**
     * Creates a new gameplay instance with preloaded notes and initial settings.
     *
     * @param game Reference to the main game object.
     */
    public GameplayScreen(Main game, Song song) {
        this.game = game;
        this.song = song;
        this.music = song.music;
        this.inputManager = new InputManager();
        this.inputManager.addObserver(this);
        this.inputManager.addKeyPressObserver(this);
        create();
    }

    //#################################################################   CREATE   #################################################################
    private void create() {

        batch = new SpriteBatch();
        mapBackgroundViewport = new ScreenViewport();
        viewport = new FitViewport(400, 900);

        mapBackground = new Texture("maps/" + song.folder + "/bg.jpg");
        gameplayBackground = new Texture("black.png");

        Texture keyUp = new Texture("key.png");
        Texture keyDown = new Texture("keyD.png");
        D = new Texture("D.png");
        F = new Texture("F.png");
        J = new Texture("J.png");
        K = new Texture("K.png");
        columnLine = new  Texture("1gray.png");

        texMarvelous = new Texture("marvelous.png");
        texPerfect   = new Texture("perfect.png");
        texGreat     = new Texture("great.png");
        texGood      = new Texture("good.png");
        texBad      = new Texture("bad.png");
        texMiss      = new Texture("miss.png");

        buttonD = new Button(keyUp, keyDown, GameConfig.COLUMN_X[0], 5);
        buttonF = new Button(keyUp, keyDown, GameConfig.COLUMN_X[1], 5);
        buttonJ = new Button(keyUp, keyDown, GameConfig.COLUMN_X[2], 5);
        buttonK = new Button(keyUp, keyDown, GameConfig.COLUMN_X[3], 5);

        noteManager = new NoteManager(song.notes);
        noteRenderer = new NoteRenderer();

        font = new BitmapFont();
        font.setColor(Color.WHITE);

        music = song.music;
        music.setLooping(false);
        music.setVolume(1f);

        shapeRenderer = new ShapeRenderer();
        Rectangle = new ShapeRenderer();
        totalNotes = song.notes.size();
    }


    //#################################################################   RENDER   #################################################################
    @Override
    public void render(float delta) {

        ScreenUtils.clear(Color.BLACK);


        // ---------------   DRAW THE BACKGROUND SYSTEM   ---------------
        mapBackgroundViewport.apply();
        batch.setProjectionMatrix(mapBackgroundViewport.getCamera().combined);

        batch.begin();
        batch.setColor(1, 1, 1, backgroundFadeOut);
        drawBackgroundCover(batch, mapBackground, mapBackgroundViewport.getWorldWidth(), mapBackgroundViewport.getWorldHeight());
        batch.setColor(1, 1, 1, 1);
        font.draw(batch, "Score : " + score, 200, 380);
        batch.end();


        // ---------------   TIMER SYSTEM AND MUSIC    ---------------
        if (!musicStarted) {

            manualTimer += delta * 1000;

            if (manualTimer >= START_DELAY) {
                music.play();
                musicStarted = true;
            }

            currentTime = manualTimer - START_DELAY;

        } else {
            currentTime = music.getPosition() * 1000f;
        }


        // ---------------   BEGINNING AND START TRANSITION   ---------------
        if (!gameplayVisible) {

            viewportTimer += delta * 1000;

            if (viewportTimer >= VIEWPORT_DELAY) {
                gameplayVisible = true;
            } else {
                return;
            }
        }

        // Fade-in of the gameplay
        if (!transitionStarted && gameplayAlpha < 1f) {
            gameplayAlpha += delta * 1f;
            if (gameplayAlpha > 1f) gameplayAlpha = 1f;
        }


        // ---------------   DRAW PAUSE SYSTEM   ---------------
        if (Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.ESCAPE)) {
            paused = !paused;

            if (paused) {
                music.pause();
            } else {
                music.play(); // resume the game
            }
        }
        if (paused) {
            renderPauseMenu(delta);
            return; // stop the game
        }


        // ---------------   DRAW GAMEPLAY   ---------------
        viewport.apply();
        batch.setProjectionMatrix(viewport.getCamera().combined);
        batch.begin();

        batch.setColor(1, 1, 1, gameplayAlpha * gameplayFadeOut * GameConfig.GAMEPLAY_OPPACITY);
        batch.draw(gameplayBackground, 0, 0);
        batch.setColor(1,1,1,gameplayAlpha * gameplayFadeOut );


        // button sprites
        buttonD.draw(batch);
        buttonF.draw(batch);
        buttonJ.draw(batch);
        buttonK.draw(batch);


        // columns border sprites
        batch.draw(columnLine, 0, 0);
        batch.draw(columnLine, 398, 0);
//        font.draw(batch, "---------------------------------- HIT LINE ---------------------------------", 0, GameConfig.HIT_LINE_Y);
        font.getData().setScale(2);


        // combo
        font.draw(batch, "" + combo, 196, 430);


        // labels D F J K
        batch.draw(D,  0, 94,100, 100);
        batch.draw(F,  100, 94, 100, 100);
        batch.draw(J,  200, 94, 100, 100);
        batch.draw(K,  300, 94, 100, 100);


        // Notes
        noteRenderer.render(batch, noteManager.getNotes(), currentTime);


        // MISS Auto
        handleAutoMisses(delta);


        // JUDGEMENT SPRITE (fade + scale)
        renderJudgementSprite(delta);
        batch.end();


        // ---------------   DISPLAY INVISIBLE ELEMENTS FOR DEBUG   ---------------
        if (zones) {
            viewport.apply();
            Rectangle.setProjectionMatrix(viewport.getCamera().combined);
            Rectangle.begin(ShapeRenderer.ShapeType.Line);

            // Zone du haut (rouge)
            Rectangle.setColor(1, 0, 0, 0.5f);
            Rectangle.rect(0, TOP_ZONE_Y, ZONE_WIDTH, ZONE_HEIGHT);

            // Zone du bas (bleu)
            Rectangle.setColor(0, 0, 1, 0.5f);
            Rectangle.rect(0, BOTTOM_ZONE_Y, ZONE_WIDTH, ZONE_HEIGHT);

            Rectangle.end();
        }
        inputManager.captureInput();
        // press sur la touche B pour toggle les zones de debug
        if (Gdx.input.isKeyJustPressed(Input.Keys.B)) {
            zones = !zones;
        }


        // ---------------   WHEN THE LAST NOTE PASSES THE INITIATE THE END TRANSITION   ---------------
        if (!transitionStarted && currentTime > noteManager.getLastNoteTime() + 500f) {
            transitionStarted = true;
            transitionTimer = 0f;
        }

        if (transitionStarted) {
            updateEndTransition(delta);
        }
    }

    // ##############################################################   AUTO MISS   ##############################################################
    private void handleAutoMisses(float delta) {
        Iterator<Note> it = noteManager.getNotes().iterator();

        while (it.hasNext()) {
            Note n = it.next();

            // --- HOLD NOTE ---
            if (n instanceof HoldNote) {
                HoldNote hn = (HoldNote) n;

                // Si la hold est complètement passée sous la hitline
                if (currentTime > hn.getEndTime() + 150f) {

                    // S'il n'a jamais été tenu -> MISS
                    if (!hn.isHeld()) {
                        lastJudgement = Judgement.MISS;
                        triggerJudgementSprite(Judgement.MISS);
                        countMiss++;
                    }

                    it.remove();
                }

                continue;
            }

            // --- TAP NOTE ---
            if (currentTime > n.getTime() + 150f) {
                lastJudgement = Judgement.MISS;
                triggerJudgementSprite(Judgement.MISS);
                countMiss++;
                it.remove();
            }
        }
    }
    // ##############################################################   JUDGEMENT SYSTEM   ##############################################################
    private void renderJudgementSprite(float delta) {
        if (currentJudgementTexture == null) return;

        judgementTimer += delta * 1000f;
        float t = judgementTimer;

        float progress = t / JUDGEMENT_FADE_TIME;
        if (progress > 1f) {
            // Fin de l'animation
            currentJudgementTexture = null;
            return;
        }

        judgementAlpha = 1f - progress;
        judgementScale = 1f + 0.4f * (1f - progress);

        batch.setColor(1, 1, 1, judgementAlpha);

        float baseW = 250f; // sprite width
        float baseH = 70f; // sprite height
        float sizeW = baseW * judgementScale; // center the sprite right in the middle of the gameplay (400px)
        float sizeH = baseH * judgementScale; // y position

        float x = (400f - sizeW) / 2f;
        float y = 430f;

        batch.draw(currentJudgementTexture, x, y, sizeW, sizeH);
        batch.setColor(Color.WHITE);
    }

    private void triggerJudgementSprite(Judgement j) {
        switch (j) {
            case MARVELOUS: currentJudgementTexture = texMarvelous; break;
            case PERFECT:   currentJudgementTexture = texPerfect; break;
            case GREAT:     currentJudgementTexture = texGreat; break;
            case GOOD:      currentJudgementTexture = texGood; break;
            case BAD:       currentJudgementTexture = texBad; break;
            case MISS:      currentJudgementTexture = texMiss; break;
        }
        judgementTimer = 0f;
        judgementAlpha = 1f;
        judgementScale = 1.4f;

        if (j == Judgement.MISS) {
            combo = 0;
        }
    }



    // ##############################################################   END TRANSITION   ##############################################################
    private void updateEndTransition(float delta) {
        transitionTimer += delta * 500f;

        // 1) Fade-out gameplay
        if (!backgroundFadeStarted && transitionTimer <= 1000f) {
            gameplayFadeOut = 1f - (transitionTimer / 200f);
            if (gameplayFadeOut < 0f) gameplayFadeOut = 0f;
        }

        // 2) when the gameplay viewport is completely transparent this initializes background fade-out
        if (!backgroundFadeStarted && transitionTimer > 1000f) {
            backgroundFadeStarted = true;
            transitionTimer = 0f;
        }

        // 3) Background fade-out
        if (backgroundFadeStarted) {
            backgroundFadeOut = 1f - (transitionTimer / 1000f);
            if (backgroundFadeOut <= 0f) {
                ResultData data = new ResultData( // make a data variable to store all the data to send to resultScreen
                    score,
                    combo,
                    maxCombo,
                    getAccuracy(),
                    countMarvelous,
                    countPerfect,
                    countGreat,
                    countGood,
                    countBad,
                    countMiss,
                    calculateRank(getAccuracy()),
                    song
                );

                game.setScreen(new ResultScreen(game, data));
            }

        }

    }

    //#################################################################   METHODE THAT SIZES THE BACKGROUND PROPERLY   #################################################################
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


    //#################################################################   KEYS METHOD  #################################################################
    @Override
    public void onKeyStateChanged(String pressedKeys) {
        buttonD.setPressed(pressedKeys.contains("D"));
        buttonF.setPressed(pressedKeys.contains("F"));
        buttonJ.setPressed(pressedKeys.contains("J"));
        buttonK.setPressed(pressedKeys.contains("K"));
    }


    // ############################################################## KEY PRESSED (SCORING) ##############################################################
    @Override
    public void onKeyPressed(int column) {
        if (paused) return;

        NoteHitResult result = noteManager.hitNoteAdvanced(column, currentTime);
        if (result == null) {
            return;
        }

        lastJudgement = result.judgement;
        triggerJudgementSprite(result.judgement);

        // stats counter
        switch(result.judgement) {
            case MARVELOUS: countMarvelous++; break;
            case PERFECT:   countPerfect++; break;
            case GREAT:     countGreat++; break;
            case GOOD:      countGood++; break;
            case BAD:       countBad++; break;
            case MISS:      countMiss++; break;
        }

        // Combo / score
        if (result.judgement == Judgement.MISS || result.judgement == Judgement.BAD) {
            combo = 0;
        } else {
            combo++;
            if (combo > maxCombo) maxCombo = combo;
        }

        score += result.judgement.score * (1 + combo / 50f);
    }


    //#################################################################   ACCURACY CALCULATION  #################################################################
    public float getAccuracy() {
        float totalWeight =
            countMarvelous * 320 +
                countPerfect   * 300 +
                countGreat     * 200 +
                countGood      * 100 +
                countBad       * 50;

        float maxPossible = totalNotes * 320f;

        if (totalNotes == 0) return 0;

        return (totalWeight / maxPossible) * 100f;
    }


    //#################################################################   CALCULATE THE RANK DEPENDING ON ACCURACY   #################################################################
    public String calculateRank(float acc) {
        if (acc == 100f) return "SS";
        if (acc > 95f) return "S";
        if (acc > 90f) return "A";
        if (acc > 80f) return "B";
        if (acc > 70f) return "C";
        return "D";
    }


    //#################################################################   RESIZE METHOD  #################################################################
    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);
        mapBackgroundViewport.update(width, height, true);
    }
    //#################################################################   PAUSE SYSTEM METHOD  #################################################################
    private void renderPauseMenu(float delta) {

        // Fade-in
        if (pauseAlpha < 1f) {
            pauseAlpha += delta * 2f;
            if (pauseAlpha > 1f) pauseAlpha = 1f;
        }

        // draw the transparent black cover
        mapBackgroundViewport.apply();
        batch.setProjectionMatrix(mapBackgroundViewport.getCamera().combined);

        batch.begin();
        batch.setColor(0, 0, 0, 0.5f * pauseAlpha);
        batch.draw(gameplayBackground, 0, 0, mapBackgroundViewport.getWorldWidth(), mapBackgroundViewport.getWorldHeight());
        batch.setColor(1, 1, 1, 1);

        font.getData().setScale(2f);
        font.draw(batch, "PAUSE", 120, 700);

        font.getData().setScale(1f);
        font.draw(batch, "[R] - Retry", 120, 600);
        font.draw(batch, "[ESC] - Resume", 120, 550);
        font.draw(batch, "[T] - Menu", 120, 500);

        batch.end();

        // input
        if (Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.R)) {
            retryLevel();
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.T)) {
            goToMenu();
        }
    }


//#################################################################   CALL THE SONG MENU SCREEN METHOD   #################################################################
    private void goToMenu() {
        music.stop();
        game.setScreen(new SongMenuScreen(game));
        dispose();
        music.dispose();
    }


//#################################################################   RETRY METHOD   #################################################################
private void retryLevel() {
    music.stop();
    music.dispose();
    Song newSong = SongLoader.loadSong(song.folder);
    game.setScreen(new GameplayScreen(game, newSong));
    dispose();
}


    // ############################################################## DISPOSE ##############################################################
    @Override
    public void dispose() {
        batch.dispose();
        gameplayBackground.dispose();
        mapBackground.dispose();
        buttonD.dispose();
        buttonF.dispose();
        buttonJ.dispose();
        buttonK.dispose();
        columnLine.dispose();
        texMarvelous.dispose();
        texPerfect.dispose();
        texGreat.dispose();
        texGood.dispose();
        texBad.dispose();
        texMiss.dispose();
    }

    @Override
    public void show() {
        Gdx.input.setInputProcessor(null); // show and hide are important these prevent the input form screens to another so no loop issue
    }

    @Override
    public void hide() {
        Gdx.input.setInputProcessor(null);
    }
}
