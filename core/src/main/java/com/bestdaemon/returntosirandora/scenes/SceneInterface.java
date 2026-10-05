package com.bestdaemon.returntosirandora.scenes;

public interface SceneInterface {
    public SceneInterface initScene();
    public void create(String sceneName);

    public void update(float deltaTime);

    public void resize(int width, int height);

    public void render(float deltaTime);

    public void dispose();
}
