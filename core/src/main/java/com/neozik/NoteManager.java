package com.neozik;


import com.neozik.Note;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class NoteManager {
    private final List<Note> notes = new ArrayList<>();

    public void loadDemoNotes() {
        notes.add(new Note(1000, 0, 0));
        notes.add(new Note(1500, 2500, 1));
        notes.add(new Note(2000, 0, 2));
        notes.add(new Note(3000, 5000, 3));
    }

    public List<Note> getNotes() {
        return notes;
    }


}
