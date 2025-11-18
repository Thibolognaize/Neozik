package com.neozik.gameplay;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

/**
 * Represents a note that must be held for a duration.
 */
public class HoldNote extends Note {
    private float duration;    // How long the note must be held (ms)
    private boolean isHeld;    // Whether the note is currently being held
    private Texture holdBodyTexture;
    private Texture holdHeadTexture;

    /**
     * Constructor HoldNote
     * @param time
     * @param duration
     * @param column
     */
    public HoldNote(float time, float duration, int column) {
        super(time, column);
        this.duration = duration;
        this.isHeld = false;
    }

    @Override
    public boolean isActivated() {
        return isHeld;
    }


    /**
     *
     * @param batch The {@link SpriteBatch} used to draw the note.
     */
    @Override
    public void draw(SpriteBatch batch) {
        holdBodyTexture = new Texture("keyL.png");
        holdHeadTexture = new Texture("keyT.png");
    }

    /**
     * @return hit
     */
    @Override
    public boolean isHit() {
        return hit;
    }

    // Additional method specific to HoldNote
    public float getDuration() {
        return duration;
    }

    /**
     * Starts holding the note.
     * This works as a setter for the @params true
     */
    public void startHold() {
        this.isHeld = true;
    }

    /**
     * Stops holding the note.
     */
    public void stopHold() {
        this.isHeld = false;
    }
}
