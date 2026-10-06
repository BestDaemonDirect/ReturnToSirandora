package com.bestdaemon.returntosirandora.screens;


import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

public class BaseScreen implements Screen {

    protected final Stage stage;

    public BaseScreen(){

        this.stage = new Stage(new ScreenViewport());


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

    public void update(float deltaTime){

    }

    @Override
    public void resize(int width, int height){
        stage.getViewport().update(width, height);
    }


    @Override
    public void render(float deltaTime){
        update(deltaTime);
        stage.act(deltaTime);
        stage.draw();
    }

    @Override
    public void dispose(){
        stage.dispose();
    }
}
