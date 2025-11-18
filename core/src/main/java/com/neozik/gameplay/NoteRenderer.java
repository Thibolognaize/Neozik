package com.neozik.gameplay;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.neozik.config.GameConfig;
import java.util.List;
/**
 * Handle the rendering of a Note
 */
public class NoteRenderer {
    private final Texture tapTexture; // The texture used to render tap notes
    private final Texture holdBodyTexture; // The texture used to render the body of hold notes
    private final Texture holdHeadTexture; // The texture used to render the head of hold notes

    /**
     * @deprecated Now use draw from {@link TapNote} or {@link HoldNote}
     */
    public NoteRenderer() {
        tapTexture = new Texture("note1.png");
        holdBodyTexture = new Texture("keyL.png");
        holdHeadTexture = new Texture("keyT.png");
    }

    /**
     * Renders the list of notes on screen.
     *
     * @param batch The {@link SpriteBatch} used to draw the notes.
     * @param notes The list of notes to render.
     * @param currentTime The current time in the game, used to determine the position of the notes.
     */
    public void render(SpriteBatch batch, List<Note> notes, float currentTime) {
        for (Note note : notes) { // Boucle sur chaqune des notes
            float yStart = GameConfig.HIT_LINE_Y + (note.getTime() - currentTime) * GameConfig.SCROLL_SPEED;
            if (note.isHold()) {
                float yEnd = GameConfig.HIT_LINE_Y + (note.endTime - currentTime) * GameConfig.SCROLL_SPEED;
                float height = yEnd - yStart;
                // long note
                batch.draw(holdBodyTexture, GameConfig.COLUMN_X[note.getColumn()], yStart + 50, 100, height); //sprite x, y, width, heigh
                batch.draw(tapTexture, GameConfig.COLUMN_X[note.getColumn()], yStart, 100, 100);
                batch.draw(holdHeadTexture, GameConfig.COLUMN_X[note.getColumn()], yEnd + 50, 100, 50);
            } else {
                // tap note
                batch.draw(tapTexture, GameConfig.COLUMN_X[note.getColumn()], yStart, 100, 100);
            }
        }
    }

    /**
     * Disposes of the textures used by the renderer.
     * This method should be called when the renderer is no longer needed to free up resources.
     */
    public void dispose() {
        tapTexture.dispose();
        holdBodyTexture.dispose();
        holdHeadTexture.dispose();
    }
}
