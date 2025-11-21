package com.neozik.gameplay;

public class NoteHitResult {
    public Judgement judgement;
    public Note note;

    public NoteHitResult(Judgement j, Note n) {
        this.judgement = j;
        this.note = n;
    }
}
