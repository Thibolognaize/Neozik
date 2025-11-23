package com.neozik.gameplay;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

public class NoteManagerTest {
    NoteManager noteManager;
    @Test
    public void testGetLastNoteTimeWithEmptyList() {
        NoteManager noteManager = new NoteManager();

        float lastNoteTime = noteManager.getLastNoteTime();
        assertEquals(0, lastNoteTime, "Le temps doit être 0 si la liste est vide.");
    }


    @Test
    public void testLoadDemoNotes() {
        NoteManager noteManager = new NoteManager();
        noteManager.loadDemoNotes();
        List<Note> notes = noteManager.getNotes();
        assertFalse(notes.isEmpty(), "La liste de notes ne doit pas être vide après le chargement des notes de démonstration.");
    }

    @Test
    public void testHitNoteSuccess() {
        noteManager.getNotes().add(new TapNote(1000, 0, 1));

        boolean result = noteManager.hitNote(0, 1000);
        assertTrue(result, "La note doit être touchée avec succès.");
        assertTrue(noteManager.getNotes().isEmpty(), "La note doit être retirée de la liste.");
    }

    @Test
    public void testHitNoteOutsidePrecision() {
        noteManager.getNotes().add(new TapNote(1000, 0, 1));

        boolean result = noteManager.hitNote(0, 1200);
        assertFalse(result, "La note ne doit pas être touchée en dehors de la fenêtre de précision.");
        assertEquals(1, noteManager.getNotes().size(), "La note doit rester dans la liste.");
    }

    @Test
    public void testHitNoteWrongColumn() {
        noteManager.getNotes().add(new TapNote(1000, 0, 1));

        boolean result = noteManager.hitNote(1, 1000);
        assertFalse(result, "La note ne doit pas être touchée si la colonne est incorrecte.");
        assertEquals(1, noteManager.getNotes().size(), "La note doit rester dans la liste.");
    }


}
