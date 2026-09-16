package com.bestdaemon.returntosirandora.scenes;

import java.util.HashMap;
import java.util.Map;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.ui.Button.ButtonStyle;
import com.badlogic.gdx.scenes.scene2d.ui.Label.LabelStyle;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton.TextButtonStyle;

import com.bestdaemon.returntosirandora.subscenes.BaseSubScene;
import com.bestdaemon.returntosirandora.subscenes.CharacterList;
import com.bestdaemon.returntosirandora.subscenes.CurrentCharacter;
import com.bestdaemon.returntosirandora.subscenes.Lobby;
import com.bestdaemon.returntosirandora.subscenes.Settings;
import com.bestdaemon.returntosirandora.ui.DrawableManager;
import com.bestdaemon.returntosirandora.ui.TrueTypeFont;
import com.bestdaemon.returntosirandora.ui.UIThemes;
import com.bestdaemon.utils.UAssets;
import com.bestdaemon.returntosirandora.content.ContentPaths;
import com.bestdaemon.returntosirandora.game.RTSOptions;


public class Menu extends BaseScene {

    private final HashMap<String, BaseSubScene> subScenes = new HashMap<>();
    private final HashMap<String, String> subSceneData = new HashMap<>();
    private BaseSubScene currentSubScene = null;
    private String currentName = "lobby";
    private String stateMainScene = "lobby";

    public Music MUSIC_MENU;
    public DrawableManager drawables;

    public TextureAtlas classification;
    public TextureAtlas portraitAtlas;

    public BitmapFont font16;
    public BitmapFont font18;
    public BitmapFont font32;
    public BitmapFont font48;
    public BitmapFont font64;

    public ButtonStyle buttonStyle;
    public TextButtonStyle textButtonStyle;

    public LabelStyle labelStyle16;
    public LabelStyle labelStyle18;
    public LabelStyle labelStyle32;
    public LabelStyle labelStyle48;
    public LabelStyle labelStyle64;


    @Override
    public void create(String sceneName) {
        super.create(sceneName);
        
        drawables = new DrawableManager();

        classification = UAssets.get(ContentPaths.CLASSIFICATION_ATLAS, TextureAtlas.class);
        portraitAtlas = UAssets.get(ContentPaths.CHARACTER_PORTRAIT_ATLAS, TextureAtlas.class);

        TextureAtlas ui = UAssets.get(ContentPaths.UI_ATLAS, TextureAtlas.class);
        UIThemes themes = new UIThemes(ui);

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


        buttonStyle = new ButtonStyle();
        buttonStyle.up = themes.DEFAULT_BUTTON;
        buttonStyle.over = themes.DEFAULT_BUTTON_OVER;
        buttonStyle.down = themes.DEFAULT_BUTTON_DOWN;

        textButtonStyle = new TextButtonStyle();
        textButtonStyle.font = font64;
        textButtonStyle.up = themes.DEFAULT_BUTTON;
        textButtonStyle.over = themes.DEFAULT_BUTTON_OVER;
        textButtonStyle.down = themes.DEFAULT_BUTTON_DOWN;

        

       

        // Sub scenes
        subScenes.put("lobby", new Lobby().initSubScene(this));
        subScenes.put("characters", new CharacterList().initSubScene(this));
        subScenes.put("current-chr", new CurrentCharacter().initSubScene(this));
        
        subScenes.put("settings", new Settings().initSubScene(this));

        for (BaseSubScene subScene : subScenes.values()) {
            subScene.create(mainStage);
            subScene.hide();
        }

        currentSubScene = subScenes.get("main");
        currentSubScene.show(Map.of());

        MUSIC_MENU = Gdx.audio.newMusic(ContentPaths.MENU_THEME);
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
