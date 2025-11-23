package com.neozik.screens;

import com.badlogic.gdx.*;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.*;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.*;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.neozik.Main;

/**
 * SettingsScreen is responsible for displaying and handling the game's settings menu.
 * Currently it provides a music volume slider and a button to return to the main menu.
 * <p>
 * This screen uses LibGDX's {@link Screen} interface and includes rendering of UI elements
 * such as buttons, slider track, slider knob, and dynamic hover animations.
 */
public class SettingsScreen implements Screen {

    private final Main game;
    private final Music music;
    private final SpriteBatch batch;
    private final BitmapFont titleFont;
    private final BitmapFont buttonFont;
    private final BitmapFont labelFont;
    private final Texture background;
    private final ShapeRenderer shapeRenderer;
    private final FitViewport viewport;
    private final GlyphLayout layout;

    // UI Elements
    private Rectangle backButton;
    private Rectangle sliderTrack;
    private Rectangle sliderKnob;
    private Rectangle hoveredButton;
    private float hoverAlpha = 0f;

    // Volume settings
    private float musicVolume = 0.5f; // Default volume 50%
    private boolean draggingSlider = false;

    /**
     * Creates a new SettingsScreen instance.
     *
     * @param game  the main game instance, used for switching screens
     * @param music the background music whose volume can be adjusted through this screen
     */
    public SettingsScreen(Main game, Music music) {
        this.game = game;
        this.music = music;
        batch = new SpriteBatch();
        shapeRenderer = new ShapeRenderer();

        titleFont = new BitmapFont();
        titleFont.getData().setScale(4);

        buttonFont = new BitmapFont();
        buttonFont.getData().setScale(2f);

        labelFont = new BitmapFont();
        labelFont.getData().setScale(1.5f);

        background = new Texture("Background.png");

        viewport = new FitViewport(1280, 720);
        layout = new GlyphLayout();

        // Charger le volume sauvegardé (si vous avez un système de préférences)
        if (music != null) {
            musicVolume = music.getVolume();
        }
    }

    /**
     * Called when the screen becomes the current screen of the game.
     * Initializes all UI elements such as the slider, title, and back button.
     */
    @Override
    public void show() {
        initializeUI();
    }
    /**
     * Initializes the UI layout based on the viewport's world dimensions.
     * This includes setting the slider track, slider knob, title position,
     * and the layout of the back button.
     */
    private void initializeUI() {
        float worldW = viewport.getWorldWidth();
        float worldH = viewport.getWorldHeight();

        // Title position
        float titleY = worldH - 120;

        // Slider settings
        float sliderWidth = 400;
        float sliderHeight = 10;
        float sliderX = worldW / 2f - sliderWidth / 2f;
        float sliderY = worldH / 2f + 50;

        sliderTrack = new Rectangle(sliderX, sliderY, sliderWidth, sliderHeight);

        // Knob initial position based on volume
        float knobSize = 30;
        float knobX = sliderX + (musicVolume * sliderWidth) - knobSize / 2f;
        sliderKnob = new Rectangle(knobX, sliderY - knobSize / 2f + sliderHeight / 2f, knobSize, knobSize);

        // Back button
        float buttonWidth = 280;
        float buttonHeight = 60;
        float backButtonX = worldW / 2f - buttonWidth / 2f;
        float backButtonY = 100;

        backButton = new Rectangle(backButtonX, backButtonY, buttonWidth, buttonHeight);
    }

    /**
     * Called when the window is resized. The viewport is updated and
     * UI elements are recalculated to maintain proper alignment.
     *
     * @param w the new width
     * @param h the new height
     */
    @Override
    public void resize(int w, int h) {
        viewport.update(w, h, true);
        initializeUI();
    }

