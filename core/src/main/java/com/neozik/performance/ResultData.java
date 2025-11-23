package com.neozik.performance; // ← adapte selon ton dossier

import com.neozik.music.Song;

public class ResultData {

    public final int score, combo, maxCombo;
    public final float accuracy;

    public final int marv, perf, great, good, bad, miss;
    public final String rank;
    public final Song song;

    public ResultData(int score, int combo, int maxCombo, float accuracy,
                      int marv, int perf, int great, int good, int bad, int miss,
                      String rank, Song song)
    {
        this.score = score;
        this.combo = combo;
        this.maxCombo = maxCombo;
        this.accuracy = accuracy;
        this.marv = marv;
        this.perf = perf;
        this.great = great;
        this.good = good;
        this.bad = bad;
        this.miss = miss;
        this.rank = rank;
        this.song = song;
    }
}
