package com.bestdaemon.returntosirandora;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.GL30;

import com.bestdaemon.returntosirandora.content.Characters;
import com.bestdaemon.returntosirandora.content.Usernames;
import com.bestdaemon.returntosirandora.content.Worlds;
import com.bestdaemon.returntosirandora.game.config.CharacterOptions;
import com.bestdaemon.returntosirandora.game.config.PlayerProfile;
import com.bestdaemon.returntosirandora.screens.ScreenManager;
import com.bestdaemon.returntosirandora.ui.utils.FontManager;
import com.bestdaemon.utils.Path;

import games.pixscape.runtime.engine.PixscapeEngine;

public class GameApplication extends Game {
    public static final float WIN_SCALE = 0.65f;

    private PixscapeEngine engine;
    private ScreenManager screenManager;

    @Override
    public void create() {
        init();

        CharacterOptions.instance.load();
        PlayerProfile.instance.load();

        engine = new PixscapeEngine().setAssetManager(GameAssets.getInstance());
        engine.loadProject(Gdx.files.internal("assets"));

        screenManager = new ScreenManager(this, engine);
        screenManager.showSplash();


    }


    private void init(){
        Characters.init();
        Usernames.init();
        Worlds.init();

        GameAssets.create();
        FontManager.create();

        GameAssets.registerAtlas("ui", Path.images("ui.atlas"));
        GameAssets.registerTexture("logo", Path.images("logo.png"));

        GameAssets.fastFinish();

    }





    @Override
    public void resize(int width, int height) {
        super.resize(width, height);
        engine.resize(width, height);
    }

    @Override
    public void render() {
        float deltaTime = Math.min(Gdx.graphics.getDeltaTime(), 1f/60f);

        engine.update(deltaTime);
        screenManager.update(deltaTime);

        Gdx.gl.glClearColor(0.2f, 0.2f, 0.2f, 1f);
        Gdx.gl.glClear(GL30.GL_COLOR_BUFFER_BIT);

        engine.render();
        super.render();

    }

    @Override
    public void dispose() {
        super.dispose();

        screenManager.dispose();

        if (engine != null) {
            engine.dispose();
        }

        GameAssets.destroy();
        FontManager.destroy();

    }





}
