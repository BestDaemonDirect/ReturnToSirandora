package com.bestdaemon.returntosirandora.screens;

import com.badlogic.gdx.Game;
import com.bestdaemon.returntosirandora.game.match.MatchSession;
import games.pixscape.runtime.engine.PixscapeEngine;

public class ScreenManager {
    private final Game game;
    private final PixscapeEngine engine;
    private final MatchSession matchSession;

    public ScreenManager(Game game, PixscapeEngine engine) {
        this.game = game;
        this.engine = engine;

        matchSession = new MatchSession(engine, this);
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
        game.setScreen(new MenuScreen(this));
    }

    public void showSetup(){
        game.setScreen(new GameSetupScreen(this));
    }

    public void showGame(){
        game.setScreen(new GameScreen(this));
    }

    public void showSplash(){
        game.setScreen(new SplashScreen(this));
    }
}
