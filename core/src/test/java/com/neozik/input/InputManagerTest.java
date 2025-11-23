package com.neozik.input;

import com.badlogic.gdx.Input;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class InputManagerTest {
    private InputManager inputManager;
    private KeyStateObserver mockKeyStateObserver;
    private KeyPressObserver mockKeyPressObserver;
    private KeyStayPressObserver mockKeyStayPressObserver;

    @BeforeEach
    public void setUp() {
        inputManager = new InputManager();
        mockKeyStateObserver = mock(KeyStateObserver.class);
        mockKeyPressObserver = mock(KeyPressObserver.class);
        mockKeyStayPressObserver = mock(KeyStayPressObserver.class);
    }

    @Test
    public void testAddKeyStateObserver() {
        inputManager.addObserver(mockKeyStateObserver);

        // Simuler une notification
        inputManager.notifyObservers("D");

        verify(mockKeyStateObserver).onKeyStateChanged("D");
    }

    @Test
    public void testAddKeyPressObserver() {
        inputManager.addKeyPressObserver(mockKeyPressObserver);

        // Simuler une notification
        inputManager.notifyKeyPressed(0);

        verify(mockKeyPressObserver).onKeyPressed(0);
    }

    @Test
    public void testAddKeyStayPressObserver() {
        inputManager.addKeyStayPressObserver(mockKeyStayPressObserver);

        // Simuler une notification
        inputManager.notifyKeyStayPress(0);

        verify(mockKeyStayPressObserver).onKeyStayPress(0);
    }

    @Test
    public void testNotifyObserversWithEmptyString() {
        inputManager.addObserver(mockKeyStateObserver);

        inputManager.notifyObservers("");

        verify(mockKeyStateObserver).onKeyStateChanged("");
    }

    @Test
    public void testNotifyObserversWithMultipleKeys() {
        inputManager.addObserver(mockKeyStateObserver);

        inputManager.notifyObservers("DFJK");

        verify(mockKeyStateObserver).onKeyStateChanged("DFJK");
    }

    @Test
    public void testNotifyKeyPressedAllColumns() {
        inputManager.addKeyPressObserver(mockKeyPressObserver);

        inputManager.notifyKeyPressed(0); // D
        inputManager.notifyKeyPressed(1); // F
        inputManager.notifyKeyPressed(2); // J
        inputManager.notifyKeyPressed(3); // K

        verify(mockKeyPressObserver).onKeyPressed(0);
        verify(mockKeyPressObserver).onKeyPressed(1);
        verify(mockKeyPressObserver).onKeyPressed(2);
        verify(mockKeyPressObserver).onKeyPressed(3);
    }

    @Test
    public void testNotifyKeyStayPressAllColumns() {
        inputManager.addKeyStayPressObserver(mockKeyStayPressObserver);

        inputManager.notifyKeyStayPress(0);
        inputManager.notifyKeyStayPress(1);
        inputManager.notifyKeyStayPress(2);
        inputManager.notifyKeyStayPress(3);

        verify(mockKeyStayPressObserver).onKeyStayPress(0);
        verify(mockKeyStayPressObserver).onKeyStayPress(1);
        verify(mockKeyStayPressObserver).onKeyStayPress(2);
        verify(mockKeyStayPressObserver).onKeyStayPress(3);
    }

    @Test
    public void testMultipleKeyStateObservers() {
        KeyStateObserver observer1 = mock(KeyStateObserver.class);
        KeyStateObserver observer2 = mock(KeyStateObserver.class);
        KeyStateObserver observer3 = mock(KeyStateObserver.class);

        inputManager.addObserver(observer1);
        inputManager.addObserver(observer2);
        inputManager.addObserver(observer3);

        inputManager.notifyObservers("DF");

        verify(observer1).onKeyStateChanged("DF");
        verify(observer2).onKeyStateChanged("DF");
        verify(observer3).onKeyStateChanged("DF");
    }

    @Test
    public void testMultipleKeyPressObservers() {
        KeyPressObserver observer1 = mock(KeyPressObserver.class);
        KeyPressObserver observer2 = mock(KeyPressObserver.class);

        inputManager.addKeyPressObserver(observer1);
        inputManager.addKeyPressObserver(observer2);

        inputManager.notifyKeyPressed(1);

        verify(observer1).onKeyPressed(1);
        verify(observer2).onKeyPressed(1);
    }

    @Test
    public void testMultipleKeyStayPressObservers() {
        KeyStayPressObserver observer1 = mock(KeyStayPressObserver.class);
        KeyStayPressObserver observer2 = mock(KeyStayPressObserver.class);

        inputManager.addKeyStayPressObserver(observer1);
        inputManager.addKeyStayPressObserver(observer2);

        inputManager.notifyKeyStayPress(2);

        verify(observer1).onKeyStayPress(2);
        verify(observer2).onKeyStayPress(2);
    }

    @Test
    public void testControlKeysArrayDefaultValues() {
        // Vérifier que les touches par défaut sont bien définies
        int[] expectedKeys = {Input.Keys.D, Input.Keys.F, Input.Keys.J, Input.Keys.K};
        assertArrayEquals(expectedKeys, inputManager.controlKeys);
    }

    @Test
    public void testObserverNotificationOrder() {
        ArgumentCaptor<String> captor = ArgumentCaptor.forClass(String.class);
        inputManager.addObserver(mockKeyStateObserver);

        inputManager.notifyObservers("D");
        inputManager.notifyObservers("DF");
        inputManager.notifyObservers("DFJ");

        verify(mockKeyStateObserver, times(3)).onKeyStateChanged(captor.capture());

        assertEquals("D", captor.getAllValues().get(0));
        assertEquals("DF", captor.getAllValues().get(1));
        assertEquals("DFJ", captor.getAllValues().get(2));
    }

    @Test
    public void testKeyPressNotificationOrder() {
        ArgumentCaptor<Integer> captor = ArgumentCaptor.forClass(Integer.class);
        inputManager.addKeyPressObserver(mockKeyPressObserver);

        inputManager.notifyKeyPressed(0);
        inputManager.notifyKeyPressed(1);
        inputManager.notifyKeyPressed(2);
        inputManager.notifyKeyPressed(3);

        verify(mockKeyPressObserver, times(4)).onKeyPressed(captor.capture());

        assertEquals(0, captor.getAllValues().get(0));
        assertEquals(1, captor.getAllValues().get(1));
        assertEquals(2, captor.getAllValues().get(2));
        assertEquals(3, captor.getAllValues().get(3));
    }

    @Test
    public void testMixedObserverTypes() {
        inputManager.addObserver(mockKeyStateObserver);
        inputManager.addKeyPressObserver(mockKeyPressObserver);
        inputManager.addKeyStayPressObserver(mockKeyStayPressObserver);

        inputManager.notifyObservers("D");
        inputManager.notifyKeyPressed(0);
        inputManager.notifyKeyStayPress(0);

        verify(mockKeyStateObserver).onKeyStateChanged("D");
        verify(mockKeyPressObserver).onKeyPressed(0);
        verify(mockKeyStayPressObserver).onKeyStayPress(0);
    }

    @Test
    public void testNoObserversRegistered() {
        // Vérifier que les notifications ne causent pas d'erreur sans observateurs
        assertDoesNotThrow(() -> {
            inputManager.notifyObservers("DFJK");
            inputManager.notifyKeyPressed(0);
            inputManager.notifyKeyStayPress(1);
        });
    }

    @Test
    public void testObserverWithNullString() {
        inputManager.addObserver(mockKeyStateObserver);

        // Le comportement peut varier selon l'implémentation
        // Ici on teste simplement que ça ne lance pas d'exception
        assertDoesNotThrow(() -> inputManager.notifyObservers(null));
    }

    @Test
    public void testRepeatedNotifications() {
        inputManager.addKeyPressObserver(mockKeyPressObserver);

        for (int i = 0; i < 10; i++) {
            inputManager.notifyKeyPressed(0);
        }

        verify(mockKeyPressObserver, times(10)).onKeyPressed(0);
    }

    @Test
    public void testAllColumnsSequentially() {
        inputManager.addKeyPressObserver(mockKeyPressObserver);
        inputManager.addKeyStayPressObserver(mockKeyStayPressObserver);

        // Simuler une séquence complète pour chaque colonne
        for (int col = 0; col < 4; col++) {
            inputManager.notifyKeyPressed(col);
            inputManager.notifyKeyStayPress(col);
        }

        verify(mockKeyPressObserver, times(4)).onKeyPressed(anyInt());
        verify(mockKeyStayPressObserver, times(4)).onKeyStayPress(anyInt());
    }

    @Test
    public void testKeyStateObserverWithSpecificPatterns() {
        inputManager.addObserver(mockKeyStateObserver);

        String[] patterns = {"D", "F", "J", "K", "DF", "JK", "DFK", "DFJK"};

        for (String pattern : patterns) {
            inputManager.notifyObservers(pattern);
        }

        verify(mockKeyStateObserver, times(patterns.length)).onKeyStateChanged(anyString());
    }

    @Test
    public void testDifferentObserversIndependence() {
        KeyStateObserver stateObs = mock(KeyStateObserver.class);
        KeyPressObserver pressObs = mock(KeyPressObserver.class);
        KeyStayPressObserver stayObs = mock(KeyStayPressObserver.class);

        inputManager.addObserver(stateObs);
        inputManager.addKeyPressObserver(pressObs);
        inputManager.addKeyStayPressObserver(stayObs);

        // Notifier seulement les key press
        inputManager.notifyKeyPressed(0);

        verify(pressObs).onKeyPressed(0);
        verify(stateObs, never()).onKeyStateChanged(anyString());
        verify(stayObs, never()).onKeyStayPress(anyInt());
    }

    @Test
    public void testControlKeysModification() {
        // Tester la possibilité de modifier les touches de contrôle
        int[] customKeys = {Input.Keys.A, Input.Keys.S, Input.Keys.L, Input.Keys.SEMICOLON};
        inputManager.controlKeys = customKeys;

        assertArrayEquals(customKeys, inputManager.controlKeys);
    }
}
