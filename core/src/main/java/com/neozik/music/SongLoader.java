package com.neozik.music;

import com.badlogic.gdx.Gdx;
import com.neozik.gameplay.HoldNote;
import com.neozik.gameplay.Note;
import com.neozik.gameplay.TapNote;

import java.util.ArrayList;
import java.util.Arrays;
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
        String fileContent = Gdx.files.internal(chartPath).readString();
        List<String> lines = Arrays.asList(fileContent.split("\r?\n")); // Split le contenu avec les retours a la ligne


        song.notes = parseCsv(lines);

        return song;
    }


    private static List<Note> parseCsv(List<String> lines) {
        List<Note> notes = new ArrayList<>();

        for (String line : lines) {
            if (line.startsWith("#")) continue; // commentaire

            String[] data = line.split(","); // La séparation des csv est : ','

            float time = Float.parseFloat(data[0]); // Premiere column = time
            float end = Float.parseFloat(data[1]); // Deuxieme column = endTime
            int col   = Integer.parseInt(data[2]); // 3 eme = placement

            if (end != 0) {
                notes.add(new HoldNote(time, end, col));
            } else {
                notes.add(new TapNote(time, col));
            }
        }

        return notes;
    }
}
