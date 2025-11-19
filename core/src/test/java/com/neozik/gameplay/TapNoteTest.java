package com.neozik.gameplay;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TapNoteTest {

    @Test
    public void testConstructorAndGetters() {
        float time = 1.0f;
        int duration = 500; // durée en millisecondes
        int column = 2;
        TapNote tapNote = new TapNote(time, duration, column);

        assertEquals(time, tapNote.getTime(), "Le temps doit correspondre à celui passé au constructeur.");
        assertEquals(column, tapNote.getColumn(), "La colonne doit correspondre à celle passée au constructeur.");
        assertFalse(tapNote.isHit(), "Initialement, la note ne doit pas être touchée.");
    }

    @Test
    public void testIsHit() {
        float time = 1.0f;
        int duration = 500;
        int column = 2;
        TapNote tapNote = new TapNote(time, duration, column);

        assertFalse(tapNote.isHit(), "Initialement, la note ne doit pas être touchée.");

        tapNote.hit = true;
        assertTrue(tapNote.isHit(), "La note doit être marquée comme touchée.");
    }

    @Test
    public void testIsActivated() {
        float time = 1.0f;
        int duration = 500;
        int column = 2;
        TapNote tapNote = new TapNote(time, duration, column);

        assertFalse(tapNote.isActivated(), "Une TapNote ne doit jamais être activée comme une HoldNote.");
    }
}
