package com.neozik.screens;

import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.neozik.Main;
import com.badlogic.gdx.*;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.*;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.*;
import com.badlogic.gdx.utils.ScreenUtils;


public class MenuScreen implements Screen {

    private final Main game;
    private final SpriteBatch batch;
    private final BitmapFont titleFont;
    private final BitmapFont buttonFont;
    private final Texture background;
    private final ShapeRenderer shapeRenderer;
    private final FitViewport viewport;
    private final GlyphLayout layout;


    private Rectangle startButton, optionsButton, quitButton;
    private Rectangle hoveredButton;
    private float hoverAlpha = 0f;

    public MenuScreen(Main game) {
        this.game = game;


        batch = new SpriteBatch();
        shapeRenderer = new ShapeRenderer();

        titleFont = new BitmapFont();
        titleFont.getData().setScale(5);

        buttonFont = new BitmapFont();
        buttonFont.getData().setScale(2f);

        background = new Texture("background.png");

        viewport = new FitViewport(1280,720);
        layout = new GlyphLayout();

    }

    @Override
    public void show() {
        Gdx.input.setInputProcessor(new InputAdapter() {
            @Override
            public boolean touchDown(int screenX, int screenY, int pointer, int button) {
                handleInput();
                return true;
            }
        });
        game.audio.playTheme();
    }

    private void initializeButtons() {

        float worldW = viewport.getWorldWidth();
        float worldH = viewport.getWorldHeight();

        float buttonWidth = 280;
        float buttonHeight = 60;
        float spacing = 20;

        float centerX = worldW / 2f - buttonWidth / 2f;
        float startY = worldH / 2f - 50;

        startButton   = new Rectangle(centerX, startY, buttonWidth, buttonHeight);
        optionsButton = new Rectangle(centerX, startY - (buttonHeight + spacing), buttonWidth, buttonHeight);
        quitButton    = new Rectangle(centerX, startY - 2 * (buttonHeight + spacing), buttonWidth, buttonHeight);
    }

    @Override
    public void resize(int w, int h) {
        viewport.update(w, h, true);
        initializeButtons();
    }

    @Override
    public void render(float delta) {

        if (hoveredButton != null) hoverAlpha = Math.min(1f, hoverAlpha + delta * 4f);
        else hoverAlpha = Math.max(0f, hoverAlpha - delta * 4f);

        ScreenUtils.clear(0.05f, 0.05f, 0.08f, 1f);

        viewport.apply();
        batch.setProjectionMatrix(viewport.getCamera().combined);
        shapeRenderer.setProjectionMatrix(viewport.getCamera().combined); // ⭐ IMPORTANT

        // background
        batch.begin();
        batch.draw(background, 0, 0, viewport.getWorldWidth(), viewport.getWorldHeight());
        batch.setColor(Color.WHITE);
        batch.end();

        // boutons
        drawModernButton(startButton, "START");
        drawModernButton(optionsButton, "SETTINGS");
        drawModernButton(quitButton, "QUIT");

        handleInput();
    }

    private void drawModernButton(Rectangle button, String text) {
        boolean hovered = hoveredButton == button;

        Gdx.gl.glEnable(GL20.GL_BLEND);
        Gdx.gl.glBlendFunc(GL20.GL_SRC_ALPHA, GL20.GL_ONE_MINUS_SRC_ALPHA);

        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(1f, 1f, 1f, hovered ? 0.15f * hoverAlpha : 0.05f);
        shapeRenderer.rect(button.x, button.y, button.width, button.height);
        shapeRenderer.end();

        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
        shapeRenderer.setColor(1f, 1f, 1f, hovered ? 0.8f : 0.3f);
        shapeRenderer.rect(button.x, button.y, button.width, button.height);
        shapeRenderer.end();

        Gdx.gl.glDisable(GL20.GL_BLEND);

        batch.begin();
        layout.setText(buttonFont, text);

        float textHeight = buttonFont.getCapHeight();
        float tx = button.x + (button.width - layout.width) / 2f;
        float ty = button.y + button.height / 2f + textHeight / 2f - buttonFont.getDescent();

        buttonFont.draw(batch, text, tx, ty);
        batch.end();
    }


    private void handleInput() {
        Vector3 mouse = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
        viewport.unproject(mouse);

        hoveredButton = null;
        if (startButton.contains(mouse.x, mouse.y)) hoveredButton = startButton;
        if (optionsButton.contains(mouse.x, mouse.y)) hoveredButton = optionsButton;
        if (quitButton.contains(mouse.x, mouse.y)) hoveredButton = quitButton;

        if (Gdx.input.justTouched()) {
            if (startButton.contains(mouse.x, mouse.y)) {

                game.setScreen(new SongMenuScreen(game));
                return; // ← Important pour ne pas exécuter le reste
            }
            if (optionsButton.contains(mouse.x, mouse.y)) {
                game.setScreen(new SettingsScreen(game));
                return;
            }
            if (quitButton.contains(mouse.x, mouse.y)) {

                Gdx.app.exit();
            }
        }
    }

    @Override public void hide() {
        Gdx.input.setInputProcessor(null);
    }
    @Override public void pause() {}
    @Override public void resume() {}

    @Override
    public void dispose() {
        batch.dispose();
        shapeRenderer.dispose();
        titleFont.dispose();
        buttonFont.dispose();
        background.dispose();
    }
}
