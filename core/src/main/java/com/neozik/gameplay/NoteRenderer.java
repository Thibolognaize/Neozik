package com.neozik.gameplay;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.neozik.config.GameConfig;
import java.util.List;

/**
 * Handle the rendering of a Note
 */
public class NoteRenderer {
    /**
     * Renders the list of notes on screen.
     *
     * @param batch The {@link SpriteBatch} used to draw the notes.
     * @param notes The list of notes to render.
     * @param currentTime The current time in the game, used to determine the position of the notes.
     */
    public void render(SpriteBatch batch, List<Note> notes, float currentTime) {
        for (Note note : notes) {
            note.draw(batch, currentTime);
        }
    }
}
