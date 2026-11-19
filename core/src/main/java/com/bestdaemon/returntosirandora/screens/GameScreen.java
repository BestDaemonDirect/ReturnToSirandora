package com.bestdaemon.returntosirandora.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputMultiplexer;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.ScreenViewport;


import com.bestdaemon.returntosirandora.game.input.MatchInput;
import com.bestdaemon.returntosirandora.game.match.Match;
import com.bestdaemon.returntosirandora.game.match.MatchSession;
import com.bestdaemon.returntosirandora.game.ui.MatchUI;
import com.bestdaemon.returntosirandora.systems.CameraFollowSystem;
import com.bestdaemon.returntosirandora.world.World;
import com.bestdaemon.utils.PixscapeUtils;


public class GameScreen extends BaseScreen{

    public MatchUI matchGui;
    public MatchInput matchInput;

    Stage stage;
    OrthographicCamera camera;
    CameraFollowSystem cameraFollowSystem;

    boolean debug;

    public GameScreen(ScreenManager screenManager){
        super(screenManager);

        /// Camera
        camera = new OrthographicCamera();
        cameraFollowSystem = new CameraFollowSystem(camera);

        /// Engine
        engine.setWorldCamera(camera);
        engine.setPreRenderSystemCustomizer(builder -> builder.with(cameraFollowSystem));

        MatchSession session = screenManager.getSession();

        session.initSession();

        engine.loadScene("castle");
        PixscapeUtils.applyNearestFiltering(engine);

        session.createAndStart();

        /// Stage
        stage = new Stage(new ScreenViewport());

        /// Game
        InputMultiplexer inputMultiplexer = new InputMultiplexer();
        inputMultiplexer.addProcessor(stage);

        Match match = session.getMatch();

        if (match != null){
            World world = match.getWorld();

            cameraFollowSystem.setZoom(world.cameraZoom());
            cameraFollowSystem.setBorders(world.minX(), world.maxX(), world.minY(), world.maxY());
            cameraFollowSystem.setTarget(match.getPlayers().getPlayer());

            matchGui = new MatchUI(match, stage, camera);

            matchInput = new MatchInput(match);
            inputMultiplexer.addProcessor(matchInput);
        }

        Gdx.input.setInputProcessor(inputMultiplexer);

    }


    @Override
    public void resize(int width, int height) {

        stage.getViewport().update(width, height, true);
    }

    @Override
    public void render(float deltaTime) {
        stage.act(deltaTime);

        if (Gdx.input.isKeyJustPressed(Input.Keys.F3)){
            debug = !debug;
            stage.setDebugAll(debug);
        }

        stage.draw();


    }

}
