package com.neozik;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.neozik.screens.MenuScreen;

public class Main extends Game {

    @Override
    public void create() {
        Gdx.graphics.setWindowedMode(1280, 720);
        setScreen(new MenuScreen(this)); // Démarre sur le menu
    }
}
