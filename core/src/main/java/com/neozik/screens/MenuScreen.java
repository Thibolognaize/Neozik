package com.neozik.screens;

import com.neozik.Main;
import com.badlogic.gdx.*;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.*;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.*;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

public class MenuScreen implements Screen {

    private final Main game;
    private final SpriteBatch batch;
    private final BitmapFont titleFont;
    private final BitmapFont buttonFont;
    private final Texture background;
    private final ShapeRenderer shapeRenderer;
    private final ScreenViewport viewport;
    private final GlyphLayout layout;

    private Rectangle startButton, optionsButton, quitButton;
    private float animationTime;
    private Rectangle hoveredButton;
    private float hoverAlpha = 0f;

    public MenuScreen(Main game) {
        this.game = game;

        batch = new SpriteBatch();
        shapeRenderer = new ShapeRenderer();

        titleFont = new BitmapFont();
        titleFont.getData().setScale(5);
        titleFont.setColor(Color.WHITE);

        buttonFont = new BitmapFont();
        buttonFont.getData().setScale(2f);
        buttonFont.setColor(Color.WHITE);

        background = new Texture("Background.png");

        viewport = new ScreenViewport();
        layout = new GlyphLayout();

        initializeButtons();
    }

    private void initializeButtons() {
        int buttonWidth = 280;
        int buttonHeight = 60;
        int spacing = 20;

        int centerX = Gdx.graphics.getWidth() / 2 - buttonWidth / 2;
        int startY = Gdx.graphics.getHeight() / 2 - 50;

        startButton = new Rectangle(centerX, startY, buttonWidth, buttonHeight);
        optionsButton = new Rectangle(centerX, startY - buttonHeight - spacing, buttonWidth, buttonHeight);
        quitButton = new Rectangle(centerX, startY - 2 * (buttonHeight + spacing), buttonWidth, buttonHeight);
    }

    @Override
    public void render(float delta) {
        animationTime += delta;

        // Animation de fade pour le hover
        if (hoveredButton != null) {
            hoverAlpha = Math.min(1f, hoverAlpha + delta * 4f);
        } else {
            hoverAlpha = Math.max(0f, hoverAlpha - delta * 4f);
        }

        ScreenUtils.clear(0.05f, 0.05f, 0.08f, 1f);

        viewport.apply();
        batch.setProjectionMatrix(viewport.getCamera().combined);

        // Background avec overlay sombre
        batch.begin();
        batch.setColor(0.4f, 0.4f, 0.4f, 1f);
        batch.draw(background, 0, 0, viewport.getWorldWidth(), viewport.getWorldHeight());
        batch.setColor(Color.WHITE);
        batch.end();

        // Titre
//        batch.begin();
//        layout.setText(titleFont, "NEOZIK");
//        float titleX = (Gdx.graphics.getWidth() - layout.width) / 2;
//        float titleY = Gdx.graphics.getHeight() - 150;

        // Ombre subtile
//        titleFont.setColor(0, 0, 0, 0.3f);
//        titleFont.draw(batch, "NEOZIK", titleX + 3, titleY - 3);
//        titleFont.setColor(Color.WHITE);
//        titleFont.draw(batch, "NEOZIK", titleX, titleY);
//        batch.end();

        // Boutons minimalistes
        drawModernButton(startButton, "COMMENCER");
        drawModernButton(optionsButton, "OPTIONS");
        drawModernButton(quitButton, "QUITTER");

        handleInput();
    }

    private void drawModernButton(Rectangle button, String text) {
        boolean hovered = hoveredButton == button;

        Gdx.gl.glEnable(GL20.GL_BLEND);
        Gdx.gl.glBlendFunc(GL20.GL_SRC_ALPHA, GL20.GL_ONE_MINUS_SRC_ALPHA);

        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);

        // Fond du bouton - transparent par défaut
        if (hovered) {
            shapeRenderer.setColor(1f, 1f, 1f, 0.15f * hoverAlpha);
        } else {
            shapeRenderer.setColor(1f, 1f, 1f, 0.05f);
        }
        shapeRenderer.rect(button.x, button.y, button.width, button.height);
        shapeRenderer.end();

        // Bordure fine
        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
        Gdx.gl.glLineWidth(2);
        if (hovered) {
            shapeRenderer.setColor(1f, 1f, 1f, 0.8f);
        } else {
            shapeRenderer.setColor(1f, 1f, 1f, 0.3f);
        }
        shapeRenderer.rect(button.x, button.y, button.width, button.height);
        shapeRenderer.end();

        Gdx.gl.glDisable(GL20.GL_BLEND);

        // Texte centré
        batch.begin();
        layout.setText(buttonFont, text);
        float tx = button.x + (button.width - layout.width) / 2;
        float ty = button.y + (button.height + layout.height) / 2;

        if (hovered) {
            buttonFont.setColor(Color.WHITE);
        } else {
            buttonFont.setColor(0.85f, 0.85f, 0.85f, 1f);
        }

        buttonFont.draw(batch, text, tx, ty);
        buttonFont.setColor(Color.WHITE);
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
            if (startButton.contains(mouse.x, mouse.y)) game.setScreen(new GameplayScreen(game));
            if (quitButton.contains(mouse.x, mouse.y)) Gdx.app.exit();
        }
    }

    @Override public void resize(int w, int h) { viewport.update(w, h, true); initializeButtons(); }
    @Override public void show() {}
    @Override public void hide() {}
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
