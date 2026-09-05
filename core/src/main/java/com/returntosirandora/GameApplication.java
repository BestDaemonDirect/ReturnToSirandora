package com.returntosirandora;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.GL20;
import com.returntosirandora.json.Johnson;
import com.returntosirandora.runtime.RTSRouter;
import com.badlogic.gdx.assets.AssetManager;

public class GameApplication extends Game {

    public RTSRouter router;
    public AssetManager assets;
    public Johnson settings;

    public GameApplication(Johnson settings) {
        this.settings = settings;
    }

    @Override
    public void create() {

        assets = new AssetManager();

        router = new RTSRouter(this);
        router.afterInit();

    }

    @Override
    public void resize(int width, int height) {
        router.resize(width, height);
    }

    @Override
    public void render() {
        router.update(Gdx.graphics.getDeltaTime());

        Gdx.gl20.glClearColor(0.7f, 0.7f, 0.7f, 1f);
        Gdx.gl20.glClear(GL20.GL_COLOR_BUFFER_BIT);

        router.render(Gdx.graphics.getDeltaTime());

    }

    @Override
    public void dispose() {
        assets.dispose();
        settings.saveData();
    }

    public void exit() {
        Gdx.app.exit();
    }

}