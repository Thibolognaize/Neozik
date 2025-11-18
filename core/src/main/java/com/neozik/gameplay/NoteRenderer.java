package com.neozik.gameplay;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.neozik.config.GameConfig;

import java.util.List;

/**
 * Handle the rendering of a Note
 */
public class NoteRenderer {

    private final Texture tapTexture;
    private final Texture holdBodyTexture;
    private final Texture holdHeadTexture;

    /**
     * @deprecated Now use draw from {@link TapNote} or {@link HoldNote}
     */
    public NoteRenderer() {
        tapTexture = new Texture("note1.png");
        holdBodyTexture = new Texture("keyL.png");
        holdHeadTexture = new Texture("keyT.png");
    }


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

    public void dispose() {
        tapTexture.dispose();
        holdBodyTexture.dispose();
        holdHeadTexture.dispose();
    }
}
