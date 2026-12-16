package com.bestdaemon.returntosirandora.screens;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.bestdaemon.returntosirandora.game.match.MatchSession;
import com.bestdaemon.returntosirandora.systems.CameraFollowSystem;
import games.pixscape.runtime.engine.PixscapeEngine;

public class ScreenManager {

    private final Game game;
    private final PixscapeEngine engine;

    private final MatchSession matchSession;
    private final CameraFollowSystem cameraSystem;

    private Screen currentScreen;

    private MenuScreen menuScreen;
    private GameScreen gameScreen;
    private GameSetupScreen gameSetupScreen;
    private SplashScreen splashScreen;

    public ScreenManager(Game game, PixscapeEngine engine) {
        this.game = game;
        this.engine = engine;

        OrthographicCamera camera = new OrthographicCamera();
        cameraSystem = new CameraFollowSystem(camera);

        engine.setWorldCamera(camera);
        engine.setPreRenderSystemCustomizer(builder -> builder.with(cameraSystem));


        matchSession = new MatchSession(engine, this);
        currentScreen = game.getScreen();
    }

    public void update(float deltaTime){
        matchSession.update(deltaTime);
    }

    public void dispose(){
        matchSession.clearSession();

        if (menuScreen != null) menuScreen.dispose();
        if (gameSetupScreen != null) gameSetupScreen.dispose();
        if (gameScreen != null) gameScreen.dispose();
        if (splashScreen != null) splashScreen.dispose();
    }

    public PixscapeEngine getEngine(){
        return engine;
    }

    public MatchSession getSession(){
        return matchSession;
    }

    public CameraFollowSystem getCameraSystem(){
        return cameraSystem;
    }


    public void showMenu(){
        if (menuScreen == null){
            menuScreen = new MenuScreen(this);
        }

        setScreen(menuScreen);
    }

    public void showSetup(){
        if (gameSetupScreen == null){
            gameSetupScreen = new GameSetupScreen(this);
        }

        setScreen(gameSetupScreen);
    }

    public void showGame(){
        if (gameScreen == null){
            gameScreen = new GameScreen(this);
        }

        setScreen(gameScreen);
    }

    public void showSplash(){
        if (splashScreen == null){
            splashScreen = new SplashScreen(this);
        }

        setScreen(splashScreen);
    }

    private void setScreen(Screen screen){
        if (currentScreen == screen){
            return;
        }

        game.setScreen(screen);
        currentScreen = screen;
    }
}
