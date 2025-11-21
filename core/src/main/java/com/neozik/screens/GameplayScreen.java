package com.neozik.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.neozik.Main;
import com.neozik.config.GameConfig;
import com.neozik.gameplay.NoteManager;
import com.neozik.gameplay.NoteRenderer;
import com.neozik.input.InputManager;
import com.neozik.input.KeyPressObserver;
import com.neozik.input.KeyStateObserver;
import com.neozik.input.KeyStayPressObserver;
import com.neozik.music.Song;
import com.neozik.ui.Button;
import com.badlogic.gdx.graphics.Texture;
import com.neozik.screens.SongMenuScreen;


public class GameplayScreen extends ScreenAdapter implements KeyStateObserver, KeyPressObserver , KeyStayPressObserver {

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
    private BitmapFont font;
    private float currentTime = 0f;
    private final float START_DELAY = 2000f;
    private float manualTimer = 0f;
    private boolean musicStarted = false;
    private ShapeRenderer shapeRenderer;
    private Music music;
    private final float VIEWPORT_DELAY = 1000f;
    private float viewportTimer = 0f;
    private float gameplayAlpha = 0f;
    private boolean gameplayVisible = false;
    private float gameplayBgAlpha = 0.3f; // reglage de l'opacité du gameplayBackground 0 à 1
    private ShapeRenderer Rectangle;
    private static final float ZONE_WIDTH = 400f; // Largeur totale du viewport
    private static final float ZONE_HEIGHT = 50f; // Hauteur de chaque zone
    private static final float TOP_ZONE_Y = 194f; // Juste au-dessus des inputs (94 + 100)
    private static final float BOTTOM_ZONE_Y = -50f; // Juste en dessous des inputs
    private boolean zones = false; //pour afficher les zones

    // -----------------------------
    //     TRANSITION DE FIN
    // -----------------------------
    private boolean transitionStarted = false;
    private boolean backgroundFadeStarted = false;
    private float transitionTimer = 0f;

    private float gameplayFadeOut = 1f;      // 1→visible, 0→invisible
    private float backgroundFadeOut = 1f;    // idem

    // -----------------------------
    //           PAUSE
    // -----------------------------
    private boolean paused = false;

    // Interpolation alpha menu pause
    private float pauseAlpha = 0f;



    public GameplayScreen(Main game, Song song) {
        this.game = game;
        this.song = song;
        this.music = song.music;
        this.inputManager = new InputManager();
        this.inputManager.addObserver(this);
        create();
    }

    private void create() {

        this.inputManager.addKeyPressObserver(this);
        this.inputManager.addKeyStayPressObserver(this);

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

        buttonD = new Button(keyUp, keyDown, GameConfig.COLUMN_X[0], 5);
        buttonF = new Button(keyUp, keyDown, GameConfig.COLUMN_X[1], 5);
        buttonJ = new Button(keyUp, keyDown, GameConfig.COLUMN_X[2], 5);
        buttonK = new Button(keyUp, keyDown, GameConfig.COLUMN_X[3], 5);


        noteManager = new NoteManager(song.notes);
        noteManager.loadDemoNotes();

        noteRenderer = new NoteRenderer();

        font = new BitmapFont();
        font.setColor(Color.WHITE);

//        music = Gdx.audio.newMusic(Gdx.files.internal("maps/overcomplexification/music.mp3"));
        music = song.music;
        music.setLooping(false);
        music.setVolume(1f);

        shapeRenderer = new ShapeRenderer();
        Rectangle = new ShapeRenderer();
    }

    @Override
    public void render(float delta) {

        ScreenUtils.clear(Color.BLACK);

        // -------------------------
        //    DESSIN BACKGROUND
        // -------------------------
        mapBackgroundViewport.apply();
        batch.setProjectionMatrix(mapBackgroundViewport.getCamera().combined);

        batch.begin();
        batch.setColor(1, 1, 1, backgroundFadeOut);
        drawBackgroundCover(batch, mapBackground,
            mapBackgroundViewport.getWorldWidth(),
            mapBackgroundViewport.getWorldHeight());
        batch.setColor(1, 1, 1, 1);
        batch.end();

        // -------------------------
        //    TRANSITION VIEWPORT
        // -------------------------
        if (!gameplayVisible) {

            viewportTimer += delta * 1000;

            if (viewportTimer >= VIEWPORT_DELAY) {
                gameplayVisible = true;
            } else {
                return;
            }
        }

        // Fade-in du gameplay
        if (!transitionStarted && gameplayAlpha < 1f) {
            gameplayAlpha += delta * 1f;
            if (gameplayAlpha > 1f) gameplayAlpha = 1f;
        }

        // --- TOGGLE PAUSE ---
        if (Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.ESCAPE)) {
            paused = !paused;

            if (paused) {
                music.pause();
            } else {
                music.play(); // reprend
            }
        }

