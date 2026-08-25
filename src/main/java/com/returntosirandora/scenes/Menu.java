package com.returntosirandora.scenes;

import java.util.HashMap;
import java.util.function.Supplier;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.returntosirandora.subscenes.BaseSubScene;
import com.returntosirandora.subscenes.Brawlers;
import com.returntosirandora.subscenes.CurrentBrawler;
import com.returntosirandora.subscenes.Main;
import com.returntosirandora.subscenes.Profile;
import com.returntosirandora.subscenes.Settings;
import com.returntosirandora.utils.UPath;

public class Menu extends BaseScene {

    HashMap<String, Supplier<BaseSubScene>> subSceneDict = new HashMap<>();
    BaseSubScene currentSubScene = null;
    String currentName = "main";
    String stateMainScene = "main";

    Music MUSIC_MENU;

    @Override
    public void create(String sceneName) {

        // Sub scenes
        subSceneDict.put("main", () -> new Main().initSubScene(game, this::redirect));
        subSceneDict.put("brawlers", () -> new Brawlers().initSubScene(game, this::redirect));
        subSceneDict.put("current", () -> new CurrentBrawler().initSubScene(game, this::redirect));
        subSceneDict.put("profile", () -> new Profile().initSubScene(game, this::redirect));
        subSceneDict.put("settings", () -> new Settings().initSubScene(game, this::redirect));

        currentSubScene = subSceneDict.get(currentName).get();
        currentSubScene.create(mainStage);

        MUSIC_MENU = Gdx.audio.newMusic(UPath.music("menu.ogg"));
        MUSIC_MENU.setVolume(settings.get("music.volume", Float.class));
        MUSIC_MENU.setLooping(true);
        // MUSIC_MENU.play();

    }

    public void redirect(String name) {
        currentName = name;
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
