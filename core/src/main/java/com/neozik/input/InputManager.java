package com.neozik.input;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;

import java.util.ArrayList;
import java.util.List;

public class InputManager {

    protected int[] controlKeys = {Input.Keys.D, Input.Keys.F, Input.Keys.J, Input.Keys.K};
    private final List<KeyStateObserver> observers = new ArrayList<>();
    private final List<KeyPressObserver> KeyPressObservers = new ArrayList<>();
    private boolean[] previousKeyStates = new boolean[4];

    public void addObserver(KeyStateObserver observer) {
        observers.add(observer);
    }

    protected void notifyObservers(String pressedKeys) {
        for (KeyStateObserver observer : observers) {
            observer.onKeyStateChanged(pressedKeys);
        }
    }



    public void addKeyPressObserver(KeyPressObserver observer) {
        KeyPressObservers.add(observer);
    }
    protected void notifyKeyPressed(int column){
        for (KeyPressObserver observer : KeyPressObservers) {
            observer.onKeyPressed(column);
        }
    }

    public String captureInput() {
        StringBuilder pressedKeys = new StringBuilder();

        for (int i = 0; i < controlKeys.length; i++) {
            int keycode = controlKeys[i];
            boolean isPressed = Gdx.input.isKeyPressed(keycode);

            // Détecter le moment où la touche est enfoncée (transition)
            if (isPressed && !previousKeyStates[i]) {
                notifyKeyPressed(i); // colonne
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
