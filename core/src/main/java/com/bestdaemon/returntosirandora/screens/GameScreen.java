package com.bestdaemon.returntosirandora.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputMultiplexer;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.scenes.scene2d.Stage;


import com.bestdaemon.returntosirandora.GameAssets;
import com.bestdaemon.returntosirandora.character.Character;
import com.bestdaemon.returntosirandora.descriptions.WorldDescription;
import com.bestdaemon.returntosirandora.game.audio.MatchAudioController;
import com.bestdaemon.returntosirandora.game.gamemode.GameMode;
import com.bestdaemon.returntosirandora.game.input.MatchInput;
import com.bestdaemon.returntosirandora.game.match.Match;
import com.bestdaemon.returntosirandora.game.match.MatchPlayers;
import com.bestdaemon.returntosirandora.game.match.MatchSession;
import com.bestdaemon.returntosirandora.game.ui.MatchUI;
import com.bestdaemon.returntosirandora.systems.CameraFollowSystem;
import com.bestdaemon.returntosirandora.world.World;
import com.bestdaemon.utils.PixscapeUtils;


public class GameScreen extends BaseScreen{

    public MatchUI matchGui;
    public MatchInput matchInput;
    public MatchAudioController matchAudio;

    public Stage stage;
    public InputMultiplexer inputMultiplexer;
    public CameraFollowSystem cameraFollowSystem;


    public GameScreen(ScreenManager screenManager){
        super(screenManager);

        /// Engine
        MatchSession session = screenManager.getSession();

        session.initSession();

        WorldDescription worldDescription = session.getMeta().worldDescription;

        if (worldDescription != null && engine.hasScene(worldDescription.getId())){
            engine.loadScene(worldDescription.getId());
            PixscapeUtils.applyNearestFiltering(engine);

            session.createAndStart();
        }

        /// Stage
        stage = screenManager.getUI();
        cameraFollowSystem = screenManager.getCameraSystem();

        /// Game
        inputMultiplexer = new InputMultiplexer();
        inputMultiplexer.addProcessor(stage);

        Match match = session.getMatch();

        if (match != null){
            World world = match.getWorld();

            cameraFollowSystem.setZoom(world.description().cameraZoom());
            cameraFollowSystem.setBorders(
                    world.description().minX(),
                    world.description().maxX(),
                    world.description().minY(),
                    world.description().maxY());

            cameraFollowSystem.setTarget(match.getPlayers().getPlayer());

            matchGui = new MatchUI(match, stage, cameraFollowSystem.camera());

            matchAudio = new MatchAudioController(match);

            // Last and Save person & Ending theme
            match.getGameMode().addListener(new GameMode.GameModeListener(){
                @Override
                public void onEnded(GameMode gameMode) {
                    matchAudio.setState(MatchAudioController.ThemeState.ENDING);
                }
            });

            match.getPlayers().addListener(new MatchPlayers.MatchMakingListener(){
                @Override
                public void onLastPlayerStanding(Character lastPlayer, Character killer) {
                    Music music = GameAssets.instance.getMusic(
                            lastPlayer.description().getId() + ":" + killer.description().getId());

                    matchAudio.setState(MatchAudioController.ThemeState.LAST_PERSON);

                    if (music != null){
                        matchAudio.lastTrack().setMusic(music);
                    }
                }

                @Override
                public void onTwoPlayerStanding(Character survival, Character protector, Character killer) {
                    matchAudio.setState(MatchAudioController.ThemeState.SAVE_PERSON);
                }
            });

            matchInput = new MatchInput(match);
            inputMultiplexer.addProcessor(matchInput);
        }



    }


    @Override
    public void show() {
        Gdx.input.setInputProcessor(inputMultiplexer);

    }

    @Override
    public void hide() {
        cameraFollowSystem.setTarget(null);
        Gdx.input.setInputProcessor(null);
    }

    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }

    @Override
    public void render(float deltaTime) {
        if (matchAudio != null){
            matchAudio.update(deltaTime);
        }


        stage.act(deltaTime);
        stage.draw();


    }

}
