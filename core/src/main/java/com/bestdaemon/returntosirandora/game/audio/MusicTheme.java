package com.bestdaemon.returntosirandora.game.audio;

import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.math.MathUtils;

import com.bestdaemon.returntosirandora.GameAssets;
import com.bestdaemon.returntosirandora.character.Character;
import com.bestdaemon.returntosirandora.descriptions.WorldDescription;
import com.bestdaemon.returntosirandora.game.Options;

import com.bestdaemon.utils.DistanceUtils;


public class MusicTheme {

    public enum Themes {
        CUSTOM,
        NORMAL,
        LMS,
        PSH
    }


    // Const
    private static final float ALPHA = 1.5f;

    // Theme
    private Themes currentTheme = Themes.NORMAL;

    // Volumes
    private float chaseVolume;
    private float worldVolume;

    // Themes
    private Music WORLD_THEME;
    private Music CHASE_THEME;

    private Music CUSTOM_THEME;
    private Music LMS_THEME;
    private Music PSH_THEME;

    // For chase theme
    private Character player;
    private Character killer;



    public MusicTheme(WorldDescription world, Character player, Character killer){
        this.player = player;
        this.killer = killer;

        WORLD_THEME = GameAssets.instance.getMusic(world.getWorldThemeId());
        CHASE_THEME = GameAssets.instance.getMusic(killer.description().getChaseThemeId());

        // Play this
        setVolume(0, WORLD_THEME);
        setVolume(0, CHASE_THEME);

        play(WORLD_THEME);
        play(CHASE_THEME);

        LMS_THEME = GameAssets.instance.getMusic(player.description().getDefaultThemeId());
        PSH_THEME = GameAssets.instance.getMusic(player.description().getSaveThemeId());

    }


    public void setTheme(Themes theme){
        currentTheme = theme;
    }

    public boolean isCustomNull(){
        return CUSTOM_THEME == null;
    }

    public void setCustomMusic(String musicId) {
        CUSTOM_THEME = getMusic(musicId, CUSTOM_THEME);
    }

    public void setLmsMusic(String musicId) {
        LMS_THEME = getMusic(musicId, LMS_THEME);
    }


    private Music getMusic(String musicId, Music currentMusic) {
        Music music = GameAssets.instance.getMusic(musicId);
        return music != null ? music : currentMusic;
    }



    // Basic
    public void pause(Music music){
        if (music == null || !music.isPlaying()) return;

        music.pause();
    }

    public void stop(Music music){
        if (music == null || !music.isPlaying()) return;

        music.stop();
    }

    public void play(Music music){
        if (music == null || music.isPlaying()) return;

        if (!music.isLooping()){
            music.setLooping(true);
        }

        music.play();
    }

    public void setVolume(float volume, Music music){
        if (music == null) return;

        volume = MathUtils.clamp(volume * Options.instance.musicVolume, 0f, 1f);

        if (!MathUtils.isEqual(music.getVolume(), volume)) {
            music.setVolume(volume);
        }
    }


    private void stopIfDifferent(Music music, Music except) {
        if (music != null && music != except) {
            stop(music);
        }
    }


    
    // Main logic
    public void update(float deltaTime) {
        if (currentTheme == Themes.CUSTOM){
            play(CUSTOM_THEME);
            setVolume(1f, CUSTOM_THEME);
            stopIfDifferent(PSH_THEME, CUSTOM_THEME);
            stopIfDifferent(LMS_THEME, CUSTOM_THEME);
            stopIfDifferent(CHASE_THEME, CUSTOM_THEME);
            stop(WORLD_THEME);


        } else if (currentTheme == Themes.PSH && player.isProtector()){
            play(PSH_THEME);
            setVolume(1f, PSH_THEME);
            stopIfDifferent(CUSTOM_THEME, PSH_THEME);
            stopIfDifferent(LMS_THEME, PSH_THEME);
            stopIfDifferent(CHASE_THEME, PSH_THEME);
            stop(WORLD_THEME);


        } else if (currentTheme == Themes.LMS){
            play(LMS_THEME);
            setVolume(1f, LMS_THEME);
            stopIfDifferent(CUSTOM_THEME, LMS_THEME);
            stopIfDifferent(PSH_THEME, LMS_THEME);
            stopIfDifferent(CHASE_THEME, LMS_THEME);
            stop(WORLD_THEME);


        } else {
            play(CHASE_THEME);
            play(WORLD_THEME);
            stopIfDifferent(CUSTOM_THEME, CHASE_THEME);
            stopIfDifferent(PSH_THEME, CHASE_THEME);
            stopIfDifferent(LMS_THEME, CHASE_THEME);

            if (player.isKiller()){
                setVolume(1f, CHASE_THEME);
                setVolume(0f, WORLD_THEME);

            } else {
                float distance = DistanceUtils.between(player.getPosition(), killer.getPosition());

                float targetVolume = DistanceUtils.proximity(distance, killer.description().getChaseDistance());

                float alpha =  MathUtils.clamp(deltaTime * ALPHA, 0f, 1f);

                chaseVolume = MathUtils.lerp(chaseVolume, targetVolume, alpha);
                worldVolume = MathUtils.lerp(worldVolume, 1f - targetVolume, alpha);

                setVolume(worldVolume, WORLD_THEME);
                setVolume(chaseVolume, CHASE_THEME);
            }
        }

    }

}
