package com.returntosirandora.scenes;

import com.returntosirandora.GameApplication;
import com.returntosirandora.json.Johnson;
import com.returntosirandora.runtime.RTSRouter;
import com.returntosirandora.runtime.protocol.SceneInterface;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

public class BaseScene implements SceneInterface {
    public GameApplication game;
    public RTSRouter router;
    public Johnson settings;

    public AssetManager assets;

    Stage mainStage;

    public BaseScene initScene(GameApplication game) {
        this.game = game;

        router = game.router;
        assets = game.assets;
        settings = game.settings;

        mainStage = new Stage(new ScreenViewport());

        Gdx.input.setInputProcessor(mainStage);

        return this;

    }

    @Override
    public void create(String sceneName) {

    }

    @Override
    public void update(float deltaTime) {
        mainStage.act(deltaTime);

    }

    @Override
    public void resize(int width, int height) {
        mainStage.getViewport().update(width, height, true);
    }

    @Override
    public void render(float deltaTime) {
        mainStage.draw();
    }

    @Override
    public void dispose() {
        mainStage.dispose();
    }
}
