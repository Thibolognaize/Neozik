package com.neozik.gameplay;

import com.neozik.config.GameConfig;

import java.util.ArrayList;
import java.util.List;

/**
 * Manages a list of notes and provides methods to manipulate them.
 */
public class NoteManager {
    private List<Note> notes; // The list of notes managed by this class
    private static final float precision= 150f; // ±150ms to catch the note*
    private HoldNote[] activeHolds = new HoldNote[4]; //Track active hold notes by column
    private static final float zoneInferieure = -50f;
    /**
     * Gets the time of the last note in the list.
     *
     * @return The time of the last note, or 0 if the list is empty.
     */
    public float getLastNoteTime() {
        if (notes.isEmpty()) return 0;
        return notes.get(notes.size() - 1).getTime();
    }
    public NoteManager(List<Note> notes) {
        this.notes = notes;
    }
    public NoteManager() {
        this.notes = new ArrayList<>();
    }

    /**
     * TODO: A remplacer par un lecteur de fichier csv pour lire les notes
     * Loads demo notes into the list.
     * This method is used to populate the list with default notes for demonstration purposes.
     */
    public void loadDemoNotes() {
        // Demo notes implementation
        notes.add(new TapNote(1981, 0, 1));
        notes.add(new TapNote(2928, 0, 2));
        notes.add(new HoldNote(5600, 111000, 1));

    }

    /**
     * Gets the list of notes.
     *
     * @return The list of notes.
     */
    public List<Note> getNotes() {
        return notes;
    }

    /**
     * Checks if there's a note in the specified column within the hit window
     * and removes it if found.
     *
     * @param column The column to check (0=D, 1=F, 2=J, 3=K)
     * @param currentTime The current time in milliseconds
     * @return true if a note was successfully hit and removed, false otherwise
     */
    public boolean hitNote(int column, float currentTime) {
        for (int i = 0; i < notes.size(); i++) {
            Note note = notes.get(i);
            // Check if the note is in the correct column
            if (note.getColumn() != column) continue;
            float timeDiff = Math.abs(note.getTime() - currentTime);
            // Note is within the hit window
            if (timeDiff <= precision) {
                if (note instanceof HoldNote) {
                    HoldNote holdNote = (HoldNote) note;
                    holdNote.startHold();
                    holdNote.hit = true;
                    activeHolds[column] = holdNote; // Track hold active
                    System.out.println(column);
                    return true;
                }
                notes.remove(i);
                return true; // Note was hit and removed
            }
        }
        return false; // No note was hit
    }

    /**
     * @param column
     * @param currentTime
     */
    public void onKeyStayPress(int column, float currentTime) {
        HoldNote holdNote = activeHolds[column];

        if (holdNote == null) return; // Pas de hold active sur cette colonne

        holdNote.stopHold();

        // Vérifier si la hold a été maintenue assez longtemps
        if (currentTime >= holdNote.getEndTime() - precision) {
            // Hold réussie !
            notes.remove(holdNote);
            System.out.println("Hold note complétée sur colonne " + column);
        } else {
            // Hold relâchée trop tôt = échec
            System.out.println("Hold note ratée (relâchée trop tôt) sur colonne " + column);
            notes.remove(holdNote); // On la retire quand même
        }

        activeHolds[column] = null; // Libérer le slot
    }

    /**
     * Updates the status of currently active “hold” notes.
     * This method scans each column to check if a hold is in progress.
     * If a hold note is active but its status indicates that it is no longer held (key released), then it is deactivated and removed from activeHolds.
     * @param currentTime the current game time (not used here but can be useful if you want to manage time logic later)
     */
    public void updateHoldNotes(float currentTime) {
        for (int i = 0; i < 4; i++) {
            HoldNote holdNote = activeHolds[i];

            if (holdNote != null) {
                // Si la hold est encore active ET qu'on a dépassé le endTime + tolérance
                if (holdNote.isActivated() && currentTime >= holdNote.getEndTime() + precision) {
                    // Hold complétée automatiquement (trop longue)
                    notes.remove(holdNote);
                    activeHolds[i] = null;
                    System.out.println("Hold note auto-complétée (fin dépassée) colonne " + i);
                }
                // Si la touche a été relâchée pendant la hold (isActivated = false)
                else if (!holdNote.isActivated()) {
                    activeHolds[i] = null;
                }
            }
        }
    }

    public void suppNoteOut(float currentTime){
        notes.removeIf(note -> {
            if (note instanceof HoldNote) {
                HoldNote holdNote = (HoldNote) note;

                // Ne PAS supprimer si la hold est activement maintenue
                if (holdNote.isActivated()) {
                    System.out.println("Hold note active, on ne supprime pas (colonne " + holdNote.getColumn() + ")");
                    return false;
                }

                // Pour les hold notes NON activées : vérifier si la TÊTE est sortie
                float headY = GameConfig.HIT_LINE_Y + (holdNote.getEndTime() - currentTime) * GameConfig.SCROLL_SPEED;

                if (headY < zoneInferieure) {
                    // Libérer la hold active si elle existe (normalement ne devrait pas arriver)
                    for (int i = 0; i < 4; i++) {
                        if (activeHolds[i] == holdNote) {
                            activeHolds[i] = null;
                        }
                    }
                    System.out.println("Hold note manquée (sortie d'écran) colonne " + holdNote.getColumn());
                    return true;
                }

                return false;
            } else {
                // Pour les tap notes : vérifier si elles sont sorties en bas
                float noteY = GameConfig.HIT_LINE_Y + (note.getTime() - currentTime) * GameConfig.SCROLL_SPEED;
                if (noteY < zoneInferieure) {
                    System.out.println("Tap note manquée (sortie d'écran) colonne " + note.getColumn());
                    return true;
                }
                return false;
            }
        });
    }
}
