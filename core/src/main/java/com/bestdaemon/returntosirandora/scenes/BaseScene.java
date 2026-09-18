package com.bestdaemon.returntosirandora.scenes;

import com.bestdaemon.returntosirandora.GameApplication;
import com.bestdaemon.returntosirandora.game.RTSRouter;
import com.bestdaemon.returntosirandora.game.interfaces.SceneInterface;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.FillViewport;

public class BaseScene implements SceneInterface {

    public GameApplication game;
    public RTSRouter router;
    public Stage mainStage;

    protected void setInput(){
        Gdx.input.setInputProcessor(mainStage);
    }

    @Override
    public BaseScene initScene(GameApplication game) {
        this.game = game;

        router = game.router;

        mainStage = new Stage(new FillViewport(1280f, 780f));
        
        return this;

    }

    @Override
    public void create(String sceneName) {
        setInput();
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
