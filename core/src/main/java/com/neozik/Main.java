package com.neozik;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

public class Main implements ApplicationListener {
    Texture backgroundTexture;
    SpriteBatch spriteBatch;
    FitViewport viewport;
    ShapeRenderer shapeRenderer; // Pour dessiner les rectangles
    private Rectangle[] rectangles; // Tableau pour stocker les rectangles
    private boolean[] keyPressed; // Tableau pour suivre l'état des touches

    @Override
    public void create() {
        backgroundTexture = new Texture("background.png");
        spriteBatch = new SpriteBatch();
        viewport = new FitViewport(9, 16);
        shapeRenderer = new ShapeRenderer(); // Initialiser le ShapeRenderer
        rectangles = new Rectangle[4]; // Créer un tableau pour stocker les rectangles
        keyPressed = new boolean[4]; // Initialiser le tableau pour suivre l'état des touches

        // Initialiser les rectangles
        float worldWidth = viewport.getWorldWidth();
        float worldHeight = viewport.getWorldHeight();
        float rectangleWidth = 1.2f; // Largeur de chaque rectangle
        float rectangleHeight = 0.5f; // Hauteur de chaque rectangle
        float rectangleY = 0; // Position Y en bas de l'écran

        // Calculer la position X pour chaque rectangle
        float[] rectangleXs = {1, 3, 5, 7}; // Colonnes 2, 4, 6, 8 (en commençant par 0)

        for (int i = 0; i < rectangles.length; i++) {
            rectangles[i] = new Rectangle();
            rectangles[i].set(rectangleXs[i], rectangleY, rectangleWidth, rectangleHeight);
        }
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);
    }

    @Override
    public void render() {
        input();
        draw();
    }

    private void input() {
        // Mettre à jour l'état des touches
        keyPressed[0] = Gdx.input.isKeyPressed(Input.Keys.D);
        keyPressed[1] = Gdx.input.isKeyPressed(Input.Keys.F);
        keyPressed[2] = Gdx.input.isKeyPressed(Input.Keys.J);
        keyPressed[3] = Gdx.input.isKeyPressed(Input.Keys.K);
    }

    private void draw() {
        ScreenUtils.clear(Color.BLACK);
        viewport.apply();
        spriteBatch.setProjectionMatrix(viewport.getCamera().combined);

        spriteBatch.begin();
        float worldWidth = viewport.getWorldWidth();
        float worldHeight = viewport.getWorldHeight();
        spriteBatch.draw(backgroundTexture, 0, 0, worldWidth, worldHeight);
        spriteBatch.end();

        // Dessiner les rectangles
        shapeRenderer.setProjectionMatrix(viewport.getCamera().combined);
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);

        for (int i = 0; i < rectangles.length; i++) {
            if (keyPressed[i]) {
                shapeRenderer.setColor(Color.BLACK); // Couleur noire si la touche est pressée
            } else {
                shapeRenderer.setColor(Color.WHITE); // Couleur blanche sinon
            }
            shapeRenderer.rect(rectangles[i].x, rectangles[i].y, rectangles[i].width, rectangles[i].height);
        }

        shapeRenderer.end();
    }


    @Override
    public void pause() {
    }

    @Override
    public void resume() {
    }

    @Override
    public void dispose() {
    }
}
