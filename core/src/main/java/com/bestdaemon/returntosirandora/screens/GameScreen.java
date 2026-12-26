package com.bestdaemon.returntosirandora.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputMultiplexer;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.viewport.ExtendViewport;

import com.bestdaemon.returntosirandora.GameAssets;
import com.bestdaemon.returntosirandora.descriptions.WorldDescription;
import com.bestdaemon.returntosirandora.game.audio.MatchAudioController;
import com.bestdaemon.returntosirandora.game.audio.staff.SoundEffect;
import com.bestdaemon.returntosirandora.game.gamemode.GameMode;
import com.bestdaemon.returntosirandora.game.input.MatchInput;
import com.bestdaemon.returntosirandora.game.match.Match;
import com.bestdaemon.returntosirandora.game.match.MatchPlayers;
import com.bestdaemon.returntosirandora.game.match.MatchSession;
import com.bestdaemon.returntosirandora.graphics.PlayerNameRenderer;
import com.bestdaemon.returntosirandora.graphics.ScreenFade;
import com.bestdaemon.returntosirandora.systems.CameraFollowSystem;
import com.bestdaemon.returntosirandora.ui.styles.StyleSizes;
import com.bestdaemon.returntosirandora.ui.Hud;

public class GameScreen extends BaseScreen {
    private static final float POST_MATCH_WIN_DELAY = 6.5f;
    private static final float POST_MATCH_DRAW_DELAY = 4.2f;
    private static final float FADE_DURATION = 1f;
    private static final float BLACK_SCREEN_DELAY = 1.8f;

    private enum Phase { PLAYING, POST_MATCH, FADING_OUT, BLACK_SCREEN, LEAVING }

    public Match match;
    public Hud matchGui;
    public MatchInput matchInput;
    public MatchAudioController matchAudio;

    public Stage stage;
    public InputMultiplexer inputMultiplexer;
    public CameraFollowSystem cameraFollowSystem;

    private final PlayerNameRenderer playerNameRenderer;
    private final ScreenFade fade = new ScreenFade();

    private final MatchPlayers.MatchMakingListener matchMakingListener;
    private final GameMode.GameModeListener gameModeListener;

    private Phase phase = Phase.PLAYING;
    private float phaseTimer;
    private float postMatchDelay;

    public GameScreen(ScreenManager screenManager) {
        super(screenManager);

        stage = new Stage(new ExtendViewport(StyleSizes.DESK_W, StyleSizes.DESK_H));
        cameraFollowSystem = screenManager.getCameraSystem();
        playerNameRenderer = new PlayerNameRenderer();

        matchGui = new Hud(stage);
        matchInput = new MatchInput();
        matchAudio = new MatchAudioController();

        inputMultiplexer = new InputMultiplexer(stage, matchInput);

        gameModeListener = createGameModeListener();
        matchMakingListener = createMatchMakingListener();
    }

    @Override
    public void show() {
        setPhase(Phase.PLAYING);

        if (!loadMatch()) {
            fade.hide();
            setPhase(Phase.BLACK_SCREEN);
            phaseTimer = BLACK_SCREEN_DELAY;
            return;
        }

        if (match != null) {
            cameraFollowSystem.setTarget(match.getPlayers().getPlayer());
        }

        fade.show(FADE_DURATION);
        Gdx.input.setInputProcessor(inputMultiplexer);
    }

