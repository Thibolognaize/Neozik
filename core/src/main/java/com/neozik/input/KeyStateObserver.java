package com.neozik.input;
/**
 * Observer interface that receives updates about the current global key state.
 *
 * It is used to track which keys are currently being held down, for example:
 * displaying a virtual keyboard or visual feedback in the UI.
 */
public interface KeyStateObserver {
    /**
     * Called every time the set of pressed keys changes.
     *
     * @param pressedKeys A string containing the currently pressed keys (e.g. "DF").
     */
    void onKeyStateChanged(String pressedKeys);
}