    /**
     * Renders the settings screen every frame.
     * Draws the background, title text, volume text, slider, and buttons.
     * Also handles animations and user input.
     *
     * @param delta the time in seconds since the last frame
     */
    @Override
    public void render(float delta) {
        // Hover animation
        if (hoveredButton != null) {
            hoverAlpha = Math.min(1f, hoverAlpha + delta * 4f);
        } else {
            hoverAlpha = Math.max(0f, hoverAlpha - delta * 4f);
        }

        ScreenUtils.clear(0.05f, 0.05f, 0.08f, 1f);

        viewport.apply();
        batch.setProjectionMatrix(viewport.getCamera().combined);
        shapeRenderer.setProjectionMatrix(viewport.getCamera().combined);

        // Background
        batch.begin();
        batch.draw(background, 0, 0, viewport.getWorldWidth(), viewport.getWorldHeight());
        batch.setColor(Color.WHITE);
        batch.end();

        // Title
        batch.begin();
        layout.setText(titleFont, "SETTINGS");
        float titleX = (viewport.getWorldWidth() - layout.width) / 2f;
        float titleY = viewport.getWorldHeight() - 120;
        titleFont.draw(batch, "SETTINGS", titleX, titleY);
        batch.end();

        // Volume label
        batch.begin();
        String volumeText = "MUSIC VOLUME: " + (int)(musicVolume * 100) + "%";
        layout.setText(labelFont, volumeText);
        float labelX = (viewport.getWorldWidth() - layout.width) / 2f;
        float labelY = sliderTrack.y + 60;
        labelFont.draw(batch, volumeText, labelX, labelY);
        batch.end();

        // Slider
        drawSlider();

        // Back button
        drawModernButton(backButton, "BACK");

        // Handle input
        handleInput();
    }
    /**
     * Renders the volume slider, including:
     * - the slider track
     * - the filled progress bar
     * - the draggable knob with hover effects
     * This method also handles OpenGL blending for transparency.
     */
    private void drawSlider() {
        Gdx.gl.glEnable(GL20.GL_BLEND);
        Gdx.gl.glBlendFunc(GL20.GL_SRC_ALPHA, GL20.GL_ONE_MINUS_SRC_ALPHA);

        // Draw track
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(1f, 1f, 1f, 0.2f);
        shapeRenderer.rect(sliderTrack.x, sliderTrack.y, sliderTrack.width, sliderTrack.height);
        shapeRenderer.end();

        // Draw filled portion
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(0.3f, 0.8f, 1f, 0.6f);
        float filledWidth = musicVolume * sliderTrack.width;
        shapeRenderer.rect(sliderTrack.x, sliderTrack.y, filledWidth, sliderTrack.height);
        shapeRenderer.end();

        // Draw knob
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        boolean knobHovered = isMouseOverKnob();
        shapeRenderer.setColor(1f, 1f, 1f, knobHovered || draggingSlider ? 0.9f : 0.6f);
        shapeRenderer.circle(sliderKnob.x + sliderKnob.width / 2f,
            sliderKnob.y + sliderKnob.height / 2f,
            sliderKnob.width / 2f);
        shapeRenderer.end();

        // Draw knob border
        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
        shapeRenderer.setColor(1f, 1f, 1f, 1f);
        shapeRenderer.circle(sliderKnob.x + sliderKnob.width / 2f,
            sliderKnob.y + sliderKnob.height / 2f,
            sliderKnob.width / 2f);
        shapeRenderer.end();

        Gdx.gl.glDisable(GL20.GL_BLEND);
    }
    /**
     * Draws a modern-style button with hover animation.
     * Uses ShapeRenderer for borders and background, and SpriteBatch for text.
     *
     * @param button the button rectangle area
     * @param text   the label displayed inside the button
     */
    private void drawModernButton(Rectangle button, String text) {
        boolean hovered = hoveredButton == button;

        Gdx.gl.glEnable(GL20.GL_BLEND);
        Gdx.gl.glBlendFunc(GL20.GL_SRC_ALPHA, GL20.GL_ONE_MINUS_SRC_ALPHA);

        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(1f, 1f, 1f, hovered ? 0.15f * hoverAlpha : 0.05f);
        shapeRenderer.rect(button.x, button.y, button.width, button.height);
        shapeRenderer.end();

        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
        shapeRenderer.setColor(1f, 1f, 1f, hovered ? 0.8f : 0.3f);
        shapeRenderer.rect(button.x, button.y, button.width, button.height);
        shapeRenderer.end();

        Gdx.gl.glDisable(GL20.GL_BLEND);

        batch.begin();
        layout.setText(buttonFont, text);

        float textHeight = buttonFont.getCapHeight();
        float tx = button.x + (button.width - layout.width) / 2f;
        float ty = button.y + button.height / 2f + textHeight / 2f - buttonFont.getDescent();

        buttonFont.draw(batch, text, tx, ty);
        batch.end();
    }

    /**
     * Checks if the mouse cursor is currently hovering over the slider knob.
     *
     * @return true if the mouse is inside the knob's bounds, false otherwise
     */
    private boolean isMouseOverKnob() {
        Vector3 mouse = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
        viewport.unproject(mouse);
        return sliderKnob.contains(mouse.x, mouse.y);
    }
    /**
     * Handles all user input for the settings screen:
     * <ul>
     *     <li>Dragging the volume slider</li>
     *     <li>Updating the knob position and music volume</li>
     *     <li>Detecting button hover and clicks</li>
     *     <li>Going back to the menu</li>
     *     <li>Handling ESC key to return to the menu</li>
     * </ul>
     */
    private void handleInput() {
        Vector3 mouse = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
        viewport.unproject(mouse);

        // Handle slider dragging
        if (Gdx.input.isButtonPressed(Input.Buttons.LEFT)) {
            if (!draggingSlider && isMouseOverKnob()) {
                draggingSlider = true;
            }

            if (draggingSlider) {
                // Update volume based on mouse position
                float newVolume = (mouse.x - sliderTrack.x) / sliderTrack.width;
                musicVolume = MathUtils.clamp(newVolume, 0f, 1f);

                // Update knob position
                float knobX = sliderTrack.x + (musicVolume * sliderTrack.width) - sliderKnob.width / 2f;
                sliderKnob.x = knobX;

                // Apply volume to music
                if (music != null) {
                    music.setVolume(musicVolume);
                }
            }
        } else {
            draggingSlider = false;
        }

        // Handle button hover
        hoveredButton = null;
        if (backButton.contains(mouse.x, mouse.y)) {
            hoveredButton = backButton;
        }

        // Handle button clicks
        if (Gdx.input.justTouched() && !draggingSlider) {
            if (backButton.contains(mouse.x, mouse.y)) {
                game.setScreen(new MenuScreen(game, music));
            }
        }

        // ESC to go back
        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            game.setScreen(new MenuScreen(game, music));
        }
    }

    @Override
    public void hide() {}

    @Override
    public void pause() {}

    @Override
    public void resume() {}

    @Override
    public void dispose() {
        batch.dispose();
        shapeRenderer.dispose();
        titleFont.dispose();
        buttonFont.dispose();
        labelFont.dispose();
        background.dispose();
    }

    /**
     * Returns the current music volume.
     * Useful if you want to save user preferences externally.
     *
     * @return the current music volume between 0.0 and 1.0
     */
    public float getMusicVolume() {
        return musicVolume;
    }
}
