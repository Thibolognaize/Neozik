package com.neozik.input;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;

import java.util.ArrayList;
import java.util.List;

/**
 * Manages all keyboard inputs for a rhythm game.
 *
 * This class centralizes the detection of:
 * <ul>
 *     <li>pressed keys (keydown)</li>
 *     <li>keys held down and then released (keyup for Hold Notes)</li>
 *     <li>the global state of keys (D, F, J, K)</li>
 * </ul>
 *
 * It uses several types of observers:
 * <ul>
 *     <li>{@link KeyStateObserver}: receives a string representing the keys currently pressed</li>
 *     <li>{@link KeyPressObserver}: notified when a key is *pressed*</li>
 *     <li>{@link KeyStayPressObserver}: notified when a key is *released after being held down*</li>
 * </ul>
 *
 * The default keys controlled are: D, F, J, and K.
 */
public class InputManager {

    protected int[] controlKeys = {Input.Keys.D, Input.Keys.F, Input.Keys.J, Input.Keys.K};
    private final List<KeyStateObserver> observers = new ArrayList<>();
    private final List<KeyPressObserver> KeyPressObservers = new ArrayList<>();
    private final List<KeyStayPressObserver> KeyStayPressObservers = new ArrayList<>();
    private boolean[] previousKeyStates = new boolean[4];

    /**
     * Adds an observer that listens for global key state updates.
     *
     * @param observer The {@link KeyStateObserver} to register.
     */
    public void addObserver(KeyStateObserver observer) {
        observers.add(observer);
    }
    /**
     * Notifies all observers of the current string of pressed keys.
     *
     * @param pressedKeys A string representing currently pressed keys (e.g. "DF").
     */
    protected void notifyObservers(String pressedKeys) {
        for (KeyStateObserver observer : observers) {
            observer.onKeyStateChanged(pressedKeys);
        }
    }


    /**
     * Registers an observer to be notified when a key is pressed.
     *
     * @param observer A {@link KeyPressObserver} instance.
     */
    public void addKeyPressObserver(KeyPressObserver observer) {
        KeyPressObservers.add(observer);
    }
    /**
     * Notifies all observers that a key has just been pressed.
     *
     * @param column The column index (0 = D, 1 = F, 2 = J, 3 = K).
     */
    protected void notifyKeyPressed(int column){
        for (KeyPressObserver observer : KeyPressObservers) {
            observer.onKeyPressed(column);
        }
    }
    /**
     * Registers an observer that will be notified when a held key is released.
     *
     * @param observer A {@link KeyStayPressObserver} instance.
     */
    public void addKeyStayPressObserver(KeyStayPressObserver observer) {
        KeyStayPressObservers.add(observer);
    }
    /**
     * Notifies observers that a previously held key has been released.
     *
     * @param column The column index (0 = D, 1 = F, 2 = J, 3 = K).
     */
    protected void notifyKeyStayPress(int column) {
        for (KeyStayPressObserver observer : KeyStayPressObservers) {
            observer.onKeyStayPress(column);
        }
    }
    /**
     * Captures and analyzes the current state of the input keys.
     *
     * This method:
     * <ul>
     *     <li>Detects newly pressed keys (keydown)</li>
     *     <li>Detects released keys that were previously held (keyup)</li>
     *     <li>Builds a string representing currently pressed keys</li>
     *     <li>Notifies all registered observers</li>
     * </ul>
     *
     * @return A string containing all currently pressed keys (example: "DFJ").
     */
    public String captureInput() {
        StringBuilder pressedKeys = new StringBuilder();

        for (int i = 0; i < controlKeys.length; i++) {
            int keycode = controlKeys[i];
            boolean isPressed = Gdx.input.isKeyPressed(keycode);

            // Détecter le moment où la touche est enfoncée
            if (isPressed && !previousKeyStates[i]) {
                notifyKeyPressed(i); // colonne
            }
            //Détecter le moment où la touche est RELÂCHÉE
            if (!isPressed && previousKeyStates[i]) {
                notifyKeyStayPress(i);
            }
            previousKeyStates[i] = isPressed;

            if (isPressed) {
                switch (keycode) {
                    case Input.Keys.D:
                        pressedKeys.append('D');
                        break;
                    case Input.Keys.F:
                        pressedKeys.append('F');
                        break;
                    case Input.Keys.J:
                        pressedKeys.append('J');
                        break;
                    case Input.Keys.K:
                        pressedKeys.append('K');
                        break;
                }
            }
        }
        String keys = pressedKeys.toString();
        notifyObservers(keys);
        return keys;
    }

}
