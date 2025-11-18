package com.neozik.gameplay;
import java.util.ArrayList;
import java.util.List;
/**
 * Manages a list of notes and provides methods to manipulate them.
 */
public class NoteManager {
    private final List<Note> notes = new ArrayList<>(); // The list of notes managed by this class

    /**
     * Gets the time of the last note in the list.
     *
     * @return The time of the last note, or 0 if the list is empty.
     */
    public float getLastNoteTime() {
        if (notes.isEmpty()) return 0;
        return notes.get(notes.size() - 1).getTime();
    }

    /**
     * Loads demo notes into the list.
     * This method is used to populate the list with default notes for demonstration purposes.
     */
    public void loadDemoNotes() {
        // Demo notes implementation
        notes.add(new TapNote(1981, 0, 1));
        notes.add(new TapNote(2928, 0, 2));
    }

    /**
     * Gets the list of notes.
     *
     * @return The list of notes.
     */
    public List<Note> getNotes() {
        return notes;
    }
}
