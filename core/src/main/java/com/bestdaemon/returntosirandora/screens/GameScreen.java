package com.bestdaemon.returntosirandora.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputMultiplexer;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.viewport.ScreenViewport;


import com.bestdaemon.returntosirandora.GameAssets;
import com.bestdaemon.returntosirandora.descriptions.WorldDescription;
import com.bestdaemon.returntosirandora.game.audio.MatchAudioController;
import com.bestdaemon.returntosirandora.game.audio.staff.SoundEffect;
import com.bestdaemon.returntosirandora.game.gamemode.GameMode;
import com.bestdaemon.returntosirandora.game.input.MatchInput;
import com.bestdaemon.returntosirandora.game.match.Match;
import com.bestdaemon.returntosirandora.game.match.MatchPlayers;
import com.bestdaemon.returntosirandora.game.match.MatchSession;
import com.bestdaemon.returntosirandora.game.ui.MatchUI;
import com.bestdaemon.returntosirandora.systems.CameraFollowSystem;


public class GameScreen extends BaseScreen{
    private long currentSessionId;

    public Match match;
    public MatchUI matchGui;
    public MatchInput matchInput;
    public MatchAudioController matchAudio;

    public Stage stage;
    public InputMultiplexer inputMultiplexer;
    public CameraFollowSystem cameraFollowSystem;

    private final MatchPlayers.MatchMakingListener matchMakingListener;
    private final GameMode.GameModeListener gameModeListener;


    public GameScreen(ScreenManager screenManager){
        super(screenManager);

        // 1. Stage and Camera
        stage = new Stage(new ScreenViewport());
        cameraFollowSystem = screenManager.getCameraSystem();

        inputMultiplexer = new InputMultiplexer();
        inputMultiplexer.addProcessor(stage);

        // 2. Match
        matchGui = new MatchUI(stage, cameraFollowSystem.camera());
        matchInput = new MatchInput();
        matchAudio = new MatchAudioController();

        inputMultiplexer.addProcessor(matchInput);


        // 3. Listeners
        gameModeListener = new GameMode.GameModeListener.Adapter(){
            @Override
            public void onEnded(GameMode gameMode, GameMode.GameModeWinner winner) {
                if (winner == GameMode.GameModeWinner.KILLERS){
                    matchAudio.addSound(new SoundEffect("killers-wins", 0.1f));
                } else if (winner == GameMode.GameModeWinner.SURVIVORS){
                    matchAudio.addSound(new SoundEffect("survivors-wins", 0.1f));
                }

                matchAudio.setDumpMusic(true);
            }
        };

        matchMakingListener = new MatchPlayers.MatchMakingListener.Adapter(){
            @Override
            public void onBecomeGhost(MatchPlayers.MatchPlayer ghost) {
                if (ghost.character.isMain()){
                    cameraFollowSystem.setTarget(ghost.character);
                }
            }

            @Override
            public void onPlayerDead(MatchPlayers.MatchPlayer player) {
                if (!player.character.isKiller()){
                    matchAudio.addSound(new SoundEffect("survival-killed", 0.1f));
                }
            }

            @Override
            public void onLastPlayerStanding(MatchPlayers.MatchPlayer lastPlayer, Array<MatchPlayers.MatchPlayer> killers) {
                Music music = null;

                if (killers.size == 1) {
                    MatchPlayers.MatchPlayer killer = killers.first();

                    music = GameAssets.instance.getMusic(
                            lastPlayer.character.description().getId() + ":" +
                                    killer.character.description().getId());
                }

                if (music == null){
                    music = GameAssets.instance.getMusic(lastPlayer.character.description().getId() + ":lms");
                }

                if (music != null){
                    matchAudio.lastTrack().setMusic(music);
                }

                matchAudio.setState(MatchAudioController.ThemeState.LAST_PERSON);
            }

            @Override
            public void onTwoPlayerStanding(MatchPlayers.MatchPlayer survival, MatchPlayers.MatchPlayer protector, Array<MatchPlayers.MatchPlayer> killers) {
                matchAudio.setState(MatchAudioController.ThemeState.SAVE_PERSON);
            }
        };

    }


    @Override
    public void show() {

        // Load
        MatchSession session = screenManager.getSession();
        match = session.getMatch();

        if (currentSessionId != session.sessionId()) {
            currentSessionId = session.sessionId();

            session.initSession();

            WorldDescription worldDescription = session.getMeta().worldDescription;

            if (worldDescription == null || !engine.hasScene(worldDescription.getId())) {
                return;
            }

            engine.loadScene(worldDescription.getId()).applyFilter(
                    Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest
            );

            session.createAndStart();

            match = session.getMatch();

            cameraFollowSystem.setZoom(worldDescription.cameraZoom());
            cameraFollowSystem.setBorders(
                    worldDescription.minX(),
                    worldDescription.maxX(),
                    worldDescription.minY(),
                    worldDescription.maxY()
            );

            matchGui.reload(match);
            matchInput.reload(match);
            matchAudio.reload(match);

            match.getPlayers().addListener(matchMakingListener);
            match.getGameMode().addListener(gameModeListener);
        }


        if (match != null){
            cameraFollowSystem.setTarget(match.getPlayers().getPlayer());
            matchAudio.setDumpMusic(false);
        }

        Gdx.input.setInputProcessor(inputMultiplexer);

    }

    @Override
    public void hide() {
        matchGui.detach();
        matchAudio.stopAll();

        cameraFollowSystem.setTarget(null);

        Gdx.input.setInputProcessor(null);
    }

    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }

    @Override
    public void render(float deltaTime) {
        matchAudio.update(deltaTime);


        stage.act(deltaTime);
        stage.draw();


    }

}
