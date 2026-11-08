package com.bestdaemon.returntosirandora.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputMultiplexer;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.ScreenViewport;


import com.bestdaemon.returntosirandora.game.input.MatchInput;
import com.bestdaemon.returntosirandora.game.match.Match;
import com.bestdaemon.returntosirandora.game.ui.MatchUI;
import com.bestdaemon.returntosirandora.systems.CameraFollowSystem;
import com.bestdaemon.utils.PixscapeUtils;

import games.pixscape.runtime.engine.PixscapeEngine;

public class GameScreen extends BaseScreen{

    public Match match;
    public MatchUI matchGui;
    public MatchInput matchInput;

    Stage stage;
    OrthographicCamera camera;
    CameraFollowSystem cameraFollowSystem;

    boolean debug;

    public GameScreen(PixscapeEngine engine, ScreenManager screenManager){
        super(engine, screenManager);

        /// Camera
        camera = new OrthographicCamera();
        cameraFollowSystem = new CameraFollowSystem(camera);

        /// Engine
        engine.setWorldCamera(camera);
        engine.setPreRenderSystemCustomizer(builder -> builder.with(cameraFollowSystem));

        engine.loadScene("castle");
        PixscapeUtils.applyNearestFiltering(engine);

        /// Stage
        stage = new Stage(new ScreenViewport());

        /// Game
        match = new Match(engine.api(), cameraFollowSystem);
        matchGui = new MatchUI(match, stage, camera);
        matchInput = new MatchInput(match);


        /// Input
        InputMultiplexer inputMultiplexer = new InputMultiplexer();

        inputMultiplexer.addProcessor(stage);
        inputMultiplexer.addProcessor(matchInput);
        Gdx.input.setInputProcessor(inputMultiplexer);

    }


    @Override
    public void resize(int width, int height) {

        stage.getViewport().update(width, height, true);
    }

    @Override
    public void render(float deltaTime) {
        match.update(deltaTime);
        stage.act(deltaTime);

        if (Gdx.input.isKeyJustPressed(Input.Keys.F3)){
            debug = !debug;
            stage.setDebugAll(debug);
        }

        stage.draw();


    }

    @Override
    public void dispose() {
        match.dispose();
    }

}
