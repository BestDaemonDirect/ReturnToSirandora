package com.bestdaemon.returntosirandora.screens;


import com.badlogic.gdx.Screen;
import com.badlogic.gdx.scenes.scene2d.Stage;
import games.pixscape.runtime.engine.PixscapeEngine;

public class BaseScreen implements Screen {

    protected Stage stage;

    public BaseScreen(PixscapeEngine engine){

    }

    @Override
    public void show(){

    }

    @Override
    public void hide() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void pause() {

    }


    @Override
    public void resize(int width, int height){
        stage.getViewport().update(width, height, true);
    }


    @Override
    public void render(float deltaTime){
        stage.act(deltaTime);
        stage.draw();
    }

    @Override
    public void dispose(){
        stage.dispose();
    }
}
