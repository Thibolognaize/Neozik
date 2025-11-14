package com.neozik;

import com.badlogic.gdx.Gdx;

public class Main extends Screen {
    private NoteManager noteManager;
    private float currentTime = 0;

    @Override
    public void create() {
        super.create(); // Crée les textures, boutons, etc.
        noteManager = new NoteManager();
        noteManager.loadDemoNotes(); // Charge les notes de test
    }

    @Override
    public void render() {
        float delta = Gdx.graphics.getDeltaTime() * 1000; // en millisecondes
        currentTime += delta;

        super.render(); // Fond + touches
        super.render(noteManager, currentTime); // Notes
    }
}
