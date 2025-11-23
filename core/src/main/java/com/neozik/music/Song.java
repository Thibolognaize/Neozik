package com.neozik.music;

import com.badlogic.gdx.audio.Music;
import java.util.List;
import com.neozik.gameplay.Note;

public class Song {
    public String title;
    public String folder;  // dossier dans /assets/maps/

    public Music music;
    public List<Note> notes;

    /**
     * Constructor of a song: <br>Initialize a song to play in the game
     * @param title
     * @param folder
     */
    public Song(String title, String folder) {
        this.title = title;
        this.folder = folder;
    }
}
