package com.neozik.gameplay;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
/**
 * Represents a note that must be held for a duration.
 */
public class HoldNote extends Note {
    private float duration;    // How long the note must be held (ms)
    private boolean isHeld;    // Whether the note is currently being held
    private Texture holdBodyTexture; // The texture used to render the body of the hold note
    private Texture holdHeadTexture; // The texture used to render the head of the hold note

    /**
     * Constructor for HoldNote.
     *
     * @param time The time (in seconds) when the note appears.
     * @param duration The duration for which the note must be held.
     * @param column The column (0-3) where the note appears.
     */
    public HoldNote(float time, float duration, int column) {
        super(time, column);
        this.duration = duration;
        this.isHeld = false;
    }

    /**
     * Checks if the note is activated.
     *
     * @return {@code true} if the note is being held, {@code false} otherwise.
     */
    @Override
    public boolean isActivated() {
        return isHeld;
    }

    /**
     * Renders the hold note on screen.
     *
     * @param batch The {@link SpriteBatch} used to draw the note.
     */
    @Override
    public void draw(SpriteBatch batch) {
        holdBodyTexture = new Texture("keyL.png");
        holdHeadTexture = new Texture("keyT.png");
    }

    /**
     * Checks if the note has been hit.
     *
     * @return {@code true} if the note has been hit, {@code false} otherwise.
     */
    @Override
    public boolean isHit() {
        return hit;
    }

    /**
     * Gets the duration for which the note must be held.
     *
     * @return The duration in milliseconds.
     */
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
