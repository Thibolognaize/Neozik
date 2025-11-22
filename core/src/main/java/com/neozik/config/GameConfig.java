package com.neozik.config;

/**
 * The {@code GameConfig} class contains all the constants required to configure the game.
 * <p>
 * This includes the scroll speed of the notes, the hit line position, and the horizontal positions of the note columns.
 * </p>
 */
public class GameConfig {

    /**
     * The scroll speed of the gameplay, in units per second.
     * <p>
     * Determines how fast the notes move down the screen.
     * </p>
     */
    public static final float SCROLL_SPEED = 1.55f;

    /**
     * The Y-coordinate of the hit line, in pixels.
     * <p>
     * Notes must be hit when they reach this vertical position.
     * </p>
     */
    public static final float HIT_LINE_Y = 98f;

    /**
     * The X-coordinates of the 4 note columns.
     * Used by {@link com.neozik.gameplay.NoteRenderer} to position the notes.w
     */
    public static final float[] COLUMN_X = {0, 100, 200, 300};

    public static final float  GAMEPLAY_OPPACITY = 0.7f; // oppacité du gameplay
}
