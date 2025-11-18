package com.neozik.gameplay;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

/**
 * Represents a generic note.
 * This class serves as the base for all note types (e.g., {@link TapNote}, {@link HoldNote}).
 * It defines common properties and behaviors for all notes.
 */
public abstract class Note {
    // Fields
    public boolean hit = false; // Whether the note has been tapped
    private float time; // The time (in seconds) when the note appears
    public float endTime; // The time (in seconds) when the note ends
    private int column;   // The column (0-3 for a 4-key game) where the note appears

    /**
     * Constructs a new Note.
     *
     * @param time The time (in seconds) when the note appears.
     * @param column The column (0-3) where the note appears.
     */
    public Note(float time, int column) {
        this.time = time;
        this.column = column;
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
     * Gets the column where the note appears.
     *
     * @return The column (0-3).
     */
    public int getColumn() {
        return column;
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

    /**
     * Checks if the note is a hold note.
     *
     * @return {@code false} by default, should be overridden by hold notes.
     */
    public boolean isHold() {
        return false;
    }

    /**
     * Checks if the note has been hit.
     *
     * @return {@code true} if the note has been hit, {@code false} otherwise.
     */
    public abstract boolean isHit();
}
