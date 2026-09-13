package com.bestdaemon.returntosirandora.game;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

import com.bestdaemon.returntosirandora.Bootloader;
import com.bestdaemon.returntosirandora.GameApplication;
import com.bestdaemon.returntosirandora.game.interfaces.SceneInterface;

public class RTSRouter {

    private final HashMap<String, Supplier<SceneInterface>> sceneDict = new HashMap<>();
    private final HashMap<String, String> sceneData = new HashMap<>();
    private SceneInterface currentScene;

    private final GameApplication game;

    private final List<String> allScenes = new ArrayList<>();

    private final String StartScene;
    private String currentName;
    private String whichScene;

    private void registerScene(String key, String className) {
        try {
            Class<? extends SceneInterface> sceneClass = Class.forName(className).asSubclass(SceneInterface.class);
            sceneDict.put(key, () -> {
                try {
                    return sceneClass.getDeclaredConstructor().newInstance().initScene(game);
                } catch (Exception exception) {
                    throw new RuntimeException("Failed to create scene: " + className, exception);
                }
            });

            allScenes.add(key);

        } catch (ClassNotFoundException e) {
            System.out.println("Class not found");
        }
    }

    public RTSRouter(GameApplication game) {
        this.game = game;

        Bootloader.init();

        StartScene = Bootloader.START_SCENE;

        HashMap<String, String> scenes = Bootloader.SCENES;

        for (HashMap.Entry<String, String> entry : scenes.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();

            registerScene(key, value);
        }

    }

    public void afterInit() {

        whichScene = StartScene;
        currentName = StartScene;

        currentScene = sceneDict.get(currentName).get();

        currentScene.create(currentName);

    }

    public void redirectingTo(String sceneName) {
        currentName = sceneName;
        sceneData.clear();
    }

    public void redirectingTo(String sceneName, Map<String, String> dictInformation) {
        currentName = sceneName;
        sceneData.clear();
        sceneData.putAll(dictInformation);
    }

    public String getName() {
        return currentName;
    }

    public List<String> getAllScenes() {
        return allScenes;
    }

    public Map<String, String> getSceneData() {
        return sceneData;
    }

    public void update(float deltaTime) {
        String stateScene = currentName;

        if (!stateScene.equals(whichScene)) {
            whichScene = stateScene;
            currentScene.dispose();

            currentScene = sceneDict.get(whichScene).get();

            currentScene.create(currentName);
            currentScene.resize(game.getWidth(), game.getHeight());

        }

        currentScene.update(deltaTime);
    }

    public void resize(int width, int height) {
        currentScene.resize(width, height);
    }

    public void render(float deltaTime) {
        currentScene.render(deltaTime);
    }

    public void dispose() {
        Bootloader.dispose();
    }

}
