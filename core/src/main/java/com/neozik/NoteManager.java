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
        notes.add(new Note(5000, 0, 1));
        notes.add(new Note(5100, 0, 2));
        notes.add(new Note(5200, 0, 3));
        notes.add(new Note(5500, 5900, 0));
        notes.add(new Note(6000, 0, 3));
        notes.add(new Note(6500, 7000, 1));
        notes.add(new Note(7000, 0, 2));
        notes.add(new Note(7500, 8000, 3));
        notes.add(new Note(8000, 0, 1));
        notes.add(new Note(8500, 0, 2));
        notes.add(new Note(9000, 0, 3));
        notes.add(new Note(9500, 10500, 0));

    }

    public List<Note> getNotes() {
        return notes;
    }


}
