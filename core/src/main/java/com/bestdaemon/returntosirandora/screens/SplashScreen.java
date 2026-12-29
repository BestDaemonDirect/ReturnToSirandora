package com.bestdaemon.returntosirandora.screens;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ExtendViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

import com.bestdaemon.returntosirandora.GameAssets;
import com.bestdaemon.returntosirandora.graphics.ScreenFade;
import com.bestdaemon.returntosirandora.ui.styles.StyleSizes;
import com.bestdaemon.returntosirandora.ui.utils.FontManager;
import com.bestdaemon.utils.Path;

public class SplashScreen extends BaseScreen {
    private static final float MIN_DURATION = 8f;
    private static final float FADE_DURATION = 1f;

    private static final float LOGO_WIDTH = 448f;
    private static final float LOGO_HEIGHT = 256f;
    private static final float FLOAT_AMPLITUDE = 4f;
    private static final float FLOAT_SPEED = 1.4f;

    private static final float BAR_WIDTH = 300f;
    private static final float BAR_HEIGHT = 12f;
    private static final float BAR_Y = 60f;
    private static final float TEXT_GAP = 8f;

    private final Viewport viewport = new ExtendViewport(StyleSizes.DESK_W, StyleSizes.DESK_H);
    private final SpriteBatch batch = new SpriteBatch();
    private final ScreenFade fade = new ScreenFade();
    private final GlyphLayout percentLayout = new GlyphLayout();
    private final Texture logo;
    private final BitmapFont font;

    private float elapsedTime;
    private float progress;
    private boolean transitionStarted;

    public SplashScreen(ScreenManager screenManager) {
        super(screenManager);
        logo = GameAssets.getTexture("logo");

        font = FontManager.getFont(FontManager.SIZE16);
    }

    @Override
    public void show() {
        elapsedTime = 0f;
        progress = 0f;
        transitionStarted = false;

        registerSounds();
        registerMusic();

        fade.show(FADE_DURATION);
    }

    @Override
    public void hide() {
        fade.hide();
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);
    }

    @Override
    public void render(float deltaTime) {
        elapsedTime += deltaTime;
        updateLoading();

        ScreenUtils.clear(Color.BLACK);
        viewport.apply();
        batch.setProjectionMatrix(viewport.getCamera().combined);

        batch.begin();
        drawLogo();
        drawProgressBar();
        drawProgressText();
        batch.end();

        fade.render();
        fade.update(deltaTime);
    }

    @Override
    public void dispose() {
        batch.dispose();
        fade.dispose();
    }

    private void updateLoading() {
        if (transitionStarted) return;

        boolean finished = GameAssets.control();
        progress = GameAssets.progress();

        if (finished && elapsedTime >= MIN_DURATION) {
            transitionStarted = true;
            fade.fadeOut(FADE_DURATION, screenManager::showMenu);
        }
    }

    private void drawLogo() {
        float x = (viewport.getWorldWidth() - LOGO_WIDTH) / 2f;
        float y = (viewport.getWorldHeight() - LOGO_HEIGHT) / 2f
                + MathUtils.sin(elapsedTime * FLOAT_SPEED) * FLOAT_AMPLITUDE;

        batch.setColor(Color.WHITE);
        batch.draw(logo, x, y, LOGO_WIDTH, LOGO_HEIGHT);
    }

    private void drawProgressBar() {
        float x = (viewport.getWorldWidth() - BAR_WIDTH) / 2f;

        batch.setColor(Color.DARK_GRAY);
        batch.draw(GameAssets.DEFAULT, x, BAR_Y, BAR_WIDTH, BAR_HEIGHT);

        batch.setColor(Color.WHITE);
        batch.draw(GameAssets.DEFAULT, x, BAR_Y, BAR_WIDTH * progress, BAR_HEIGHT);
    }

    private void drawProgressText() {
        if (font == null) return;

        int percent = MathUtils.clamp((int) (progress * 100f), 0, 100);
        percentLayout.setText(font, percent + "%");

        float x = (viewport.getWorldWidth() - percentLayout.width) / 2f;
        float y = BAR_Y + BAR_HEIGHT + TEXT_GAP + percentLayout.height;

        font.draw(batch, percentLayout, x, y);
    }

    private void registerSounds() {
        GameAssets.registerSound("killers-wins", Path.sound("game/killers-wins.wav"));
        GameAssets.registerSound("survivors-wins", Path.sound("game/survivors-wins.wav"));
        GameAssets.registerSound("survival-killed", Path.sound("game/survival-killed.wav"));

        GameAssets.registerSound("select", Path.sound("select.ogg"));
        GameAssets.registerSound("hover", Path.sound("hover.ogg"));
    }

    private void registerMusic() {
        GameAssets.registerMusic("menu", Path.music("menu.ogg"));
        GameAssets.registerMusic("fallen-garden", Path.music("world/fallen-garden.ogg"));

        GameAssets.registerMusic("dreadmatrix:chase", Path.music("chase/dreadmatrix.ogg"));
        GameAssets.registerMusic("fred:chase", Path.music("chase/fred.ogg"));

        GameAssets.registerMusic("default:lms", Path.music("lms/default.ogg"));
    }
}