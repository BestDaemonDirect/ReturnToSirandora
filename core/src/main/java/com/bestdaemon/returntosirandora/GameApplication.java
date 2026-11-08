package com.bestdaemon.returntosirandora;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.GL30;

import com.bestdaemon.returntosirandora.screens.GameScreen;
import com.bestdaemon.returntosirandora.screens.ScreenManager;

import games.pixscape.runtime.engine.PixscapeEngine;

public class GameApplication extends Game {
    public static final String GAME_VERSION = "0.1.0";
    public static boolean DEBUG = false;

    private PixscapeEngine engine;
    private ScreenManager screenManager;

    @Override
    public void create() {

        // Init all content
        Bootloader.init();

        engine = new PixscapeEngine();

        FileHandle projectJson = Gdx.files.internal(PixscapeEngine.RUNTIME_DIR_NAME + "/bestdaemongame.json");

        engine.loadProject(projectJson.parent().parent());

        screenManager = new ScreenManager(this);
        screenManager.show(new GameScreen(engine, screenManager));


        // If ok - print this
        Gdx.app.log("BestDaemonEngine", "Return to Sirandora " + GAME_VERSION);

    }

    @Override
    public void resize(int width, int height) {
        super.resize(width, height);
        engine.resize(width, height);
    }

    @Override
    public void render() {
        float deltaTime = Math.min(Gdx.graphics.getDeltaTime(), 1f/120f);

        engine.update(deltaTime);

        Gdx.gl.glClearColor(0.2f, 0.2f, 0.2f, 1f);
        Gdx.gl.glClear(GL30.GL_COLOR_BUFFER_BIT);

        engine.render();
        super.render();

    }

    @Override
    public void dispose() {
        super.dispose();

        if (engine != null) {
            engine.dispose();
        }

        Bootloader.dispose();

        // Finally quiting
        Gdx.app.log("BestDaemonEngine", "Exit");
    }





}
