package com.bestdaemon.returntosirandora.game;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

import com.badlogic.gdx.utils.ObjectMap;
import com.bestdaemon.returntosirandora.Bootloader;
import com.bestdaemon.returntosirandora.GameApplication;
import com.bestdaemon.returntosirandora.scenes.BaseScene;

public class RTSRouter {

    // Scene
    private final ObjectMap<String, Supplier<BaseScene>> sceneDict = new ObjectMap<>();
    private final HashMap<String, String> sceneData = new HashMap<>();
    private BaseScene currentScene;

    // Main Game
    private final GameApplication game;

    // Caches
    private String currentName;
    private String lastName;

    private void registerScene(String key, String className) {
        try {
            Class<? extends BaseScene> sceneClass = Class.forName(className).asSubclass(BaseScene.class);
            sceneDict.put(key, () -> {
                try {
                    return sceneClass.getDeclaredConstructor().newInstance().initScene(game);
                } catch (Exception e) {
                    throw new RuntimeException("Failed " + className, e);
                } 
            });


        } catch (ClassNotFoundException e) {
            System.out.println("Class not found");
        }
    }

    public RTSRouter(GameApplication game) {
        this.game = game;

        HashMap<String, String> scenes = Bootloader.SCENES;

        for (HashMap.Entry<String, String> entry : scenes.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();

            registerScene(key, value);
        }

    }

    public void afterInit() {

        currentName = Bootloader.START_SCENE;
        lastName = currentName;

        currentScene = sceneDict.get(currentName).get();

        currentScene.create(currentName);

    }

    public void redirectingTo(String sceneName) {
        redirectingTo(sceneName, Map.of());
    }

    public void redirectingTo(String sceneName, Map<String, String> dictInfo) {
        currentName = sceneName;
        sceneData.clear();
        sceneData.putAll(dictInfo);
    }

    public String getName() {
        return currentName;
    }


    public Map<String, String> getSceneData() {
        return sceneData;
    }

    public void update(float deltaTime) {

        if (!currentName.equals(lastName)) {
            lastName = currentName;
            currentScene.dispose();

            currentScene = sceneDict.get(lastName).get();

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


}
