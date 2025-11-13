package com.neozik;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import java.util.ArrayList;
import java.util.List;

abstract class InputManager implements ApplicationListener {
    protected int[] controlKeys = {Input.Keys.D, Input.Keys.F, Input.Keys.J, Input.Keys.K};
    private List<KeyStateObserver> observers = new ArrayList<>();

    // Méthode pour ajouter un observateur
    public void addObserver(KeyStateObserver observer) {
        observers.add(observer);
    }

    // Méthode pour notifier tous les observateurs
    protected void notifyObservers(String pressedKeys) {
        for (KeyStateObserver observer : observers) {
            observer.onKeyStateChanged(pressedKeys);
        }
    }

    protected String captureInput() {
        StringBuilder pressedKeys = new StringBuilder();
        for (int keycode : controlKeys) {
            if (Gdx.input.isKeyPressed(keycode)) {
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
        notifyObservers(keys); // Notifie les observateurs
        return keys;
    }
}
