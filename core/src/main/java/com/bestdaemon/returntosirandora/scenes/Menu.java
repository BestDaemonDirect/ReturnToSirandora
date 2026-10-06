package com.bestdaemon.returntosirandora.scenes;


import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;


import com.bestdaemon.returntosirandora.GameApplication;
import com.bestdaemon.returntosirandora.content.ContentPaths;
import com.bestdaemon.returntosirandora.game.RTSOptions;
import com.bestdaemon.returntosirandora.screens.LobbyScreen;


public class Menu extends BaseScene {

    public Music MUSIC_MENU;

    @Override
    public void create(String sceneName) {

        GameApplication.instance.setScreen(new LobbyScreen());

        MUSIC_MENU = Gdx.audio.newMusic(ContentPaths.MENU_THEME);
        MUSIC_MENU.setVolume(RTSOptions.instance.musicVolume);
        MUSIC_MENU.setLooping(true);
        MUSIC_MENU.play();

    }





    @Override
    public void update(float deltaTime) {


    }

    @Override
    public void render(float deltaTime) {


    }

    @Override
    public void dispose() {
        super.dispose();

        MUSIC_MENU.dispose();

    }
}
