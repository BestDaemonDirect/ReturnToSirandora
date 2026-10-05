package com.bestdaemon.returntosirandora.scenes;

import com.bestdaemon.returntosirandora.GameApplication;
import com.bestdaemon.returntosirandora.game.RTSRouter;


import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.FillViewport;

public class BaseScene implements SceneInterface{

    public RTSRouter router;
    public Stage mainStage;

    private boolean isStageDebug;
    private boolean isPlayerDebug;




    @Override
    public BaseScene initScene() {

        router = GameApplication.instance.router;

        mainStage = new Stage(new FillViewport(Gdx.graphics.getWidth(), Gdx.graphics.getHeight()));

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
        if (Gdx.input.isKeyJustPressed(Input.Keys.F3) && GameApplication.DEBUG){
            isStageDebug = !isStageDebug;
            mainStage.setDebugAll(isStageDebug);

        } else if (Gdx.input.isKeyJustPressed(Input.Keys.F4) && GameApplication.DEBUG){
            isPlayerDebug = !isPlayerDebug;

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
