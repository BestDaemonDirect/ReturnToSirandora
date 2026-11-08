package com.bestdaemon.returntosirandora.screens;


import com.badlogic.gdx.Screen;
import games.pixscape.runtime.engine.PixscapeEngine;

public class BaseScreen implements Screen {

    protected ScreenManager screenManager;
    protected PixscapeEngine engine;

    public BaseScreen(PixscapeEngine engine, ScreenManager screenManager){
        this.engine = engine;
        this.screenManager = screenManager;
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

    }


    @Override
    public void render(float deltaTime){

    }

    @Override
    public void dispose(){

    }
}
