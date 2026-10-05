package com.bestdaemon.returntosirandora.screens;


import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.FillViewport;
import com.bestdaemon.returntosirandora.GameApplication;

public class BaseScreen implements Screen {

    public final GameApplication game;
    protected final Stage stage;

    public BaseScreen(GameApplication game){
        this.game = game;
        this.stage = new Stage(new FillViewport(Gdx.graphics.getWidth(), Gdx.graphics.getHeight()));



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
        stage.dispose();
    }
}
