package com.neozik.gameplay;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HoldNoteTest {

    @Test
    public void testConstructorAndGetters() {
        float time = 2.0f;
        float duration = 1.5f;
        int column = 1;
        HoldNote holdNote = new HoldNote(time, duration, column);

        assertEquals(time, holdNote.getTime(), "Le temps doit correspondre à celui passé au constructeur.");
        assertEquals(duration, holdNote.getDuration(), "La durée doit correspondre à celle passée au constructeur.");
        assertEquals(column, holdNote.getColumn(), "La colonne doit correspondre à celle passée au constructeur.");
        assertFalse(holdNote.isHit(), "Initialement, la note ne doit pas être touchée.");
        assertFalse(holdNote.isActivated(), "Initialement, la note ne doit pas être activée.");
    }

    @Test
    public void testStartHold() {
        float time = 2.0f;
        float duration = 1.5f;
        int column = 1;
        HoldNote holdNote = new HoldNote(time, duration, column);

        holdNote.startHold();
        assertTrue(holdNote.isActivated(), "La note doit être activée après startHold.");
    }

    @Test
    public void testStopHold() {
        float time = 2.0f;
        float duration = 1.5f;
        int column = 1;
        HoldNote holdNote = new HoldNote(time, duration, column);

        holdNote.startHold();
        holdNote.stopHold();
        assertFalse(holdNote.isActivated(), "La note ne doit pas être activée après stopHold.");
    }

    @Test
    public void testIsHit() {
        float time = 2.0f;
        float duration = 1.5f;
        int column = 1;
        HoldNote holdNote = new HoldNote(time, duration, column);

        assertFalse(holdNote.isHit(), "Initialement, la note ne doit pas être touchée.");

        holdNote.hit = true;
        assertTrue(holdNote.isHit(), "La note doit être marquée comme touchée.");
    }
}
