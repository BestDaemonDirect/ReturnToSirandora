package com.bestdaemon.returntosirandora.game;

import java.util.function.Supplier;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.utils.ObjectMap;
import com.bestdaemon.returntosirandora.Bootloader;

import com.bestdaemon.returntosirandora.scenes.Menu;
import com.bestdaemon.returntosirandora.scenes.GamePlay;
import com.bestdaemon.returntosirandora.scenes.LoadGame;
import com.bestdaemon.returntosirandora.scenes.LoadMenu;
import com.bestdaemon.returntosirandora.scenes.SceneInterface;

public class RTSRouter {

    // Scene
    private final ObjectMap<String, Supplier<SceneInterface>> sceneDict = new ObjectMap<>();
    private SceneInterface currentScene;

    // Scenes
    public final String MATCH = "match";
    public final String MENU = "menu";
    public final String LOAD_GAME = "load-game";
    public final String LOAD_MENU = "load-menu";


    // Caches
    private String currentName;
    private String lastName;


    public RTSRouter() {

        Bootloader.init();

        sceneDict.put(MENU, () -> new Menu().initScene());
        sceneDict.put(MATCH, () -> new GamePlay().initScene());
        sceneDict.put(LOAD_GAME, () -> new LoadGame().initScene());
        sceneDict.put(LOAD_MENU, () -> new LoadMenu().initScene());

    }

    public void afterInit() {

        currentName = Bootloader.IS_PRODUCTION ? LOAD_MENU : Bootloader.START_SCENE;
        lastName = currentName;

        currentScene = sceneDict.get(currentName).get();

        currentScene.create(currentName);

    }

    public void setScene(String sceneName) {
        currentName = sceneName;
    }


    public void update(float deltaTime) {

        if (!currentName.equals(lastName)) {
            lastName = currentName;
            currentScene.dispose();

            currentScene = sceneDict.get(lastName).get();

            currentScene.create(currentName);
            currentScene.resize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());

        }

        currentScene.update(deltaTime);
    }

    public void resize(int width, int height) {
        currentScene.resize(width, height);
    }

    public void render(float deltaTime) {
        currentScene.render(deltaTime);
    }

    public void dispose(){
        Bootloader.dispose();
    }


}
