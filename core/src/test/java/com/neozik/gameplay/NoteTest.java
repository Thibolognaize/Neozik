package com.neozik.gameplay;

import static org.junit.jupiter.api.Assertions.*;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import org.junit.jupiter.api.Test;

public class NoteTest {

    // Sous-classe de test pour Note (puisque Note est abstraite)
    private static class TestNote extends Note {
        public TestNote(float time, int column) {
            super(time, column);
        }

        @Override
        public boolean isActivated() {
            return false;
        }


        @Override
        public void draw(SpriteBatch batch) {
        }


        @Override
        public boolean isHit() {
            return hit;
        }
    }

    @Test
    public void testNoteCreation() {
        TestNote note = new TestNote(1.0f, 0);
        assertEquals(1.0f, note.getTime());
        assertEquals(0, note.getColumn());
    }

    @Test
    public void testNoteHit() {
        TestNote note = new TestNote(1.0f, 0);
        assertFalse(note.isHit());
        note.hit = true;
        assertTrue(note.isHit());
    }

    @Test
    public void testIsHold() {
        TestNote note = new TestNote(1.0f, 0);
        assertFalse(note.isHold());
    }
}
