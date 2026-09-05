package com.returntosirandora.runtime.protocol;

import com.returntosirandora.GameApplication;

public interface SceneInterface {
    public SceneInterface initScene(GameApplication game);

    public void create(String sceneName);

    public void update(float deltaTime);

    public void resize(int width, int height);

    public void render(float deltaTime);

    public void dispose();
}
