package com.bestdaemon.returntosirandora.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextField;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ExtendViewport;

import com.bestdaemon.returntosirandora.GameAssets;
import com.bestdaemon.returntosirandora.content.Characters;
import com.bestdaemon.returntosirandora.content.Usernames;
import com.bestdaemon.returntosirandora.content.Worlds;
import com.bestdaemon.returntosirandora.game.audio.AudioManager;
import com.bestdaemon.returntosirandora.game.audio.staff.Track;
import com.bestdaemon.returntosirandora.game.config.PlayerProfile;
import com.bestdaemon.returntosirandora.graphics.ScreenFade;
import com.bestdaemon.returntosirandora.ui.styles.StyleSizes;
import com.bestdaemon.returntosirandora.ui.utils.FontManager;

public class MenuScreen extends BaseScreen {
    private static final String TITLE = "Choose your character";
    private static final String EMPTY_NAME_ERROR = "Enter your name";
    private static final String LONG_NAME_ERROR = "Name must be %d characters or less";
    private static final String TAKEN_NAME_ERROR = "Name is taken, choose another";

    private static final String WORLDS_ERROR = "Worlds are not loaded";
    private static final String CHARACTERS_ERROR = "Characters are not loaded";
    private static final String ALL_CONTENT_ERROR = "All content are not loaded";

    private static final float PORTRAIT_SIZE = StyleSizes.PORTRAIT_SIZE * 1.25f;
    private static final float PORTRAIT_PAD = 32f;
    private static final float HOVER_SCALE = 1.1f;
    private static final float PRESS_SCALE = 0.95f;
    private static final float SCALE_SPEED = 12f;
    private static final float INPUT_WIDTH = 480f;
    private static final float INPUT_HEIGHT = 72f;
    private static final float SPACING = 32f;
    private static final float FADE_DURATION = 1f;
    private static final float MUSIC_FADE_IN_SPEED = 0.67f;
    private static final float MUSIC_FADE_OUT_SPEED = 1f / FADE_DURATION;

    private final Stage stage;
    private final Track musicMenu;
    private final TextField nameField;
    private final Label errorLabel;
    private final ScreenFade fade = new ScreenFade();

    private boolean leaving;

    public MenuScreen(ScreenManager screenManager) {
        super(screenManager);

        stage = new Stage(new ExtendViewport(StyleSizes.DESK_W, StyleSizes.DESK_H));
        musicMenu = new Track("menu");

        TextureAtlas uiAtlas = GameAssets.getAtlas("ui");
        nameField = createTextField();
        errorLabel = createLabel("", FontManager.SIZE32, Color.RED);

        Table root = new Table();
        root.setFillParent(true);
        stage.addActor(root);

        root.add(createLabel(TITLE, FontManager.SIZE64, Color.WHITE)).padBottom(SPACING);
        root.row();

        root.add(createPortraits(uiAtlas)).padBottom(SPACING);
        root.row();

        root.add(nameField).size(INPUT_WIDTH, INPUT_HEIGHT);
        root.row();

        root.add(errorLabel).padTop(SPACING);
    }

    @Override
    public void show() {
        leaving = false;
        errorLabel.setVisible(false);
        fade.show(FADE_DURATION);
        Gdx.input.setInputProcessor(stage);
    }

