//package com.neozik;
//
//import com.badlogic.gdx.Gdx;
//import com.badlogic.gdx.Input;
//import com.badlogic.gdx.graphics.Color;
//import com.badlogic.gdx.graphics.Texture;
//import com.badlogic.gdx.graphics.g2d.BitmapFont;
//import com.badlogic.gdx.graphics.g2d.GlyphLayout;
//import com.badlogic.gdx.graphics.g2d.SpriteBatch;
//import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
//import com.badlogic.gdx.math.Interpolation;
//import com.badlogic.gdx.math.Rectangle;
//import com.badlogic.gdx.math.Vector3;
//import com.badlogic.gdx.utils.ScreenUtils;
//import com.badlogic.gdx.utils.viewport.ScreenViewport;
//
//public class Menu {
//    private final SpriteBatch batch;
//    private final BitmapFont titleFont;
//    private final BitmapFont buttonFont;
//    private final Texture background;
//    private final ShapeRenderer shapeRenderer;
//    private boolean startGame;
//    private final ScreenViewport viewport;
//    private final GlyphLayout layout;
//
//    // Boutons
//    private Rectangle startButton;
//    private Rectangle optionsButton;
//    private Rectangle quitButton;
//
//    // Animation
//    private float animationTime;
//    private float titleScale;
//    private Rectangle hoveredButton;
//
//    // Couleurs
//    private final Color buttonColor = new Color(0.2f, 0.3f, 0.5f, 0.8f);
//    private final Color buttonHoverColor = new Color(0.3f, 0.5f, 0.7f, 0.9f);
//    private final Color buttonBorderColor = new Color(0.8f, 0.9f, 1f, 1f);
//
//    public Menu() {
//        batch = new SpriteBatch();
//        shapeRenderer = new ShapeRenderer();
//
//        // Polices avec tailles différentes
//        titleFont = new BitmapFont();
//        titleFont.getData().setScale(4);
//        titleFont.setColor(Color.WHITE);
//
//        buttonFont = new BitmapFont();
//        buttonFont.getData().setScale(2.5f);
//        buttonFont.setColor(Color.WHITE);
//
//        background = new Texture("bgPic.jpg");
//        startGame = false;
//        viewport = new ScreenViewport();
//        layout = new GlyphLayout();
//
//        animationTime = 0;
//        titleScale = 1f;
//        hoveredButton = null;
//
//        initializeButtons();
//    }
//
//    private void initializeButtons() {
//        int buttonWidth = 350;
//        int buttonHeight = 80;
//        int spacing = 30;
//
//        // Calcul de la position horizontale (centrage)
//        // On soustrait la moitié de la largeur du bouton à la moitié de la largeur de l'écran
//        int centerX = Gdx.graphics.getWidth() / 2 - buttonWidth / 2;
//        // Position verticale du premier bouton (le plus haut)
//        // Ici, on part du centre de l'écran et on le décale légèrement vers le haut
//        int startY = Gdx.graphics.getHeight() / 2 + 50;
//
//        // Création du rectangle du bouton "Jouer" (startButton)
//        startButton = new Rectangle(centerX, startY, buttonWidth, buttonHeight);
//        // Création du rectangle du bouton "Options"
//        // Placé juste en dessous du bouton "Jouer" avec un espacement défini
//        optionsButton = new Rectangle(centerX, startY - buttonHeight - spacing, buttonWidth, buttonHeight);
//        // Création du rectangle du bouton "Quitter"
//        // Placé encore plus bas, en tenant compte du double espacement
//        quitButton = new Rectangle(centerX, startY - 2 * (buttonHeight + spacing), buttonWidth, buttonHeight);
//    }
//
//    public void render() {
//        animationTime += Gdx.graphics.getDeltaTime();
//
//        // Animation du titre (pulsation douce)
//        titleScale = 1f + 0.1f * (float)Math.sin(animationTime * 2);
//
//        ScreenUtils.clear(0.1f, 0.1f, 0.15f, 1f);
//
//        viewport.apply();
//        batch.setProjectionMatrix(viewport.getCamera().combined);
//
//        // Fond d'écran
//        batch.begin();
//        batch.setColor(1, 1, 1, 0.7f); // Légère transparence
//        batch.draw(background, 0, 0, viewport.getWorldWidth(), viewport.getWorldHeight());
//        batch.setColor(1, 1, 1, 1);
//        batch.end();
//
//        // Dessiner les boutons avec ShapeRenderer qui permet de dessiner des formes géométriques simples directement à l'écran
//        shapeRenderer.setProjectionMatrix(viewport.getCamera().combined);
//        Gdx.gl.glEnable(Gdx.gl.GL_BLEND);
//        Gdx.gl.glBlendFunc(Gdx.gl.GL_SRC_ALPHA, Gdx.gl.GL_ONE_MINUS_SRC_ALPHA);
//
//        drawButton(startButton, "COMMENCER");
//        drawButton(optionsButton, "OPTIONS");
//        drawButton(quitButton, "QUITTER");
//
//        Gdx.gl.glDisable(Gdx.gl.GL_BLEND);
//
//        // Titre du jeu avec animation
//        batch.begin();
//        titleFont.getData().setScale(4 * titleScale);
//        layout.setText(titleFont, "NEOZIK");
//        float titleX = (Gdx.graphics.getWidth() - layout.width) / 2;
//        float titleY = Gdx.graphics.getHeight() - 120;
//
//        // Ombre du titre
//        titleFont.setColor(0, 0, 0, 0.5f);
//        titleFont.draw(batch, "NEOZIK", titleX + 3, titleY - 3);
//
//        // Titre principal
//        titleFont.setColor(Color.WHITE);
//        titleFont.draw(batch, "NEOZIK", titleX, titleY);
//
//        batch.end();
//
//        handleInput();
//    }
//
//    private void drawButton(Rectangle button, String text) {
//        boolean isHovered = (hoveredButton == button);
//
//        // Animation de scale au survol
//        float scale = isHovered ? 1.05f : 1f;
//        float offsetX = button.width * (1 - scale) / 2;
//        float offsetY = button.height * (1 - scale) / 2;
//
//        // Fond du bouton
//        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
//        shapeRenderer.setColor(isHovered ? buttonHoverColor : buttonColor);
//        shapeRenderer.rect(
//            button.x + offsetX,
//            button.y + offsetY,
//            button.width * scale,
//            button.height * scale
//        );
//        shapeRenderer.end();
//
//        // Bordure du bouton
//        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
//        shapeRenderer.setColor(buttonBorderColor);
//        Gdx.gl.glLineWidth(3);
//        shapeRenderer.rect(
//            button.x + offsetX,
//            button.y + offsetY,
//            button.width * scale,
//            button.height * scale
//        );
//        shapeRenderer.end();
//
//        // Texte du bouton
//        batch.begin();
//        layout.setText(buttonFont, text);
//        float textX = button.x + (button.width - layout.width) / 2;
//        float textY = button.y + (button.height + layout.height) / 2;
//
//        // Ombre du texte
//        buttonFont.setColor(0, 0, 0, 0.5f);
//        buttonFont.draw(batch, text, textX + 2, textY - 2);
//
//        // Texte principal
//        buttonFont.setColor(isHovered ? Color.YELLOW : Color.WHITE);
//        buttonFont.draw(batch, text, textX, textY);
//        batch.end();
//    }
//
//    private void handleInput() {
//        // Gestion de la souris
//        Vector3 mousePos = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
//        viewport.unproject(mousePos);
//
//        // Détection du survol
//        hoveredButton = null;
//        if (startButton.contains(mousePos.x, mousePos.y)) {
//            hoveredButton = startButton;
//        } else if (optionsButton.contains(mousePos.x, mousePos.y)) {
//            hoveredButton = optionsButton;
//        } else if (quitButton.contains(mousePos.x, mousePos.y)) {
//            hoveredButton = quitButton;
//        }
//
//        // Gestion des clics
//        if (Gdx.input.justTouched()) {
//            if (startButton.contains(mousePos.x, mousePos.y)) {
//                startGame = true;
//            } else if (optionsButton.contains(mousePos.x, mousePos.y)) {
//                // Ouvrir le menu des options (à implémenter)
//                System.out.println("Options sélectionnées");
//            } else if (quitButton.contains(mousePos.x, mousePos.y)) {
//                Gdx.app.exit();
//            }
//        }
//
//        // Raccourcis clavier
//        if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER) ||
//            Gdx.input.isKeyJustPressed(Input.Keys.SPACE)) {
//            startGame = true;
//        }
//
//        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
//            Gdx.app.exit();
//        }
//    }
//
//    public void resize(int width, int height) {
//        viewport.update(width, height, true);
//        initializeButtons(); // Repositionner les boutons
//    }
//
//    public boolean isStartGame() {
//        return startGame;
//    }
//
//    public void dispose() {
//        batch.dispose();
//        titleFont.dispose();
//        buttonFont.dispose();
//        background.dispose();
//        shapeRenderer.dispose();
//    }
//}