        // Si le jeu est en pause : afficher menu pause, ne rien mettre à jour
        if (paused) {
            renderPauseMenu(delta);
            return; // stop tout le gameplay
        }

        // -------------------------
        //  TIMER MUSIQUE / notes
        // -------------------------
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


        // -------------------------
        //   GAMEPLAY VIEWPORT
        // -------------------------
        viewport.apply();
        batch.setProjectionMatrix(viewport.getCamera().combined);

        batch.begin();
        batch.setColor(1, 1, 1, gameplayAlpha * gameplayFadeOut);

        batch.draw(gameplayBackground, 0, 0);

//        font.draw(batch, "---------------------------------- HIT LINE ---------------------------------", 0, GameConfig.HIT_LINE_Y);

        batch.draw(D,  0, 94,100, 100);
        batch.draw(F,  100, 94, 100, 100);
        batch.draw(J,  200, 94, 100, 100);
        batch.draw(K,  300, 94, 100, 100);


        noteRenderer.render(batch, noteManager.getNotes(), currentTime);


// Masquer tout ce qui dépasse en bas avec un rectangle noir
        batch.setColor(0, 0, 0, 1);
        batch.draw(gameplayBackground, 0, -100, 400, 196); // Rectangle noir en bas
        batch.setColor(1, 1, 1, gameplayAlpha * gameplayFadeOut);


        buttonD.draw(batch);
        buttonF.draw(batch);
        buttonJ.draw(batch);
        buttonK.draw(batch);

        batch.draw(columnLine, 0, 0);
        batch.draw(columnLine, 398, 0);

        batch.end();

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
        noteManager.updateHoldNotes(currentTime);
// Appuyez sur la touche B pour toggle les zones
        if (Gdx.input.isKeyJustPressed(Input.Keys.B)) {
            zones = !zones;
        }

        // -------------------------
        //  DÉTECTER FIN DES NOTES
        // -------------------------
        if (!transitionStarted &&
            currentTime > noteManager.getLastNoteTime() + 10000)
        {
            transitionStarted = true;
            transitionTimer = 0f;
        }

        // -------------------------
        //   TRANSITION DE FIN
        // -------------------------
        if (transitionStarted) {

            transitionTimer += delta * 500;

            // 1) Fade-out gameplay (1s)
            if (!backgroundFadeStarted && transitionTimer <= 1000f) {
                gameplayFadeOut = 1f - (transitionTimer / 200f);
                if (gameplayFadeOut < 0f) gameplayFadeOut = 0f;
            }

            // 2) Une fois gameplay disparu → fade BG
            if (!backgroundFadeStarted && transitionTimer > 1000f) {
                backgroundFadeStarted = true;
                transitionTimer = 0f;
            }

            // 3) Fade-out background (1s)
            if (backgroundFadeStarted) {
                backgroundFadeOut = 1f - (transitionTimer / 400f);

                if (backgroundFadeOut <= 0f) {
                    game.setScreen(new ResultScreen(game, music));
                    return;
                }
            }
        }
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

    @Override
    public void onKeyStateChanged(String pressedKeys) {
        buttonD.setPressed(pressedKeys.contains("D"));
        buttonF.setPressed(pressedKeys.contains("F"));
        buttonJ.setPressed(pressedKeys.contains("J"));
        buttonK.setPressed(pressedKeys.contains("K"));
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);
        mapBackgroundViewport.update(width, height, true);
    }

    private void renderPauseMenu(float delta) {

        // Fade-in du menu pause
        if (pauseAlpha < 1f) {
            pauseAlpha += delta * 2f;
            if (pauseAlpha > 1f) pauseAlpha = 1f;
        }

        // Dessin d’un voile noir transparent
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


        // --- INPUT DU MENU ---
        if (Gdx.input.isKeyJustPressed(com.badlogic.gdx.Input.Keys.R)) {
            retryLevel();
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.T)) {
            goToMenu();
        }
    }

    private void goToMenu() {
        music.stop();
        game.setScreen(new SongMenuScreen(game));
        dispose();
        music.dispose();
    }
    private void retryLevel() {
        music.stop();
        game.setScreen(new SongMenuScreen(game));
        dispose();
        music.dispose();
    }

    @Override
    public void dispose() {
        batch.dispose();
        gameplayBackground.dispose();
        mapBackground.dispose();
        buttonD.dispose();
        buttonF.dispose();
        buttonJ.dispose();
        buttonK.dispose();
//        noteRenderer.dispose();
    }

    @Override
    public void onKeyPressed(int colomn) {
        if (paused) return;
        boolean hitSuccess = noteManager.hitNote(colomn, currentTime);
        if (hitSuccess) {
            // il faudra ajouter un effet sonore pour les notes ici
        }
    }

    @Override
    public void onKeyStayPress(int column) {
        if (paused) return;

        noteManager.onKeyStayPress(column, currentTime);
    }
}
