package com.neozik.gameplay;

import java.util.ArrayList;
import java.util.List;

public class NoteManager {
    private final List<Note> notes = new ArrayList<>();

    public float getLastNoteTime() {
        if (notes.isEmpty()) return 0;
        return notes.get(notes.size() - 1).time;
    }

    public void loadDemoNotes() {
        notes.add(new Note(2281,0,2));
        notes.add(new Note(3614,4947,1));
        notes.add(new Note(4947,0,0));
        notes.add(new Note(6281,0,2));
        notes.add(new Note(7614,0,3));
        notes.add(new Note(8947,0,1));
        notes.add(new Note(10281,0,0));
        notes.add(new Note(11614,0,3));
        notes.add(new Note(12281,0,2));
        notes.add(new Note(12947,0,3));
        notes.add(new Note(14281,0,0));
        notes.add(new Note(14947,15614,1));
        notes.add(new Note(15614,0,0));
        notes.add(new Note(16947,0,3));
        notes.add(new Note(17614,0,2));
        notes.add(new Note(18281,0,3));
        notes.add(new Note(19614,0,0));
        notes.add(new Note(20281,0,1));
        notes.add(new Note(20947,0,0));
        notes.add(new Note(22281,0,3));
        notes.add(new Note(22947,0,2));
        notes.add(new Note(23614,0,3));
        notes.add(new Note(24947,0,0));
        notes.add(new Note(25614,0,1));
        notes.add(new Note(26281,0,0));
        notes.add(new Note(27614,0,3));
        notes.add(new Note(28281,0,2));
        notes.add(new Note(28947,0,3));
        notes.add(new Note(30281,0,0));
        notes.add(new Note(30947,0,1));
        notes.add(new Note(31614,0,0));
        notes.add(new Note(32947,0,1));
        notes.add(new Note(33447,0,1));
        notes.add(new Note(33947,0,1));
        notes.add(new Note(34614,0,3));
        notes.add(new Note(35614,0,2));
        notes.add(new Note(36114,0,2));
        notes.add(new Note(36614,0,2));
        notes.add(new Note(37281,0,0));
        notes.add(new Note(38281,0,0));
        notes.add(new Note(38781,0,0));
        notes.add(new Note(39281,0,0));
        notes.add(new Note(39947,0,2));
        notes.add(new Note(40947,0,3));
        notes.add(new Note(41447,0,2));
        notes.add(new Note(41947,0,1));
        notes.add(new Note(42614,0,3));
        notes.add(new Note(43614,0,2));
        notes.add(new Note(44114,0,2));
        notes.add(new Note(44614,0,2));
        notes.add(new Note(45281,0,0));
        notes.add(new Note(46281,0,1));
        notes.add(new Note(46781,0,1));
        notes.add(new Note(47281,0,1));
        notes.add(new Note(47947,0,3));
        notes.add(new Note(48947,0,0));
        notes.add(new Note(49447,0,0));
        notes.add(new Note(49947,0,0));
        notes.add(new Note(50614,0,2));
        notes.add(new Note(51614,0,0));
        notes.add(new Note(52114,0,1));
        notes.add(new Note(52614,0,2));
        notes.add(new Note(53281,0,0));
        notes.add(new Note(54281,0,3));
        notes.add(new Note(55614,0,2));
        notes.add(new Note(56947,0,0));
        notes.add(new Note(58281,0,1));


    }

    public List<Note> getNotes() {
        return notes;
    }
}
