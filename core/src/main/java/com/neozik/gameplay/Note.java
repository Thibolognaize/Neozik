package com.neozik.gameplay;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

/**
 * Represents a generic note.
 * This class serves as the base for all note types (e.g., {@link TapNote}, {@link HoldNote}).
 * It defines common properties and behaviors for all notes.
 */
public abstract class Note {
    public float endTime;
    // Fields
    private float time; // The time (in seconds) when the note appears
    private int lane;   // The lane (0-3 for a 4-key game) where the note appears

    /**
     * Constructs a new Note.
     *
     * @param time The time (in seconds) when the note appears.
     * @param lane The lane (0-3) where the note appears.
     */
    public Note(float time, int lane) {
        this.time = time;
        this.lane = lane;
    }

    /**
     * Gets the time when the note appears.
     *
     * @return The appearance time in seconds.
     */
    public float getTime() {
        return time;
    }

    /**
     * Gets the lane where the note appears.
     *
     * @return The lane (0-3).
     */
    public int getLane() {
        return lane;
    }

    /**
     * Abstract method to check if the note has been activated (hit by the player).
     * Subclasses must implement this method based on their note type.
     *
     * @return {@code true} if the note is activated, {@code false} otherwise.
     */
    public abstract boolean isActivated();

    /**
     * Abstract method to render the note on screen.
     * Subclasses must implement this method to define their visual appearance.
     *
     * @param batch The {@link SpriteBatch} used to draw the note.
     */
    public abstract void draw(SpriteBatch batch);

    /**
     * Updates the note's state (e.g., position, animation).
     * Can be overridden by subclasses if needed.
     *
     * @param deltaTime The time elapsed since the last update (in seconds).
     */
    public void update(float deltaTime) {
        // Common logic for all notes (if any)
    }
}
