package com.bestdaemon.returntosirandora.scenes;

import com.bestdaemon.returntosirandora.GameApplication;
import com.bestdaemon.returntosirandora.game.RTSRouter;
import com.bestdaemon.returntosirandora.game.interfaces.SceneInterface;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.FillViewport;

public class BaseScene implements SceneInterface {

    public GameApplication game;
    public RTSRouter router;
    public Stage mainStage;

    private boolean isStageDebug;
    private boolean isPlayerDebug;


    @Override
    public BaseScene initScene(GameApplication game) {
        this.game = game;

        router = game.router;

        mainStage = new Stage(new FillViewport(game.getWidth(), game.getHeight()));
        
        return this;

    }

    @Override
    public void create(String sceneName) {
        setInput();
    }

    protected void setInput(){
        Gdx.input.setInputProcessor(mainStage);
    }

    @Override
    public void update(float deltaTime) {
        mainStage.act(deltaTime);
        
        // Debug output
        if (Gdx.input.isKeyJustPressed(Input.Keys.F3)){
            isStageDebug = !isStageDebug;
            mainStage.setDebugAll(isStageDebug);

        } else if (Gdx.input.isKeyJustPressed(Input.Keys.F4)){
            isPlayerDebug = !isPlayerDebug;

        } else if (Gdx.input.isKeyJustPressed(Input.Keys.F5)){
            isStageDebug = !isStageDebug;
            isPlayerDebug = !isPlayerDebug;
            mainStage.setDebugAll(isStageDebug);
        }

    }

    @Override
    public void resize(int width, int height) {
        mainStage.getViewport().update(width, height, true);
    }

    @Override
    public void render(float deltaTime) {
        if (isPlayerDebug){
            renderDebug(deltaTime);
        }
        mainStage.draw();
    }

    protected void renderDebug(float deltaTime){}

    @Override
    public void dispose() {
        mainStage.dispose();
    }
}
