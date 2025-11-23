package com.neozik.gameplay;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.neozik.config.GameConfig;

/**
 * Represents a note that must be held for a duration.
 */
public class HoldNote extends Note {
    private float endTime;    // How long the note must be held (ms)
    private boolean isHeld;    // Whether the note is currently being held
    private Texture holdBodyTexture; // The texture used to render the body of the hold note
    private Texture holdHeadTexture; // The texture used to render the head of the hold note
    private Texture tapTexture;
    private static final float MIN_Y = -50f; // Limite de visibilité en bas
    private boolean finished;


    // Fading
    private boolean fadingOut = false;
    private float fadeAlpha = 1f;
    private float fadeSpeed = 0.02f; // vitesse de disparition
    /**
     * Constructor for HoldNote.
     *
     * @param time The time (in seconds) when the note appears.
     * @param endTime The endtime to calculate how much the note must be held.
     * @param column The column (0-3) where the note appears.
     */
    public HoldNote(float time, float endTime, int column) {
        super(time, column);
        this.endTime = endTime;
        this.isHeld = false;
        this.finished = false;
        this.holdBodyTexture = new Texture("keyL.png");
        this.holdHeadTexture = new Texture("keyT.png");
        this.tapTexture = new Texture("note1.png");
        //Attention a ce que le endTime soit tjrs supp à time !!!!
        this.endTime = endTime; // Initialiser endTime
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
    public void draw(SpriteBatch batch, float currentTime) {
        float yStart = GameConfig.HIT_LINE_Y + (getTime() - currentTime) * GameConfig.SCROLL_SPEED;
        float yEnd = GameConfig.HIT_LINE_Y + (endTime - currentTime) * GameConfig.SCROLL_SPEED;

        // Clipper yStart et yEnd pour ne pas dépasser en bas
        float clippedYStart = Math.max(yStart, MIN_Y);
        float clippedYEnd = Math.max(yEnd, MIN_Y);

        // Ne dessiner que si au moins une partie est visible
        if (clippedYEnd > MIN_Y) {

            // Calculer la hauteur ajustée
            float height = clippedYEnd - clippedYStart;

            // Dessiner le corps de la hold note (body)
            if (height > 0) {
                float bodyY = clippedYStart + 50;

                // Ajuster la hauteur si yStart était en dessous de MIN_Y
                float bodyHeight = height;
                if (yStart < MIN_Y) {
                    bodyHeight = clippedYEnd - MIN_Y;
                    bodyY = MIN_Y + 50;
                }

                if (bodyHeight > 0) {
                    batch.draw(holdBodyTexture, GameConfig.COLUMN_X[getColumn()], bodyY, 100, bodyHeight);
                }
            }

            // Dessiner la base (tap texture) seulement si visible
            if (yStart >= MIN_Y) {
                batch.draw(tapTexture, GameConfig.COLUMN_X[getColumn()], yStart, 100, 100);
            }

            // Dessiner la tête seulement si visible
            if (yEnd >= MIN_Y) {
                batch.draw(holdHeadTexture, GameConfig.COLUMN_X[getColumn()], yEnd + 50, 100, 50);
            }
        }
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
    public float getEndTime() {
        return endTime;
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

    public boolean isHeld() { return isHeld; }

    public void setFinished() {
        finished = true;
    }

    public boolean isFinished() {
        return finished;
    }
}


