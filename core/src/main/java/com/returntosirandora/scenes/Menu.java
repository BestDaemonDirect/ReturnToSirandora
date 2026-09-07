package com.returntosirandora.scenes;

import java.util.HashMap;
import java.util.Map;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.returntosirandora.game.RTSOptions;
import com.returntosirandora.subscenes.BaseSubScene;
import com.returntosirandora.subscenes.Brawlers;
import com.returntosirandora.subscenes.CurrentBrawler;
import com.returntosirandora.subscenes.Lobby;
import com.returntosirandora.subscenes.Profile;
import com.returntosirandora.subscenes.Settings;
import com.returntosirandora.ui.DrawableManager;
import com.returntosirandora.utils.UAssets;
import com.returntosirandora.utils.UPath;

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

    @Override
    public void create(String sceneName) {
        drawables = new DrawableManager();

        classification = UAssets.getAtlas(UPath.images("atlas/classification/classification.atlas"));
        portraitAtlas = UAssets.getAtlas(UPath.images("atlas/portrait/characters-portrait.atlas"));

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
    public void resize(int width, int height) {
        super.resize(width, height);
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
