package com.bestdaemon.returntosirandora.screens;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Screen;

public class ScreenManager {
    private final Game game;

    public ScreenManager(Game game) {
        this.game = game;
    }

    public void show(Screen screen) {
        game.setScreen(screen);
    }
}
