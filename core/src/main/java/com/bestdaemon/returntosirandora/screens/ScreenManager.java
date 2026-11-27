package com.bestdaemon.returntosirandora.screens;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Screen;
import com.bestdaemon.returntosirandora.game.match.MatchSession;
import games.pixscape.runtime.engine.PixscapeEngine;

public class ScreenManager {
    private final Game game;
    private final PixscapeEngine engine;
    private final MatchSession matchSession;

    private Screen currentScreen;

    private MenuScreen menuScreen;
    private GameScreen gameScreen;
    private GameSetupScreen gameSetupScreen;
    private SplashScreen splashScreen;

    public ScreenManager(Game game, PixscapeEngine engine) {
        this.game = game;
        this.engine = engine;

        matchSession = new MatchSession(engine, this);

        currentScreen = game.getScreen();
    }

    public void update(float deltaTime){
        matchSession.update(deltaTime);
    }


    public PixscapeEngine getEngine(){
        return engine;
    }

    public MatchSession getSession(){
        return matchSession;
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
