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
    private boolean startGame;
    private final ScreenViewport viewport;
    private final GlyphLayout layout;

    private Rectangle startButton, optionsButton, quitButton;
    private float animationTime, titleScale;
    private Rectangle hoveredButton;

    public MenuScreen(Main game) {
        this.game = game;

        batch = new SpriteBatch();
        shapeRenderer = new ShapeRenderer();

        titleFont = new BitmapFont();
        titleFont.getData().setScale(4);
        titleFont.setColor(Color.WHITE);

        buttonFont = new BitmapFont();
        buttonFont.getData().setScale(2.5f);
        buttonFont.setColor(Color.WHITE);

        background = new Texture("bgPic.jpg");

        viewport = new ScreenViewport();
        layout = new GlyphLayout();

        initializeButtons();
    }

    private void initializeButtons() {
        int buttonWidth = 350;
        int buttonHeight = 80;
        int spacing = 30;

        int centerX = Gdx.graphics.getWidth() / 2 - buttonWidth / 2;
        int startY = Gdx.graphics.getHeight() / 2 + 50;

        startButton = new Rectangle(centerX, startY, buttonWidth, buttonHeight);
        optionsButton = new Rectangle(centerX, startY - buttonHeight - spacing, buttonWidth, buttonHeight);
        quitButton = new Rectangle(centerX, startY - 2 * (buttonHeight + spacing), buttonWidth, buttonHeight);
    }

    @Override
    public void render(float delta) {
        animationTime += delta;
        titleScale = 1f + 0.1f * (float) Math.sin(animationTime * 2);

        ScreenUtils.clear(0.1f, 0.1f, 0.15f, 1f);

        viewport.apply();
        batch.setProjectionMatrix(viewport.getCamera().combined);

        // Fond
        batch.begin();
        batch.draw(background, 0, 0, viewport.getWorldWidth(), viewport.getWorldHeight());
        batch.end();

        // Boutons
        drawButton(startButton, "COMMENCER");
        drawButton(optionsButton, "OPTIONS");
        drawButton(quitButton, "QUITTER");

        // Titre
        batch.begin();
        titleFont.getData().setScale(4 * titleScale);
        layout.setText(titleFont, "NEOZIK");
        float titleX = (Gdx.graphics.getWidth() - layout.width) / 2;
        float titleY = Gdx.graphics.getHeight() - 120;

        titleFont.draw(batch, "NEOZIK", titleX, titleY);
        batch.end();

        handleInput();
    }

    private void drawButton(Rectangle button, String text) {
        boolean hovered = hoveredButton == button;

        float scale = hovered ? 1.05f : 1f;
        float ox = button.width * (1 - scale) / 2;
        float oy = button.height * (1 - scale) / 2;

        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(hovered ? Color.DARK_GRAY : Color.GRAY);
        shapeRenderer.rect(button.x + ox, button.y + oy, button.width * scale, button.height * scale);
        shapeRenderer.end();

        batch.begin();
        layout.setText(buttonFont, text);
        float tx = button.x + (button.width - layout.width) / 2;
        float ty = button.y + (button.height + layout.height) / 2;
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
