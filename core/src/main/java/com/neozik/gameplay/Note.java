package com.neozik.gameplay;

public class Note {

    public float time;
    public float endTime;
    public int column;
    public boolean hit = false;
    public boolean holding = false;

    public boolean isHold() {
        return endTime > 0;
    }

    public Note(float time, float endTime, int column) {
        this.time = time;
        this.endTime = endTime;
        this.column = column;
    }
}
