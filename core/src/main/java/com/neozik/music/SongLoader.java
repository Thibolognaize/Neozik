package com.neozik.music;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.neozik.gameplay.Note;

import java.util.ArrayList;
import java.util.List;

public class SongLoader {

    public static Song loadSong(String folderName) {

        // 1) Créer la structure Song
        Song song = new Song(folderName, folderName);

        // 2) Charger la musique
        String musicPath = "maps/" + folderName + "/music.mp3";
        song.music = Gdx.audio.newMusic(Gdx.files.internal(musicPath));

        // 3) Charger le CSV
        String chartPath = "maps/" + folderName + "/chart.csv";
        List<String> lines = Gdx.files.internal(chartPath).readString().lines().toList();

        song.notes = parseCsv(lines);

        return song;
    }


    private static List<Note> parseCsv(List<String> lines) {
        List<Note> notes = new ArrayList<>();

        for (String line : lines) {
            if (line.startsWith("#")) continue; // commentaire

            String[] data = line.split(",");

            float time = Float.parseFloat(data[0]);
            float end = Float.parseFloat(data[1]);
            int col   = Integer.parseInt(data[2]);

//            notes.add(new Note(time, end, col));
        }

        return notes;
    }
}
