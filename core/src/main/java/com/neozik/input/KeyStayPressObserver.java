package com.neozik.input;
/**
 * Observer interface used to detect when a held key is released.
 *
 * This is especially useful for processing Hold Notes: determining whether the
 * player held the key long enough before releasing it.
 */
public interface KeyStayPressObserver {
    /**
     * Called when a previously held key is released.
     *
     * @param column The column index of the released key.
     */
    void onKeyStayPress(int column);
}