    @Override
    public void hide() {
        Gdx.input.setInputProcessor(null);

        matchGui.detach();
        matchAudio.detach();
        matchInput.detach();

        playerNameRenderer.clear();
        cameraFollowSystem.setTarget(null);
        fade.hide();
    }

    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }

    @Override
    public void render(float deltaTime) {
        matchAudio.update(deltaTime);
        playerNameRenderer.render(cameraFollowSystem.camera());

        stage.getViewport().apply();
        stage.act(deltaTime);
        stage.draw();

        fade.update(deltaTime);
        fade.render();

        updatePhase(deltaTime);
    }

    @Override
    public void dispose() {
        fade.dispose();
        playerNameRenderer.dispose();
        stage.dispose();
    }

    private boolean loadMatch() {
        MatchSession session = screenManager.getSession();
        if (!session.initSession()) return true;

        WorldDescription world = session.getMeta().worldDescription;

        if (world == null || world.sceneId() == null || !engine.hasScene(world.sceneId())) {
            return false;
        }

        engine.loadScene(world.sceneId());
        session.createAndStart();

        match = session.getMatch();
        match.getPlayers().addListener(matchMakingListener);
        match.getGameMode().addListener(gameModeListener);

        cameraFollowSystem.setZoom(world.cameraZoom());
        cameraFollowSystem.setBorders(world.minX(), world.maxX(), world.minY(), world.maxY());

        matchGui.reload(match);
        matchInput.reload(match);
        matchAudio.reload(match);

        return true;
    }

    private void setPhase(Phase newPhase) {
        phase = newPhase;
        phaseTimer = 0f;
    }

    private void updatePhase(float deltaTime) {
        phaseTimer += deltaTime;

        if (phase == Phase.POST_MATCH && phaseTimer >= postMatchDelay) {
            setPhase(Phase.FADING_OUT);
            Gdx.input.setInputProcessor(null);
            fade.fadeOut(FADE_DURATION, () -> setPhase(Phase.BLACK_SCREEN));
        } else if (phase == Phase.BLACK_SCREEN && phaseTimer >= BLACK_SCREEN_DELAY) {
            setPhase(Phase.LEAVING);
            screenManager.getSession().clearSession();
            screenManager.showMenu();
        }
    }

    private void onMatchEnded(GameMode.GameModeWinner winner) {
        if (phase != Phase.PLAYING) return;

        if (winner == GameMode.GameModeWinner.KILLERS) {
            finishMatch("killers-wins", POST_MATCH_WIN_DELAY, 0.55f);
        } else if (winner == GameMode.GameModeWinner.SURVIVORS) {
            finishMatch("survivors-wins", POST_MATCH_WIN_DELAY, 0.55f);
        } else {
            finishMatch(null, POST_MATCH_DRAW_DELAY, 0.20f);
        }
    }

    private void finishMatch(String soundId, float delay, float speedDump) {
        if (soundId != null) {
            matchAudio.addSound(new SoundEffect(soundId, 0.1f));
        }

        matchAudio.setSpeedDump(speedDump);
        matchAudio.setDumpMusic(true);

        postMatchDelay = delay;
        setPhase(Phase.POST_MATCH);
    }

    private GameMode.GameModeListener createGameModeListener() {
        return new GameMode.GameModeListener.Adapter() {
            @Override
            public void onEnded(GameMode gameMode, GameMode.GameModeWinner winner) {
                onMatchEnded(winner);
            }
        };
    }

    private MatchPlayers.MatchMakingListener createMatchMakingListener() {
        return new MatchPlayers.MatchMakingListener.Adapter() {
            @Override
            public void onCreated(Array<MatchPlayers.MatchPlayer> players) {
                playerNameRenderer.setPlayers(players);
            }

            @Override
            public void onBecomeGhost(MatchPlayers.MatchPlayer ghost, MatchPlayers.MatchFlags f) {
                if (!ghost.character.isMain()) return;

                matchGui.setPlayer(ghost);
                cameraFollowSystem.setTarget(ghost.character);
            }

            @Override
            public void onPlayerDead(MatchPlayers.MatchPlayer player, MatchPlayers.MatchFlags f) {
                if (!player.character.description().isKiller() && !f.isLastStanding()) {
                    matchAudio.addSound(new SoundEffect("survival-killed", 0.1f));
                }
            }

            @Override
            public void onLastPlayerStanding(MatchPlayers.MatchPlayer lastPlayer,
                                             Array<MatchPlayers.MatchPlayer> killers,
                                             MatchPlayers.MatchFlags f) {
                playLastStandingTheme(lastPlayer, killers);
            }

            @Override
            public void onTwoPlayerStanding(MatchPlayers.MatchPlayer survival,
                                            MatchPlayers.MatchPlayer protector,
                                            Array<MatchPlayers.MatchPlayer> killers,
                                            MatchPlayers.MatchFlags f) {
                matchAudio.setSpeedDump(0.45f);
                matchAudio.setState(MatchAudioController.ThemeState.SAVE_PERSON);
            }
        };
    }

    private void playLastStandingTheme(MatchPlayers.MatchPlayer lastPlayer,
                                       Array<MatchPlayers.MatchPlayer> killers) {
        String survivorId = lastPlayer.character.description().getId();
        Music music = null;

        if (killers.size == 1) {
            String killerId = killers.first().character.description().getId();
            music = GameAssets.getMusic(survivorId + ":" + killerId);
        }

        if (music == null) {
            music = GameAssets.getMusic(survivorId + ":lms");
        }

        if (music != null) {
            matchAudio.lastTrack().setMusic(music);
        }

        matchAudio.setSpeedDump(0.45f);
        matchAudio.setState(MatchAudioController.ThemeState.LAST_PERSON);
    }
}