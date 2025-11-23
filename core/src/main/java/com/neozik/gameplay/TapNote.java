package com.neozik.gameplay;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.neozik.config.GameConfig;

/**
 * Represents a note that must be tapped at a precise moment.
 */
public class TapNote extends Note {
    private int duration; // The duration for which the note is active
    private Texture tapTexture; // The texture used to render the tap note
    private static final float MIN_Y = -50f; // Limite de visibilité en bas

    /**
     * Constructor for TapNote.
     *
     * @param time The time (in seconds) when the note appears.
     * @param duration The duration for which the note is active.
     * @param column The column (0-3) where the note appears.
     */
    public TapNote(float time, int duration, int column) {
        super(time, column);
        this.duration = duration;
        this.hit = false;
        this.tapTexture = new Texture("note1.png");
    }
    /**
     * Constructor for TapNote.
     *
     * @param time The time (in seconds) when the note appears.
     * @param column The column (0-3) where the note appears.
     */
    public TapNote(float time, int column) {
        super(time, column);
        this.hit = false;
        this.tapTexture = new Texture("note1.png");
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
     * Checks if the note is activated.
     *
     * @return {@code false} as TapNotes are not activated in the same way as HoldNotes.
     */
    @Override
    public boolean isActivated() {
        return false;
    }

    /**
     * Renders the tap note on screen.
     *
     * @param batch The {@link SpriteBatch} used to draw the note.
     */
    @Override
    public void draw(SpriteBatch batch, float currentTime) {
        float yStart = GameConfig.HIT_LINE_Y + (getTime() - currentTime) * GameConfig.SCROLL_SPEED;
        batch.draw(tapTexture, GameConfig.COLUMN_X[getColumn()], yStart, 100, 100);
        if (yStart >= MIN_Y) {
            batch.draw(tapTexture, GameConfig.COLUMN_X[getColumn()], yStart, 100, 100);
        }
    }
}
