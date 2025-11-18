package com.neozik.gameplay;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

/**
 * Represents a note that must be tapped at a precise moment.
 */
public class TapNote extends Note {
    private boolean activated;  // Whether the note has been tapped
    private int duration;
    private Texture tapTexture;

    /**
     * Constructor for TapNote
     * @param time
     * @param duration
     * @param lane
     */
    public TapNote(float time, int duration, int lane) {
        super(time, lane);
        this.duration = duration;
        this.activated = false;
    }

    @Override
    public boolean isActivated() {
        return activated;
    }

    /**
     * Activates the note (e.g., when the player presses the correct key).
     */
    public void activate() {
        this.activated = true;
    }

    /**
     * @param batch The {@link SpriteBatch} used to draw the note.
     */
    @Override
    public void draw(SpriteBatch batch) {
        tapTexture = new Texture("note1.png");
    }
}
