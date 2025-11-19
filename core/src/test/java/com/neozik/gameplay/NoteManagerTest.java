package com.neozik.gameplay;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

public class NoteManagerTest {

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
}
