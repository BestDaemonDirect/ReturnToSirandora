package com.bestdaemon.returntosirandora.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputMultiplexer;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.viewport.ScreenViewport;


import com.bestdaemon.returntosirandora.GameAssets;
import com.bestdaemon.returntosirandora.character.Character;
import com.bestdaemon.returntosirandora.character.CharacterContract;
import com.bestdaemon.returntosirandora.character.ability.Ability;
import com.bestdaemon.returntosirandora.descriptions.WorldDescription;
import com.bestdaemon.returntosirandora.game.audio.MatchAudioController;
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
    public OrthographicCamera camera;
    public CameraFollowSystem cameraFollowSystem;
    public InputMultiplexer inputMultiplexer;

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

        WorldDescription worldDescription = session.getMeta().worldDescription;

        if (worldDescription != null && engine.hasScene(worldDescription.getId())){
            engine.loadScene(worldDescription.getId());
            PixscapeUtils.applyNearestFiltering(engine);

            session.createAndStart();
        }



        /// Stage
        stage = new Stage(new ScreenViewport());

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

            matchGui = new MatchUI(match, stage, camera);

            matchAudio = new MatchAudioController(match);

            // Ability 1 theme
            match.getPlayers().getPlayer().ability1().addListener(new Ability.AbilityListener(){
                @Override
                public void onBegin(CharacterContract player) {
                    matchAudio.customTrack().setMusic(GameAssets.instance.getMusic(player.description().ability1Theme()));
                }

                @Override
                public void onEnd(CharacterContract player) {
                    matchAudio.customTrack().setMusic(null);
                }
            });

            // Ability 2 theme
            match.getPlayers().getPlayer().ability2().addListener(new Ability.AbilityListener(){
                @Override
                public void onBegin(CharacterContract player) {
                    matchAudio.customTrack().setMusic(GameAssets.instance.getMusic(player.description().ability2Theme()));
                }

                @Override
                public void onEnd(CharacterContract player) {
                    matchAudio.customTrack().setMusic(null);
                }
            });


            // Last and Save person theme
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

        Match match = screenManager.getSession().getMatch();

        if (match != null){
            matchAudio.reload(match);
        }

    }

    @Override
    public void hide() {
        matchAudio.stopAll();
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
