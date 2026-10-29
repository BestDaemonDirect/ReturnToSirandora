package com.bestdaemon.returntosirandora;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.GL30;


import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.bestdaemon.returntosirandora.game.Options;
import com.bestdaemon.returntosirandora.screens.GameScreen;
import com.bestdaemon.returntosirandora.systems.CameraFollowSystem;

import games.pixscape.runtime.engine.PixscapeEngine;
import games.pixscape.runtime.service.AtlasRuntimeService;

public class GameApplication extends Game {
    public static final String GAME_VERSION = "0.1.0";
    public static boolean DEBUG = false;

    private PixscapeEngine engine;
    private GameScreen gameScreen;
    private OrthographicCamera camera;
    private CameraFollowSystem cameraFollowSystem;


    // Thanks to Laurent!!!
    private static void applyNearestFiltering(PixscapeEngine engine) {
        AtlasRuntimeService service = engine.getAtlasRuntimeService();
        String tag = engine.getCurrentSceneAtlasTag();
        TextureAtlas atlas = service.getAtlas(tag);

        for (Texture texture : AtlasRuntimeService.getPageTextures(atlas)) {
            texture.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);
        }

        AtlasRuntimeService.TextureArrayBundle bundle = service.bundle(tag);
        bundle.textureArray.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);
    }


    @Override
    public void create() {

        // Init all content
        Bootloader.init();

        gameScreen = new GameScreen();
        camera = new OrthographicCamera();
        cameraFollowSystem = new CameraFollowSystem(camera);
        cameraFollowSystem.setTarget(gameScreen.match.getPlayers().getPlayer());

        engine = new PixscapeEngine();
        engine.setWorldCamera(camera);
        engine.setPreRenderSystemCustomizer(builder -> builder.with(cameraFollowSystem));

        FileHandle projectJson = Gdx.files.internal(PixscapeEngine.RUNTIME_DIR_NAME + "/bestdaemongame.json");

        engine.loadProject(projectJson.parent().parent());
        engine.loadScene("Test");
        applyNearestFiltering(engine);


        setScreen(gameScreen);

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
        float deltaTime = Math.min(Gdx.graphics.getDeltaTime(), Options.instance.getFpsMin());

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
