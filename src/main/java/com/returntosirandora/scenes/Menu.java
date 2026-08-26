package com.returntosirandora.scenes;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.returntosirandora.subscenes.BaseSubScene;
import com.returntosirandora.subscenes.Brawlers;
import com.returntosirandora.subscenes.CurrentBrawler;
import com.returntosirandora.subscenes.Main;
import com.returntosirandora.subscenes.Profile;
import com.returntosirandora.subscenes.Settings;
import com.returntosirandora.utils.AppFunc;
import com.returntosirandora.utils.UPath;

public class Menu extends BaseScene {

    private final HashMap<String, Supplier<BaseSubScene>> subSceneDict = new HashMap<>();
    private final HashMap<String, String> subSceneData = new HashMap<>();
    private BaseSubScene currentSubScene = null;
    private String currentName = "main";
    private String stateMainScene = "main";

    public Music MUSIC_MENU;

    @Override
    public void create(String sceneName) {

        // Sub scenes
        subSceneDict.put("main", () -> new Main().initSubScene(this));
        subSceneDict.put("characters", () -> new Brawlers().initSubScene(this));
        subSceneDict.put("current-chr", () -> new CurrentBrawler().initSubScene(this));
        subSceneDict.put("profile", () -> new Profile().initSubScene(this));
        subSceneDict.put("settings", () -> new Settings().initSubScene(this));

        currentSubScene = subSceneDict.get(currentName).get();
        currentSubScene.create(mainStage);

        MUSIC_MENU = Gdx.audio.newMusic(UPath.music("menu.ogg"));
        MUSIC_MENU.setVolume(settings.get("music.volume", Float.class));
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

    public Map<String, String> getSubSceneData() {
        return subSceneData;
    }

    @Override
    public void update(float deltaTime) {
        String stateScene = currentName;

        if (!currentName.equals(stateMainScene)) {
            currentSubScene.dispose();

            currentSubScene = subSceneDict.get(stateScene).get();
            currentSubScene.create(mainStage);
            stateMainScene = stateScene;

        }

        AppFunc.debugStage(mainStage);

        super.update(deltaTime);
    }

    @Override
    public void resize(int width, int height) {
        super.resize(width, height);
    }

    @Override
    public void render() {
        super.render();

    }

    @Override
    public void end() {
        super.end();
        MUSIC_MENU.dispose();
    }
}
