package com.neozik.gameplay;

public enum Judgement {
    MARVELOUS(320),
    PERFECT(300),
    GREAT(200),
    GOOD(100),
    BAD(50),
    MISS(0);

    public final int score;

    Judgement(int score) {
        this.score = score;
    }
}

