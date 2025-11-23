package com.neozik.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.InputMultiplexer;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.neozik.Main;
import com.neozik.music.Song;
import com.neozik.music.SongLoader;

public class SongMenuScreen extends ScreenAdapter {

    private final Main game;
    private Stage stage;
    private Table listTable;
    private ScrollPane scroll;

    private int selectedIndex = 0;
    private SpriteBatch bgBatch;
    private Texture currentBackground;
    private ScreenViewport bgViewport;

    private InputMultiplexer multiplexer;

    private final String[] songs = {
        "overcomplexification",
        "Block B - HER",
        "MakenCat - DanceCap - 2",
        "DEV test",
        "t+pazolite - T+ VS SHARK",
        "Creepy Nuts - Otonoke (TV Size)",
        "Raphlesia - PSYCHO-BOMB",
        "Hommarju - Sahara",
        "YUNG KAGE - OLIVIA",
        "Kenshi Yonezu - KICK BACK",
        "M2U - Marigold",
        "Dreamcatcher - Eclipse",
        "Seiryu - AO-INFINITY",
        "Hatsune Miku - world is mine",
        "Daniel Bedingfield - Gotta Get Thru This"
    };

    public SongMenuScreen(Main game) {
        this.game = game;
    }



    @Override
    public void show() {

        bgBatch = new SpriteBatch();
        bgViewport = new ScreenViewport();  // viewport pour le background
        stage = new Stage(new ScreenViewport()); // viewport pour l’UI (normal)

        initSongListUI();
        updateSelection();

        game.audio.stopTheme();

        multiplexer = new InputMultiplexer();
        multiplexer.addProcessor(stage);
        multiplexer.addProcessor(new InputAdapter() {

            @Override
            public boolean scrolled(float amountX, float amountY) {
                if (amountY > 0) moveSelection(1);
                else if (amountY < 0) moveSelection(-1);
                return true;
            }

            @Override
            public boolean keyDown(int keycode) {
                if (keycode == Input.Keys.DOWN) moveSelection(1);
                if (keycode == Input.Keys.UP) moveSelection(-1);
                if (keycode == Input.Keys.ENTER) launchSelected();
                return true;
            }
        });

        Gdx.input.setInputProcessor(multiplexer);
    }



    private void initSongListUI() {

        listTable = new Table();
        listTable.top().right().padTop(20);

        for (String folder : songs) {

            Song song = SongLoader.loadSong(folder);
            MapCard card = new MapCard(song);

            final int index = listTable.getChildren().size;

            // 🔥 Ajout du click listener
            card.addListener(new ClickListener() {

                @Override
                public void clicked(InputEvent event, float x, float y) {

                    if (selectedIndex == index) {
                        // deuxième clic sur la même carte → jouer
                        launchSelected();
                    } else {
                        // sélection simple
                        selectedIndex = index;
                        updateSelection();
                        scrollToSelected();
                    }
                }
            });

            listTable.add(card)
                .width(480)
                .height(110)
                .right()
                .padBottom(10)
                .row();
        }

        scroll = new ScrollPane(listTable);
        scroll.setFadeScrollBars(false);
        scroll.setSmoothScrolling(true);
        scroll.setScrollingDisabled(true, false);

        Table root = new Table();
        root.setFillParent(true);
        root.add(scroll).expand().fill();

        stage.addActor(root);
    }


    private void initInput() {
        Gdx.input.setInputProcessor(new InputMultiplexer(stage, new InputAdapter() {


            @Override
            public boolean scrolled(float amountX, float amountY) {
                if (amountY > 0) moveSelection(1);
                else if (amountY < 0) moveSelection(-1);
                return true;
            }


            @Override
            public boolean keyDown(int keycode) {
                if (keycode == Input.Keys.DOWN) moveSelection(1);
                if (keycode == Input.Keys.UP) moveSelection(-1);
                if (keycode == Input.Keys.ENTER) launchSelected();
                return false;
            }
        }));
    }

    private void moveSelection(int dir) {
        int size = listTable.getChildren().size;

        selectedIndex += dir;
        if (selectedIndex < 0) selectedIndex = 0;
        if (selectedIndex >= size) selectedIndex = size - 1;

        updateSelection();
        scrollToSelected();
    }

    private void updateSelection() {
        int i = 0;
        for (Actor actor : listTable.getChildren()) {
            MapCard card = (MapCard) actor;

            if (i == selectedIndex) {
                card.setColor(1f, 1f, 1f, 1f);
                card.setScale(1.05f);
                updateBackground(card.song);
            } else {
                card.setColor(1f, 1f, 1f, 0.55f);
                card.setScale(1f);
            }
            i++;
        }
    }

    private void scrollToSelected() {
        Actor target = listTable.getChildren().get(selectedIndex);
        scroll.scrollTo(0, target.getY(), 0, target.getHeight(), true, true);
    }

    private void updateBackground(Song song) {
        if (currentBackground != null) currentBackground.dispose();
        currentBackground = new Texture("maps/" + song.folder + "/bg.jpg");
    }

    private void launchSelected() {
        MapCard card = (MapCard) listTable.getChildren().get(selectedIndex);
        game.setScreen(new GameplayScreen(game, card.song));
    }

    @Override
    public void render(float delta) {

        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        if (currentBackground != null) {

            bgViewport.apply();
            bgBatch.setProjectionMatrix(bgViewport.getCamera().combined);

            float sw = bgViewport.getWorldWidth();
            float sh = bgViewport.getWorldHeight();

            bgBatch.begin();
            bgBatch.setColor(1, 1, 1, 0.90f);
            drawBackgroundCover(bgBatch, currentBackground, sw, sh);
            bgBatch.setColor(1, 1, 1, 1);
            bgBatch.end();
        }

        stage.act(delta);
        stage.draw();
    }

    @Override
    public void dispose() {
        stage.dispose();
        if (bgBatch != null) bgBatch.dispose();
        if (currentBackground != null) currentBackground.dispose();
    }

    @Override
    public void hide() {
        Gdx.input.setInputProcessor(null);
    }

    private void drawBackgroundCover(SpriteBatch batch, Texture bg, float screenW, float screenH) {
        float imgW = bg.getWidth();
        float imgH = bg.getHeight();

        float scaleX = screenW / imgW;
        float scaleY = screenH / imgH;
        float scale = Math.max(scaleX, scaleY);

        float drawW = imgW * scale;
        float drawH = imgH * scale;

        float drawX = (screenW - drawW) / 2f;
        float drawY = (screenH - drawH) / 2f;

        batch.draw(bg, drawX, drawY, drawW, drawH);
    }

    @Override
    public void resize(int width, int height) {
        bgViewport.update(width, height, true);
        stage.getViewport().update(width, height, true);
    }
}

