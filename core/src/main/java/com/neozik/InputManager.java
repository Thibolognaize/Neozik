package com.neozik;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Input;


 abstract class InputManager implements ApplicationListener {
    protected int[] controlKeys = {Input.Keys.D, Input.Keys.F, Input.Keys.J, Input.Keys.K};

    //TODO: Récupérer le code de la key pour renvoyer la bonne lettre (pour reception via screen)
    protected String captureInput() {
        String key = "";
        for (int keycode : controlKeys) {
            switch (keycode) {
                case Input.Keys.D: {
                    key = String.valueOf('D');
                    break;
                }
                case Input.Keys.F: {
                    key = String.valueOf('F');
                    break;
                }
                case Input.Keys.J: {
                    key = String.valueOf('J');
                    break;
                }
                case Input.Keys.K: {
                    key = String.valueOf('K');
                    break;
                }
            }
        }
        return key;
    }

}
