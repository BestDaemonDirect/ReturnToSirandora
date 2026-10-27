package com.bestdaemon.returntosirandora.game.match.audio;

import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.math.MathUtils;

import com.bestdaemon.returntosirandora.GameAssets;
import com.bestdaemon.returntosirandora.character.Character;
import com.bestdaemon.returntosirandora.descriptions.WorldDescription;
import com.bestdaemon.returntosirandora.game.Options;

import com.bestdaemon.utils.DistanceUtils;


public class MusicTheme {

    public enum MusicThemes {
        NORMAL,
        LMS,
        PSH
    }


    // Const
    private static final float ALPHA = 1.5f;

    // Theme
    private MusicThemes currentTheme = MusicThemes.NORMAL;

    // Volumes
    private float chaseVolume;
    private float worldVolume;

    // Themes
    private final Music WORLD_THEME;
    private final Music CHASE_THEME;

    private Music LMS_THEME;
    private Music PSH_THEME;

    // For chase theme
    private final Character player;
    private final Character killer;



    public MusicTheme(WorldDescription world, Character player, Character killer){
        this.player = player;
        this.killer = killer;

        WORLD_THEME = GameAssets.instance.getMusic(world.getWorldThemeId());
        CHASE_THEME = GameAssets.instance.getMusic(killer.description.getChaseThemeId());

        // Play this
        setVolume(0, WORLD_THEME);
        setVolume(0, CHASE_THEME);

        play(WORLD_THEME);
        play(CHASE_THEME);

        LMS_THEME = GameAssets.instance.getMusic(player.description.getDefaultThemeId());

        if (player.isProtector()){
            PSH_THEME = GameAssets.instance.getMusic(player.description.getSaveThemeId());
        }
    }


    public void setTheme(MusicThemes theme){
        currentTheme = theme;
    }

    public void setLmsMusic(String musicId){
        Music music = GameAssets.instance.getMusic(musicId);

        if (music != null){
            LMS_THEME = music;
        } else {
            LMS_THEME = GameAssets.instance.getMusic(player.description.getDefaultThemeId());
        }

    }


    // Stop and play
    public void stop(Music music){
        if (music == null || !music.isPlaying()) return;

        music.stop();
    }

    public void play(Music music){
        if (music == null || music.isPlaying()) return;

        if (!music.isLooping()) music.setLooping(true);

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
        if (currentTheme == MusicThemes.PSH && player.isProtector()){
            play(PSH_THEME);
            setVolume(1f, PSH_THEME);
            stopIfDifferent(LMS_THEME, PSH_THEME);
            stopIfDifferent(CHASE_THEME, PSH_THEME);
            stop(WORLD_THEME);


        } else if (currentTheme == MusicThemes.LMS){
            play(LMS_THEME);
            setVolume(1f, LMS_THEME);
            stopIfDifferent(PSH_THEME, LMS_THEME);
            stopIfDifferent(CHASE_THEME, LMS_THEME);
            stop(WORLD_THEME);


        } else {
            play(CHASE_THEME);
            play(WORLD_THEME);
            stopIfDifferent(PSH_THEME, CHASE_THEME);
            stopIfDifferent(LMS_THEME, CHASE_THEME);

            if (player.isKiller()){
                setVolume(1f, CHASE_THEME);
                setVolume(0f, WORLD_THEME);

            } else {
                float distance = DistanceUtils.between(player.getPosition(), killer.getPosition());

                float targetVolume = DistanceUtils.proximity(distance, killer.description.getChaseDistance());

                float alpha =  MathUtils.clamp(deltaTime * ALPHA, 0f, 1f);

                chaseVolume = MathUtils.lerp(chaseVolume, targetVolume, alpha);
                worldVolume = MathUtils.lerp(worldVolume, 1f - targetVolume, alpha);

                setVolume(worldVolume, WORLD_THEME);
                setVolume(chaseVolume, CHASE_THEME);
            }
        }


    }



    // Dispose
    public void dispose() {
        if (WORLD_THEME != null) WORLD_THEME.dispose();
        if (CHASE_THEME != null) CHASE_THEME.dispose();
        if (LMS_THEME != null) LMS_THEME.dispose();
        if (PSH_THEME != null) PSH_THEME.dispose();
    }
}
