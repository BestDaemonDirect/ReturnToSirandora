package com.bestdaemon.returntosirandora;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.GL30;
import com.bestdaemon.returntosirandora.game.Router;

public class GameApplication extends Game {
    public static final String GAME_VERSION = "0.1.0";
    public static boolean DEBUG = false;

    public static GameApplication instance;

    private Router router;

    //private PixscapeEngine engine;


    @Override
    public void create() {
        Gdx.app.log("BestDaemonEngine", "Return to Sirandora " + GAME_VERSION);

        instance = this;

        router = new Router();
        router.afterInit();

        //engine = new PixscapeEngine();

        //FileHandle projectJson = Gdx.files.internal(PixscapeEngine.RUNTIME_DIR_NAME + "/bestdaemongame.json");

        //engine.loadProject(projectJson.parent().parent());
        //engine.loadScene("Test");


    }

    @Override
    public void resize(int width, int height) {
        router.resize(width, height);
        //engine.resize(width, height);
    }

    @Override
    public void render() {
        float deltaTime = Math.min(Gdx.graphics.getDeltaTime(), 1/60f);

        router.update(deltaTime);
        //engine.update(deltaTime);

        Gdx.gl.glClearColor(0.2f, 0.2f, 0.2f, 1f);
        Gdx.gl.glClear(GL30.GL_COLOR_BUFFER_BIT);

        router.render(deltaTime);
        //engine.render();

    }

    @Override
    public void dispose() {
        router.dispose();
        //engine.dispose();
        Gdx.app.log("BestDaemonEngine", "Exit");
    }





}