    @Override
    public void hide() {
        disableInput();
        fade.hide();
    }

    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }

    @Override
    public void render(float deltaTime) {
        updateMusic(deltaTime);

        ScreenUtils.clear(Color.BLACK);
        stage.getViewport().apply();
        stage.act(deltaTime);
        stage.draw();

        fade.render();
        fade.update(deltaTime);
    }

    @Override
    public void dispose() {
        stage.dispose();
        fade.dispose();
    }

    private void updateMusic(float deltaTime) {
        if (leaving) {
            musicMenu.fadeOut(deltaTime * MUSIC_FADE_OUT_SPEED, true);
        } else {
            musicMenu.play().fadeIn(deltaTime * MUSIC_FADE_IN_SPEED);
        }
    }

    private void startGame(String characterId) {
        if (leaving) return;

        String username = nameField.getText().trim();

        String error = getContentError();

        if (error == null) error = getNameError(username);


        if (error != null) {
            errorLabel.setText(error);
            errorLabel.setVisible(true);
            return;
        }

        float pitch;
        if (characterId.equals("lou")){
            pitch = MathUtils.random(1.0f, 1.2f);
        } else {
            pitch = MathUtils.random(0.75f, 0.85f);
        }

        AudioManager.instance.playSound(GameAssets.getSound("select"), pitch);

        PlayerProfile.instance.currentChrId = characterId;
        PlayerProfile.instance.username = username;
        PlayerProfile.instance.save();

        leaving = true;
        disableInput();
        fade.fadeOut(FADE_DURATION, screenManager::showGame);
    }

    private String getContentError() {
        boolean noWorlds = !Worlds.isLoaded();
        boolean noCharacters = !Characters.isLoaded();

        if (noWorlds && noCharacters) return ALL_CONTENT_ERROR;
        if (noWorlds) return WORLDS_ERROR;
        if (noCharacters) return CHARACTERS_ERROR;

        return null;
    }

    private String getNameError(String username) {
        if (username.isEmpty()) return EMPTY_NAME_ERROR;

        if (!Usernames.isNotBigger(username)) {
            return String.format(LONG_NAME_ERROR, (int) Usernames.limitLength());
        }

        if (Usernames.hasInUsernames(username)) return TAKEN_NAME_ERROR;

        return null;
    }

    private void disableInput() {
        stage.unfocusAll();
        Gdx.input.setOnscreenKeyboardVisible(false);
        Gdx.input.setInputProcessor(null);
    }

    private Label createLabel(String text, int size, Color color) {
        return new Label(text, new Label.LabelStyle(FontManager.getFont(size), color));
    }

    private Table createPortraits(TextureAtlas atlas) {
        Table portraits = new Table();

        addPortrait(portraits, atlas, "Lou", "lou");
        addPortrait(portraits, atlas, "Fred", "fred");
        addPortrait(portraits, atlas, "DreadMatrix", "dreadmatrix");

        return portraits;
    }

    private void addPortrait(Table table, TextureAtlas atlas, String name, String characterId) {
        Image portrait = createPortrait(atlas.findRegion(name + "Portrait"), () -> startGame(characterId));

        Table column = new Table();
        column.add(createLabel(name, FontManager.SIZE64, Color.WHITE)).padBottom(SPACING);
        column.row();
        column.add(portrait).size(PORTRAIT_SIZE);

        table.add(column).pad(PORTRAIT_PAD);
    }

    private Image createPortrait(TextureRegion region, Runnable action) {
        ClickListener listener = new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                action.run();
            }

            @Override
            public void enter(InputEvent event, float x, float y, int pointer, Actor fromActor) {
                super.enter(event, x, y, pointer, fromActor);

                if (pointer == -1 && fromActor != event.getListenerActor()) {
                    AudioManager.instance.playSound(GameAssets.getSound("hover"), MathUtils.random(0.9f, 1.1f));
                }
            }
        };

        Image portrait = new Image(region) {
            @Override
            public void act(float delta) {
                super.act(delta);

                float target = listener.isPressed() ? PRESS_SCALE
                        : listener.isOver() ? HOVER_SCALE
                        : 1f;

                setOrigin(Align.center);
                setScale(MathUtils.lerp(getScaleX(), target, Math.min(delta * SCALE_SPEED, 1f)));
            }
        };

        portrait.addListener(listener);
        return portrait;
    }

    private TextField createTextField() {
        TextureRegionDrawable white = new TextureRegionDrawable(new TextureRegion(GameAssets.DEFAULT));

        Drawable background = white.tint(new Color(0.16f, 0.18f, 0.25f, 1f));
        background.setLeftWidth(16);
        background.setRightWidth(16);

        Drawable cursor = white.tint(Color.WHITE);
        cursor.setMinWidth(3);

        Drawable selection = white.tint(new Color(0.2f, 0.4f, 0.8f, 0.8f));

        TextField.TextFieldStyle style = new TextField.TextFieldStyle(
                FontManager.getFont(FontManager.SIZE32), Color.WHITE, cursor, selection, background);

        TextField field = new TextField(PlayerProfile.instance.username, style);
        field.setAlignment(Align.center);
        field.setTextFieldListener((textField, character) -> errorLabel.setVisible(false));
        return field;
    }
}