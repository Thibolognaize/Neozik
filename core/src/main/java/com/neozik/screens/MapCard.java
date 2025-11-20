package com.neozik.screens;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.Scaling;
import com.neozik.music.Song;

public class MapCard extends Table {

    public final Song song;

    private static Texture backgroundTex = null;

    public MapCard(Song song) {
        this.song = song;

        // Background noir semi-transparent 1x1
        if (backgroundTex == null) {
            Pixmap p = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
            p.setColor(0, 0, 0, 0.15f);
            p.fill();
            backgroundTex = new Texture(p);

            p.dispose();
        }

        setBackground(new TextureRegionDrawable(backgroundTex));



        // ALIGNEMENT GLOBAL À GAUCHE
        this.left();

        pad(10);

        // Miniature
        Texture bg = new Texture("maps/" + song.folder + "/bg.jpg");
        Image image = new Image(bg);
        image.setScaling(Scaling.fit);
        image.setAlign(Align.left);

        // Texte
        Label.LabelStyle style = new Label.LabelStyle(new BitmapFont(), Color.WHITE);
        Label title = new Label(song.title, style);

        Table text = new Table();
        text.left().top();
        text.add(title).left();

        // Mise en page
        add(image)
            .size(140, 80)
            .left()
            .padRight(20);

        add(text)
            .left()
            .expandX()
            .fillX();
    }
}
