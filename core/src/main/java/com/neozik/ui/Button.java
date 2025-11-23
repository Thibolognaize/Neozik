package com.neozik.ui;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Button {
    private Texture textureUp;
    private Texture textureDown;
    private Texture currentTexture;
    private float x, y;

    public Button(Texture textureUp, Texture textureDown, float x, float y) {
        this.textureUp = textureUp;
        this.textureDown = textureDown;
        this.currentTexture = textureUp;
        this.x = x;
        this.y = y;
    }

    public void setPressed(boolean pressed) {
        currentTexture = pressed ? textureDown : textureUp;
    }

    public void draw(SpriteBatch batch) {
        batch.draw(currentTexture, x, y);
    }

    public void dispose() {
        textureUp.dispose();
        textureDown.dispose();
    }
}
