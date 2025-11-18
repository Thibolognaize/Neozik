package com.neozik.gameplay;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

/**
 * Represents a note that must be tapped at a precise moment.
 */
public class TapNote extends Note {
    private int duration;
    private Texture tapTexture;

    /**
     * Constructor for TapNote
     * @param time
     * @param duration
     * @param column
     */
    public TapNote(float time, int duration, int column) {
        super(time, column);
        this.duration = duration;
        this.hit = false;
    }

    @Override
    public boolean isHit() {
        return hit;
    }

    /**
     * @return hit status
     */
    @Override
    public boolean isActivated() {
        return false;
    }

    /**
     * @param batch The {@link SpriteBatch} used to draw the note.
     */
    @Override
    public void draw(SpriteBatch batch) {
        tapTexture = new Texture("note1.png");
    }
}
