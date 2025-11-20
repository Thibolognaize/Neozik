package com.neozik.gameplay;
import java.util.ArrayList;
import java.util.List;
/**
 * Manages a list of notes and provides methods to manipulate them.
 */
public class NoteManager {
    private final List<Note> notes; // The list of notes managed by this class
    private static final float precision= 150f; // ±150ms to catch the note
    /**
     * Gets the time of the last note in the list.
     *
     * @return The time of the last note, or 0 if the list is empty.
     */
    public float getLastNoteTime() {
        if (notes.isEmpty()) return 0;
        return notes.get(notes.size() - 1).getTime();
    }
    public NoteManager(List<Note> notes) {
        this.notes = notes;
    }
    public NoteManager() {
        this.notes = new ArrayList<>();
    }

    /**
     * Loads demo notes into the list.
     * This method is used to populate the list with default notes for demonstration purposes.
     */
    public void loadDemoNotes() {
        // Demo notes implementation
        notes.add(new TapNote(1981, 0, 1));
        notes.add(new TapNote(2928, 3928, 2));
        notes.add(new TapNote(3928, 0, 2));
    }

    /**
     * Gets the list of notes.
     *
     * @return The list of notes.
     */
    public List<Note> getNotes() {
        return notes;
    }

    /**
     * Checks if there's a note in the specified column within the hit window
     * and removes it if found.
     *
     * @param column The column to check (0=D, 1=F, 2=J, 3=K)
     * @param currentTime The current time in milliseconds
     * @return true if a note was successfully hit and removed, false otherwise
     */
    public boolean suppNote(int column, float currentTime) {
        for (int i = 0; i < notes.size(); i++) {
            Note note = notes.get(i);

            // Vérifier si la note est dans la bonne colonne
            if (note.getColumn() != column) continue;

            float timeDiff = Math.abs(note.getTime() - currentTime);

            // Note est dans la fenêtre de hit
            if (timeDiff <= precision) {
                notes.remove(i);
                return true; // les notes seront récuperer
            }
        }

        return false; // Pas de note à récupérer
    }

}
