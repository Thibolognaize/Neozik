package com.neozik.input;

/**
 * Observer interface used to detect the moment a key is pressed (keydown).
 *
 * Implementations of this interface typically trigger note hit logic in a
 * rhythm game when the player taps a key.
 */
public interface KeyPressObserver {
    /**
     * Called when a key is pressed.
     *
     * @param column The column index of the pressed key (0 = D, 1 = F, 2 = J, 3 = K).
     */
    void onKeyPressed(int column);
}
