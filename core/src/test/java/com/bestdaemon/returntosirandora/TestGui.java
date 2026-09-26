package com.bestdaemon.returntosirandora;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Graphics.DisplayMode;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.FillViewport;


public class TestGui extends ApplicationAdapter {
    Stage stage;

    @Override
    public void create() {
        // Create Stage
        stage = new Stage(new FillViewport(Gdx.graphics.getWidth(), Gdx.graphics.getHeight()));


    }

    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }

    @Override
    public void render() {
        Gdx.gl20.glClearColor(0.7f, 0.7f, 0.7f, 1f);
        Gdx.gl20.glClear(GL20.GL_COLOR_BUFFER_BIT);
    }

    @Override
    public void dispose() {
        stage.dispose();
    }

    public static void main(String[] argv){
        Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
        config.setTitle("Return to Sirandora: Test");

        DisplayMode displayMode = Lwjgl3ApplicationConfiguration.getDisplayMode();

        config.setWindowedMode((int)(displayMode.width * 0.7), (int)(displayMode.height * 0.7));

        config.setWindowIcon("assets/icon16.png", "assets/icon32.png", "assets/icon64.png", "assets/icon128.png",
                "assets/icon256.png");

        new Lwjgl3Application(new TestGui(), config);
    }
}
