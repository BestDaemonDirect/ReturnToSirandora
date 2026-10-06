package com.bestdaemon.returntosirandora;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Graphics.DisplayMode;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.GL20;
import com.bestdaemon.returntosirandora.game.RTSRouter;

public class GameApplication extends Game {
    public static final String GAME_VERSION = "1.0.0";
    public static boolean DEBUG = false;

    public static GameApplication instance;

    public RTSRouter router;


    @Override
    public void create() {
        Gdx.app.log("BestDaemonEngine", "Return to Sirandora " + GAME_VERSION);

        instance = this;

        router = new RTSRouter();
        router.afterInit();

    }

    @Override
    public void resize(int width, int height) {
        router.resize(width, height);
    }

    @Override
    public void render() {
        float deltaTime = Math.min(Gdx.graphics.getDeltaTime(), 1/60f);

        Gdx.gl20.glClearColor(0.7f, 0.7f, 0.7f, 1f);
        Gdx.gl20.glClear(GL20.GL_COLOR_BUFFER_BIT);

        router.update(deltaTime);

        router.render(deltaTime);

        super.render();

    }

    @Override
    public void dispose() {
        router.dispose();
        Gdx.app.log("BestDaemonEngine", "Exit");
    }


    // Delete this soon
    public void setFps(int fps) {
        Gdx.graphics.setForegroundFPS(fps);
    }

    public void setVsync(boolean vsync) {
        Gdx.graphics.setVSync(vsync);
    }

    public void setFullscreen(boolean fullscreen) {
        DisplayMode defaultMode = Gdx.graphics.getDisplayMode();
        if (fullscreen) {
            Gdx.graphics.setFullscreenMode(defaultMode);
        } else {
            Gdx.graphics.setWindowedMode((int) (defaultMode.width * 0.8), (int) (defaultMode.height * 0.8));
        }
    }


}
