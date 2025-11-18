package com.neozik.gameplay;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.neozik.config.GameConfig;

import java.util.List;

public class NoteRenderer {

    private final Texture tapTexture;
    private final Texture holdBodyTexture;
    private final Texture holdHeadTexture;

    public NoteRenderer() {
        tapTexture = new Texture("note1.png");
        holdBodyTexture = new Texture("keyL.png");
        holdHeadTexture = new Texture("keyT.png");
    }

    public void render(SpriteBatch batch, List<Note> notes, float currentTime) {
        for (Note note : notes) {

            float yStart = GameConfig.HIT_LINE_Y + (note.time - currentTime) * GameConfig.SCROLL_SPEED;

            if (note.isHold()) {
                float yEnd = GameConfig.HIT_LINE_Y + (note.endTime - currentTime) * GameConfig.SCROLL_SPEED;
                float height = yEnd - yStart;
                // long note
                batch.draw(holdBodyTexture, GameConfig.COLUMN_X[note.column], yStart + 50, 100, height); //sprite x, y, width, heigh
                batch.draw(tapTexture, GameConfig.COLUMN_X[note.column], yStart, 100, 100);
                batch.draw(holdHeadTexture, GameConfig.COLUMN_X[note.column], yEnd + 50, 100, 50);
            } else {
                // tap note
                batch.draw(tapTexture, GameConfig.COLUMN_X[note.column], yStart, 100, 100);
            }
        }
    }

    public void dispose() {
        tapTexture.dispose();
        holdBodyTexture.dispose();
        holdHeadTexture.dispose();
    }
}
