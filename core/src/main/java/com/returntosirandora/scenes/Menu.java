package com.returntosirandora.scenes;

import java.util.HashMap;
import java.util.Map;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.ui.Button.ButtonStyle;
import com.badlogic.gdx.scenes.scene2d.ui.Label.LabelStyle;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane.ScrollPaneStyle;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton.TextButtonStyle;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;

import com.returntosirandora.subscenes.BaseSubScene;
import com.returntosirandora.subscenes.Brawlers;
import com.returntosirandora.subscenes.CurrentBrawler;
import com.returntosirandora.subscenes.Lobby;
import com.returntosirandora.subscenes.Profile;
import com.returntosirandora.subscenes.Settings;
import com.returntosirandora.ui.DrawableManager;
import com.returntosirandora.ui.TrueTypeFont;
import com.returntosirandora.utils.UAssets;
import com.returntosirandora.utils.UPath;
import com.returntosirandora.game.RTSOptions;

public class Menu extends BaseScene {

    private final HashMap<String, BaseSubScene> subScenes = new HashMap<>();
    private final HashMap<String, String> subSceneData = new HashMap<>();
    private BaseSubScene currentSubScene = null;
    private String currentName = "main";
    private String stateMainScene = "main";

    public Music MUSIC_MENU;
    public DrawableManager drawables;

    public TextureAtlas classification;
    public TextureAtlas portraitAtlas;

    public BitmapFont font16;
    public BitmapFont font18;
    public BitmapFont font32;
    public BitmapFont font48;
    public BitmapFont font64;

    public ButtonStyle smallButtonStyle;
    public ButtonStyle buttonStyle;
    public TextButtonStyle textButtonStyle;

    public LabelStyle labelStyle16;
    public LabelStyle labelStyle18;
    public LabelStyle labelStyle32;
    public LabelStyle labelStyle48;
    public LabelStyle labelStyle64;

    public ScrollPaneStyle scrollPaneStyle;

    @Override
    public void create(String sceneName) {
        drawables = new DrawableManager();

        TextureAtlas ui = UAssets.get(UPath.images("ui/ui.atlas"), TextureAtlas.class);

        font16 = TrueTypeFont.getFont(16, Color.WHITE, Color.BLACK);
        font18 = TrueTypeFont.getFont(18, Color.WHITE, Color.BLACK);
        font32 = TrueTypeFont.getFont(32, Color.WHITE, Color.BLACK);
        font48 = TrueTypeFont.getFont(48, Color.WHITE, Color.BLACK);
        font64 = TrueTypeFont.getFont(64, Color.WHITE, Color.BLACK);

        labelStyle16 = new LabelStyle();
        labelStyle18 = new LabelStyle();
        labelStyle32 = new LabelStyle();
        labelStyle48 = new LabelStyle();
        labelStyle64 = new LabelStyle();

        labelStyle16.font = font16;
        labelStyle18.font = font18;
        labelStyle32.font = font32;
        labelStyle48.font = font48;
        labelStyle64.font = font64;

        scrollPaneStyle = new ScrollPaneStyle();
        scrollPaneStyle.vScroll = new TextureRegionDrawable(ui.findRegion("vScroll"));
        scrollPaneStyle.vScrollKnob = new TextureRegionDrawable(ui.findRegion("uiSmallButton"));

        smallButtonStyle = new ButtonStyle();
        smallButtonStyle.up = new TextureRegionDrawable(ui.findRegion("uiSmallButton"));
        smallButtonStyle.over = new TextureRegionDrawable(ui.findRegion("uiSmallButtonOver"));
        smallButtonStyle.down = new TextureRegionDrawable(ui.findRegion("uiSmallButtonDown"));

        buttonStyle = new ButtonStyle();
        buttonStyle.up = new TextureRegionDrawable(ui.findRegion("uiButton"));
        buttonStyle.over = new TextureRegionDrawable(ui.findRegion("uiButtonOver"));
        buttonStyle.down = new TextureRegionDrawable(ui.findRegion("uiButtonDown"));

        textButtonStyle = new TextButtonStyle();
        textButtonStyle.font = font64;
        textButtonStyle.up = new TextureRegionDrawable(ui.findRegion("uiButton"));
        textButtonStyle.over = new TextureRegionDrawable(ui.findRegion("uiButtonOver"));
        textButtonStyle.down = new TextureRegionDrawable(ui.findRegion("uiButtonDown"));

        classification = UAssets.get(UPath.images("atlas/classification/classification.atlas"), TextureAtlas.class);
        portraitAtlas = UAssets.get(UPath.images("atlas/portrait/characters-portrait.atlas"), TextureAtlas.class);

        // Sub scenes
        subScenes.put("main", new Lobby().initSubScene(this));
        subScenes.put("characters", new Brawlers().initSubScene(this));
        subScenes.put("current-chr", new CurrentBrawler().initSubScene(this));
        subScenes.put("profile", new Profile().initSubScene(this));
        subScenes.put("settings", new Settings().initSubScene(this));

        for (BaseSubScene subScene : subScenes.values()) {
            subScene.create(mainStage);
            subScene.hide();
        }

        currentSubScene = subScenes.get("main");
        currentSubScene.show(Map.of());

        MUSIC_MENU = Gdx.audio.newMusic(UPath.music("menu.ogg"));
        MUSIC_MENU.setVolume(RTSOptions.instance.musicVolume);
        MUSIC_MENU.setLooping(true);
        MUSIC_MENU.play();

    }

    public void redirect(String name) {
        currentName = name;
        subSceneData.clear();
    }

    public void redirect(String name, Map<String, String> dictInformation) {
        currentName = name;
        subSceneData.clear();
        subSceneData.putAll(dictInformation);
    }

    @Override
    public void update(float deltaTime) {
        String stateScene = currentName;

        if (!currentName.equals(stateMainScene)) {

            currentSubScene.hide();

            currentSubScene = subScenes.get(stateScene);

            currentSubScene.show(subSceneData);

            stateMainScene = stateScene;

        }

        super.update(deltaTime);
    }

    @Override
    public void render(float deltaTime) {
        super.render(deltaTime);

    }

    @Override
    public void dispose() {
        for (BaseSubScene subScene : subScenes.values()) {
            subScene.dispose();
        }

        super.dispose();
        drawables.dispose();
        MUSIC_MENU.dispose();

    }
}
